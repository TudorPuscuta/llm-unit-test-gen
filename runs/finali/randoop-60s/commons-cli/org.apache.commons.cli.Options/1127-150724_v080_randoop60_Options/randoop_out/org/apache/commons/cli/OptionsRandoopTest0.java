package org.apache.commons.cli;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class OptionsRandoopTest0 {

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
            System.out.format("%n%s%n", "OptionsRandoopTest0.test001");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test002");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test003");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options6 = options0.addOption("[ Options: [ short {} ] [ long {} ]", "[ Options: [ short {} ] [ long {} ]", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test004");
        org.apache.commons.cli.Option[] optionArray0 = org.apache.commons.cli.Option.EMPTY_ARRAY;
        org.junit.Assert.assertNotNull(optionArray0);
        org.junit.Assert.assertArrayEquals(optionArray0, new org.apache.commons.cli.Option[] {});
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test005");
        int int0 = org.apache.commons.cli.Option.UNLIMITED_VALUES;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + (-2) + "'", int0 == (-2));
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test006");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        org.apache.commons.cli.Option option2 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options3 = options0.addOption(option2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"opt\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test007");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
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
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test008");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options13 = options8.addRequiredOption("hi!", "", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test009");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", "[]", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test010");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder5 = builder0.option("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test011");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        boolean boolean3 = options0.hasShortOption("hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options6 = options0.addOption("[ Options: [ short {} ] [ long {} ]", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test012");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder6 = builder4.option("[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test013");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        org.apache.commons.cli.Option option4 = options0.getOption("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options9 = options0.addRequiredOption("", "", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNull(option4);
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test014");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options5 = options0.addOption("[]", "", true, "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test015");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options7 = options0.addOption("[ Options: [ short {} ] [ long {} ]", "", true, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test016");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("hi!", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test017");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options13 = options0.addRequiredOption("[]", "[ Options: [ short {} ] [ long {} ]", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test018");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        java.lang.String str2 = optionGroup0.toString();
        java.lang.String str3 = optionGroup0.getSelected();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[]" + "'", str2, "[]");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test019");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("hi!", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test020");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        org.apache.commons.cli.Option option4 = options0.getOption("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options9 = options0.addOption("[]", "[ Options: [ short {} ] [ long {} ]", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNull(option4);
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test021");
        int int0 = org.apache.commons.cli.Option.UNINITIALIZED;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + (-1) + "'", int0 == (-1));
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test022");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder11 = builder9.option("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test023");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        boolean boolean3 = options0.hasShortOption("hi!");
        boolean boolean5 = options0.hasLongOption("hi!");
        org.apache.commons.cli.Option option6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup7 = options0.getOptionGroup(option6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test024");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options13 = options8.addOption("[ Options: [ short {} ] [ long {} ]", "[]", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test025");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options13 = options0.addOption("hi!", "[ Options: [ short {} ] [ long {} ]", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test026");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options2 = options0.addOptions(options1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Options.getOptions()\" because \"options\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test027");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options5 = options0.addRequiredOption("[]", "", false, "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test028");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.hasArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test029");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder8 = builder6.option("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test030");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test031");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "[]", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test032");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        java.lang.Class<?> wildcardClass13 = builder11.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test033");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder8 = builder4.option("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test034");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("hi!", true, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test035");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        boolean boolean3 = options0.hasShortOption("hi!");
        boolean boolean5 = options0.hasLongOption("hi!");
        org.apache.commons.cli.Option option7 = options0.getOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option option8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options9 = options0.addOption(option8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"opt\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNull(option7);
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test036");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test037");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option6 = builder5.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test038");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test039");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.lang.Class<?> wildcardClass3 = optionGroup0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test040");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option option5 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup6 = options0.getOptionGroup(option5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test041");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("hi!", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test042");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder6 = builder3.option("[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test043");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.List<?> wildcardList2 = options0.getRequiredOptions();
        java.lang.Class<?> wildcardClass3 = options0.getClass();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(wildcardList2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test044");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        org.apache.commons.cli.Option option11 = options8.getOption("[ Options: [ short {} ] [ long {} ]");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Class<?> wildcardClass12 = option11.getClass();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNull(option11);
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test045");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option8 = builder4.build();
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
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test046");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        org.apache.commons.cli.Option option18 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup19 = options8.getOptionGroup(option18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test047");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        boolean boolean2 = options0.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option option4 = options0.getOption("hi!");
        java.lang.String str5 = options0.toString();
        boolean boolean7 = options0.hasShortOption("[]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test048");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder6 = builder4.option("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test049");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options7 = options0.addOption("hi!", "[ Options: [ short {} ] [ long {} ]", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test050");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = options8.addOptions(options11);
        java.lang.Class<?> wildcardClass16 = options15.getClass();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertNotNull(options15);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test051");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        org.apache.commons.cli.Option option2 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup3 = optionGroup0.addOption(option2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test052");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test053");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = options8.addOptions(options11);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options18 = options15.addOption("", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertNotNull(options15);
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test054");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test055");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", "[]", false, "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test056");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options13 = options8.addOption("[]", "[]", false, "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test057");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.lang.String str3 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        optionGroup0.setRequired(false);
        java.lang.String str8 = optionGroup0.toString();
        org.apache.commons.cli.Option option9 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup10 = optionGroup0.addOption(option9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[]" + "'", str3, "[]");
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test058");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = options11.addOptions(options15);
        boolean boolean21 = options15.hasOption("hi!");
        boolean boolean23 = options15.hasOption("[]");
        boolean boolean25 = options15.hasLongOption("hi!");
        org.apache.commons.cli.Options options26 = options8.addOptions(options15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options30 = options26.addOption("", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(options26);
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test059");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options7 = options0.addOption("[ Options: [ short {} ] [ long {} ]", "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test060");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options4.helpOptions();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options13 = options4.addOption("[ Options: [ short {} ] [ long {} ]", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test061");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test062");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs(1);
        org.apache.commons.cli.Option.Builder builder13 = builder11.numberOfArgs((int) ' ');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder15 = builder13.option("[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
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
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test063");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = options11.addOptions(options15);
        boolean boolean21 = options15.hasOption("hi!");
        boolean boolean23 = options15.hasOption("[]");
        boolean boolean25 = options15.hasLongOption("hi!");
        org.apache.commons.cli.Options options26 = options8.addOptions(options15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options31 = options15.addOption("[]", "[]", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(options26);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test064");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder9 = builder4.option("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test065");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options8 = options0.addOption("hi!", "", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test066");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        boolean boolean3 = options0.hasShortOption("hi!");
        boolean boolean5 = options0.hasLongOption("hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options10 = options0.addRequiredOption("[]", "[ Options: [ short {} ] [ long {} ]", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test067");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.lang.Class<?> wildcardClass9 = options8.getClass();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test068");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = options11.addOptions(options15);
        boolean boolean21 = options15.hasOption("hi!");
        boolean boolean23 = options15.hasOption("[]");
        boolean boolean25 = options15.hasLongOption("hi!");
        org.apache.commons.cli.Options options26 = options8.addOptions(options15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options31 = options26.addOption("[]", "[]", true, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(options26);
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test069");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        org.apache.commons.cli.Options options10 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options11 = options8.addOptions(options10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Options.getOptions()\" because \"options\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test070");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test071");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        boolean boolean19 = options8.hasOption("[ Options: [ short {} ] [ long {} ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options24 = options8.addOption("hi!", "[]", false, "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test072");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("hi!", "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test073");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[]", "", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test074");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        org.apache.commons.cli.Option option11 = options8.getOption("[ Options: [ short {} ] [ long {} ]");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection12 = options8.getOptions();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options17 = options8.addOption("hi!", "[]", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNull(option11);
        org.junit.Assert.assertNotNull(optionCollection12);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test075");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", "[]", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test076");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        boolean boolean3 = options0.hasShortOption("hi!");
        boolean boolean5 = options0.hasLongOption("hi!");
        org.apache.commons.cli.Option option7 = options0.getOption("[ Options: [ short {} ] [ long {} ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options12 = options0.addOption("", "[ Option null [] [ARG] :: null :: class java.lang.String ]", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNull(option7);
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test077");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        boolean boolean3 = options0.hasShortOption("hi!");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = options0.getOptions();
        java.lang.Class<?> wildcardClass5 = optionCollection4.getClass();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test078");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test079");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        org.apache.commons.cli.OptionGroup optionGroup9 = new org.apache.commons.cli.OptionGroup();
        optionGroup9.setRequired(false);
        org.apache.commons.cli.Options options12 = options8.addOptionGroup(optionGroup9);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options16 = options12.addOption("", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(options12);
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test080");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = options8.addOptions(options11);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options18 = options8.addOption("[ Option null [] [ARG] :: null :: class java.lang.String ]", "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertNotNull(options15);
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test081");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.lang.String str3 = optionGroup0.toString();
        optionGroup0.setRequired(false);
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[]" + "'", str3, "[]");
        org.junit.Assert.assertNotNull(strCollection6);
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test082");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        boolean boolean11 = options8.hasOption("hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test083");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = options11.addOptions(options15);
        boolean boolean21 = options15.hasOption("hi!");
        boolean boolean23 = options15.hasOption("[]");
        boolean boolean25 = options15.hasLongOption("hi!");
        org.apache.commons.cli.Options options26 = options8.addOptions(options15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options29 = options26.addOption("[]", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(options26);
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test084");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        org.apache.commons.cli.Option option4 = options0.getOption("");
        java.lang.String str5 = options0.toString();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options10 = options0.addOption("", "[]", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test085");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "hi!", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test086");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.since("[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test087");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("", true, "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test088");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        java.lang.String str13 = option10.getSince();
        java.lang.String str15 = option10.getValue((int) (short) 1);
        int int16 = option10.getId();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 91 + "'", int16 == 91);
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test089");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[]", "[]", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test090");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder6 = builder2.option("[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test091");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder16 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder18 = builder16.required();
        boolean boolean19 = option10.equals((java.lang.Object) builder16);
        java.lang.String str21 = option10.getValue("[]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test092");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", "[ Option null [] [ARG] :: null :: class java.lang.String ]", false, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test093");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder16 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder18 = builder16.required();
        boolean boolean19 = option10.equals((java.lang.Object) builder16);
        boolean boolean20 = option10.hasLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test094");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArg(false);
        org.apache.commons.cli.Option.Builder builder13 = builder4.desc("[ Options: [ short {} ] [ long {} ]");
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
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test095");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder4.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder9 = builder4.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option10 = builder4.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test096");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        org.apache.commons.cli.OptionGroup optionGroup9 = new org.apache.commons.cli.OptionGroup();
        optionGroup9.setRequired(false);
        org.apache.commons.cli.Options options12 = options8.addOptionGroup(optionGroup9);
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder17.hasArg(true);
        org.apache.commons.cli.Option.Builder builder22 = builder17.longOpt("[]");
        org.apache.commons.cli.Option option23 = builder17.build();
        boolean boolean24 = option23.isRequired();
        boolean boolean25 = option23.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter26 = option23.getConverter();
        java.lang.String str27 = option23.getLongOpt();
        java.lang.Object obj28 = option23.clone();
        org.apache.commons.cli.Options options29 = options8.addOption(option23);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options33 = options29.addOption("[ Options: [ short {} ] [ long {} ]", false, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(options12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(wildcardConverter26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
        org.junit.Assert.assertNotNull(obj28);
        org.junit.Assert.assertEquals(obj28.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options29);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test097");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.acceptsArg();
        int int14 = option10.getArgs();
        java.lang.String str15 = option10.toDeprecatedString();
        option10.processValue("hi!");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test098");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasLongOption("[]");
        java.util.List<java.lang.String> strList12 = options4.getMatchingOptions("[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strList12);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test099");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.acceptsArg();
        int int14 = option10.getArgs();
        boolean boolean15 = option10.hasArgs();
        java.lang.Class<?> wildcardClass16 = option10.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test100");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null [] [ARG] :: null :: class java.lang.String ]", "[]", true, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test101");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[]", true, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test102");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test103");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option12 = builder9.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test104");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.isRequired();
        boolean boolean14 = option10.hasArgName();
        // The following exception was thrown during execution in test generation
        try {
            option10.setType((java.lang.Object) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Byte cannot be cast to class java.lang.Class (java.lang.Byte and java.lang.Class are in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test105");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.lang.String str3 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        boolean boolean5 = optionGroup0.isRequired();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[]" + "'", str3, "[]");
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test106");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[]", "[]", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test107");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        java.lang.Class<?> wildcardClass6 = builder4.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test108");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        boolean boolean18 = optionGroup11.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection19 = optionGroup11.getOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(optionCollection19);
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test109");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup4 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str5 = optionGroup4.getSelected();
        optionGroup4.setRequired(false);
        org.apache.commons.cli.Options options8 = options0.addOptionGroup(optionGroup4);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection9 = options8.getOptionGroups();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionGroupCollection9);
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test110");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup4 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str5 = optionGroup4.getSelected();
        optionGroup4.setRequired(false);
        org.apache.commons.cli.Options options8 = options0.addOptionGroup(optionGroup4);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options11 = options0.addOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(options8);
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test111");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        boolean boolean18 = optionGroup11.isSelected();
        boolean boolean19 = optionGroup11.isSelected();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test112");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null [] [ARG] :: null :: class java.lang.String ]", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test113");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test114");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test115");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator('#');
        org.apache.commons.cli.Option option9 = builder8.build();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = option9.addValue("");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test116");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.acceptsArg();
        java.lang.String str15 = option10.getValue("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test117");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        org.apache.commons.cli.Option option11 = options8.getOption("[ Options: [ short {} ] [ long {} ]");
        boolean boolean13 = options8.hasOption("hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNull(option11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test118");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options9 = options0.addOption("hi!", "", true, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test119");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder10 = builder6.numberOfArgs(0);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test120");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.isRequired();
        boolean boolean14 = option10.hasArgName();
        boolean boolean15 = option10.isDeprecated();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = option10.addValue("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test121");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", "", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test122");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        java.lang.String str13 = option10.getSince();
        org.apache.commons.cli.Options options14 = new org.apache.commons.cli.Options();
        java.lang.String str15 = options14.toString();
        // The following exception was thrown during execution in test generation
        try {
            option10.setType((java.lang.Object) str15);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.String cannot be cast to class java.lang.Class (java.lang.String and java.lang.Class are in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str15, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test123");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator('#');
        org.apache.commons.cli.Option option9 = builder8.build();
        org.apache.commons.cli.Option.Builder builder11 = builder8.hasArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test124");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test125");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        option10.setArgName("[ Options: [ short {} ] [ long {} ]");
        java.lang.String str16 = option10.getSince();
        option10.setArgName("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test126");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test127");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        org.apache.commons.cli.OptionGroup optionGroup9 = new org.apache.commons.cli.OptionGroup();
        optionGroup9.setRequired(false);
        org.apache.commons.cli.Options options12 = options8.addOptionGroup(optionGroup9);
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder17.hasArg(true);
        org.apache.commons.cli.Option.Builder builder22 = builder17.longOpt("[]");
        org.apache.commons.cli.Option option23 = builder17.build();
        boolean boolean24 = option23.isRequired();
        boolean boolean25 = option23.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter26 = option23.getConverter();
        java.lang.String str27 = option23.getLongOpt();
        java.lang.Object obj28 = option23.clone();
        org.apache.commons.cli.Options options29 = options8.addOption(option23);
        java.util.List<?> wildcardList30 = options29.getRequiredOptions();
        boolean boolean32 = options29.hasOption("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(options12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(wildcardConverter26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
        org.junit.Assert.assertNotNull(obj28);
        org.junit.Assert.assertEquals(obj28.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options29);
        org.junit.Assert.assertNotNull(wildcardList30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test128");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = options8.addOptions(options11);
        boolean boolean17 = options11.hasShortOption("");
        boolean boolean19 = options11.hasLongOption("[]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options22 = options11.addOption("[ Options: [ short {} ] [ long {} ]", "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertNotNull(options15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test129");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        boolean boolean2 = options0.hasLongOption("[]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options7 = options0.addOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]", "", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test130");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs(1);
        org.apache.commons.cli.Option.Builder builder13 = builder11.numberOfArgs((int) ' ');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder15 = builder11.option("[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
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
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test131");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder9 = builder6.option("[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test132");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        boolean boolean13 = option10.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test133");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs(1);
        org.apache.commons.cli.Option.Builder builder12 = builder11.required();
        org.apache.commons.cli.Option.Builder builder13 = builder11.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test134");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs(1);
        org.apache.commons.cli.Option.Builder builder12 = builder11.required();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option13 = builder11.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test135");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        option10.setRequired(true);
        java.lang.String str15 = option10.getOpt();
        boolean boolean16 = option10.hasLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test136");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        option10.clearValues();
        option10.setArgName("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        boolean boolean20 = option10.isValuesEmpty();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test137");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.requiresArg();
        java.lang.Object obj12 = option10.clone();
        java.lang.String str13 = option10.getOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test138");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.requiresArg();
        java.lang.Object obj12 = option10.clone();
        java.lang.String str13 = option10.getLongOpt();
        java.lang.Object obj14 = option10.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
        org.junit.Assert.assertNotNull(obj14);
        org.junit.Assert.assertEquals(obj14.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj14), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj14), "class java.lang.String");
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test139");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test140");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", false, "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test141");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test142");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        java.lang.String str2 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.getSelected();
        optionGroup0.setRequired(true);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[]" + "'", str2, "[]");
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(optionCollection7);
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test143");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        java.util.List<java.lang.String> strList22 = options0.getMatchingOptions("hi!");
        java.lang.String str23 = options0.toString();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection24 = options0.getOptionGroups();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNotNull(strList22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]" + "'", str23, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(optionGroupCollection24);
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test144");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        boolean boolean5 = options0.hasShortOption("[ Options: [ short {} ] [ long {} ]");
        java.util.List<?> wildcardList6 = options0.getRequiredOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(wildcardList6);
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test145");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.toDeprecatedString();
        java.util.List<java.lang.String> strList15 = option10.getValuesList();
        option10.setValueSeparator('\000');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(strList15);
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test146");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.desc("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator('a');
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
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test147");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        java.lang.String str13 = option10.getKey();
        java.lang.String str14 = option10.toString();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes15 = option10.getDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str14, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(deprecatedAttributes15);
    }

    @Test
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test148");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        boolean boolean2 = options0.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option option4 = options0.getOption("hi!");
        java.util.List<java.lang.String> strList6 = options0.getMatchingOptions("[]");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = options0.getOptions();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertNotNull(strList6);
        org.junit.Assert.assertNotNull(optionCollection7);
    }

    @Test
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test149");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        optionGroup11.setRequired(false);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test150");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder4.valueSeparator('#');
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
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test151");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.acceptsArg();
        int int14 = option10.getArgs();
        int int15 = option10.getId();
        boolean boolean16 = option10.hasLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 91 + "'", int15 == 91);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test152");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.String str16 = option10.getValue("[]");
        boolean boolean17 = option10.requiresArg();
        boolean boolean18 = option10.isRequired();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test153");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.desc("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder7 = builder5.option("[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test154");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        boolean boolean16 = option10.hasArgName();
        option10.setArgName("");
        java.lang.String str19 = option10.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test155");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = options11.addOptions(options15);
        boolean boolean21 = options15.hasOption("hi!");
        boolean boolean23 = options15.hasOption("[]");
        boolean boolean25 = options15.hasLongOption("hi!");
        org.apache.commons.cli.Options options26 = options8.addOptions(options15);
        java.util.List<java.lang.String> strList28 = options8.getMatchingOptions("[]");
        boolean boolean30 = options8.hasShortOption("[]");
        java.lang.String str31 = options8.toString();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options35 = options8.addOption("[]", false, "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(options26);
        org.junit.Assert.assertNotNull(strList28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str31, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test156");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option5 = builder4.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test157");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options8.getOptionGroups();
        boolean boolean13 = options8.hasShortOption("[]");
        org.apache.commons.cli.Option option15 = options8.getOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNull(option15);
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test158");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder9.since("");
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
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test159");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder9.hasArg(false);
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
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test160");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test161");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        boolean boolean2 = options0.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option option4 = options0.getOption("hi!");
        java.lang.String str5 = options0.toString();
        org.apache.commons.cli.Options options6 = new org.apache.commons.cli.Options();
        java.lang.String str7 = options6.toString();
        java.util.List<org.apache.commons.cli.Option> optionList8 = options6.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList9 = options6.helpOptions();
        org.apache.commons.cli.Options options10 = new org.apache.commons.cli.Options();
        java.lang.String str11 = options10.toString();
        java.util.List<org.apache.commons.cli.Option> optionList12 = options10.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options10.helpOptions();
        org.apache.commons.cli.Options options14 = options6.addOptions(options10);
        boolean boolean16 = options14.hasShortOption("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection17 = options14.getOptionGroups();
        org.apache.commons.cli.Options options18 = options0.addOptions(options14);
        java.util.List<org.apache.commons.cli.Option> optionList19 = options0.helpOptions();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str7, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str11, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList12);
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(options14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection17);
        org.junit.Assert.assertNotNull(options18);
        org.junit.Assert.assertNotNull(optionList19);
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test162");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        option10.setArgName("[]");
        java.lang.String str19 = option10.toString();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes20 = option10.getDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str19, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(deprecatedAttributes20);
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test163");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        boolean boolean2 = options0.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection3 = options0.getOptionGroups();
        java.lang.Class<?> wildcardClass4 = options0.getClass();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test164");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = options8.addOptions(options11);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options19 = options8.addOption("", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertNotNull(options15);
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test165");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = options11.addOptions(options15);
        boolean boolean21 = options15.hasOption("hi!");
        boolean boolean23 = options15.hasOption("[]");
        boolean boolean25 = options15.hasLongOption("hi!");
        org.apache.commons.cli.Options options26 = options8.addOptions(options15);
        java.util.List<java.lang.String> strList28 = options8.getMatchingOptions("[]");
        boolean boolean30 = options8.hasShortOption("[]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options35 = options8.addRequiredOption("", "", false, "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(options26);
        org.junit.Assert.assertNotNull(strList28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test166");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup4 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str5 = optionGroup4.getSelected();
        optionGroup4.setRequired(false);
        org.apache.commons.cli.Options options8 = options0.addOptionGroup(optionGroup4);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options13 = options8.addRequiredOption("[ Option null [] [ARG] :: null :: class java.lang.String ]", "[ Option null [] [ARG] :: null :: class java.lang.String ]", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(options8);
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test167");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder10 = builder8.option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test168");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        org.apache.commons.cli.OptionGroup optionGroup9 = new org.apache.commons.cli.OptionGroup();
        optionGroup9.setRequired(false);
        org.apache.commons.cli.Options options12 = options8.addOptionGroup(optionGroup9);
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder17.hasArg(true);
        org.apache.commons.cli.Option.Builder builder22 = builder17.longOpt("[]");
        org.apache.commons.cli.Option option23 = builder17.build();
        boolean boolean24 = option23.isRequired();
        boolean boolean25 = option23.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter26 = option23.getConverter();
        java.lang.String str27 = option23.getLongOpt();
        java.lang.Object obj28 = option23.clone();
        org.apache.commons.cli.Options options29 = options8.addOption(option23);
        org.apache.commons.cli.OptionGroup optionGroup30 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str31 = optionGroup30.getSelected();
        java.util.Collection<java.lang.String> strCollection32 = optionGroup30.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection33 = optionGroup30.getOptions();
        java.lang.String str34 = optionGroup30.getSelected();
        org.apache.commons.cli.Options options35 = options8.addOptionGroup(optionGroup30);
        org.apache.commons.cli.OptionGroup optionGroup36 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str37 = optionGroup36.getSelected();
        java.lang.String str38 = optionGroup36.getSelected();
        boolean boolean39 = optionGroup36.isSelected();
        org.apache.commons.cli.Options options40 = options8.addOptionGroup(optionGroup36);
        org.apache.commons.cli.Option.Builder builder41 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder43 = builder41.argName("");
        org.apache.commons.cli.Option.Builder builder45 = builder43.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder46 = builder45.hasArgs();
        org.apache.commons.cli.Option.Builder builder48 = builder45.hasArg(true);
        org.apache.commons.cli.Option.Builder builder50 = builder45.longOpt("[]");
        org.apache.commons.cli.Option option51 = builder45.build();
        boolean boolean52 = option51.isRequired();
        java.lang.String str53 = option51.getOpt();
        java.lang.Object obj54 = null;
        option51.setType(obj54);
        org.apache.commons.cli.OptionGroup optionGroup56 = options40.getOptionGroup(option51);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(options12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(wildcardConverter26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
        org.junit.Assert.assertNotNull(obj28);
        org.junit.Assert.assertEquals(obj28.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options29);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNotNull(strCollection32);
        org.junit.Assert.assertNotNull(optionCollection33);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertNull(str37);
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(options40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(option51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertNull(str53);
        org.junit.Assert.assertNull(optionGroup56);
    }

    @Test
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test169");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder8 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder5.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test170");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasOption("hi!");
        boolean boolean12 = options4.hasOption("[]");
        boolean boolean14 = options4.hasLongOption("hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options18 = options4.addOption("[]", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test171");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        boolean boolean2 = optionGroup0.isRequired();
        optionGroup0.setRequired(true);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test172");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup4 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str5 = optionGroup4.getSelected();
        optionGroup4.setRequired(false);
        org.apache.commons.cli.Options options8 = options0.addOptionGroup(optionGroup4);
        java.lang.String str9 = options0.toString();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str9, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test173");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs(1);
        org.apache.commons.cli.Option.Builder builder12 = builder7.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test174");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        java.util.List<java.lang.String> strList13 = option10.getValuesList();
        option10.setLongOpt("[ Options: [ short {} ] [ long {} ]");
        option10.setArgs((int) ' ');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strList13);
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test175");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        java.lang.String str13 = option10.getSince();
        option10.setArgName("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        boolean boolean16 = option10.isRequired();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test176");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("hi!", "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test177");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = options11.addOptions(options15);
        boolean boolean21 = options15.hasOption("hi!");
        boolean boolean23 = options15.hasOption("[]");
        boolean boolean25 = options15.hasLongOption("hi!");
        org.apache.commons.cli.Options options26 = options8.addOptions(options15);
        java.util.List<java.lang.String> strList28 = options26.getMatchingOptions("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(options26);
        org.junit.Assert.assertNotNull(strList28);
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test178");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasLongOption("[]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options4.getOptionGroups();
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        java.lang.String str13 = options12.toString();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options12.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = new org.apache.commons.cli.Options();
        java.lang.String str20 = options19.toString();
        java.util.List<org.apache.commons.cli.Option> optionList21 = options19.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList22 = options19.helpOptions();
        org.apache.commons.cli.Options options23 = options15.addOptions(options19);
        boolean boolean25 = options23.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options26 = new org.apache.commons.cli.Options();
        java.lang.String str27 = options26.toString();
        java.util.List<org.apache.commons.cli.Option> optionList28 = options26.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList29 = options26.helpOptions();
        org.apache.commons.cli.Options options30 = options23.addOptions(options26);
        boolean boolean32 = options26.hasShortOption("");
        boolean boolean34 = options26.hasLongOption("[]");
        org.apache.commons.cli.Options options35 = options12.addOptions(options26);
        org.apache.commons.cli.Options options36 = options4.addOptions(options26);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection37 = options4.getOptionGroups();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str13, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str20, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList21);
        org.junit.Assert.assertNotNull(optionList22);
        org.junit.Assert.assertNotNull(options23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str27, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList28);
        org.junit.Assert.assertNotNull(optionList29);
        org.junit.Assert.assertNotNull(options30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertNotNull(options36);
        org.junit.Assert.assertNotNull(optionGroupCollection37);
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test179");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.lang.String str2 = optionGroup0.toString();
        optionGroup0.setRequired(true);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[]" + "'", str2, "[]");
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test180");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        option10.setRequired(true);
        java.lang.String str15 = option10.getOpt();
        int int16 = option10.getId();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 91 + "'", int16 == 91);
    }

    @Test
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test181");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        java.util.List<?> wildcardList10 = options8.getRequiredOptions();
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder11.argName("");
        org.apache.commons.cli.Option.Builder builder15 = builder13.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder18 = builder15.hasArg(true);
        org.apache.commons.cli.Option.Builder builder20 = builder15.longOpt("[]");
        org.apache.commons.cli.Option option21 = builder15.build();
        boolean boolean22 = option21.isRequired();
        boolean boolean23 = option21.isValuesEmpty();
        option21.setRequired(true);
        int int26 = option21.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup27 = options8.getOptionGroup(option21);
        option21.setRequired(true);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNotNull(wildcardList10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(option21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 1 + "'", int26 == 1);
        org.junit.Assert.assertNull(optionGroup27);
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test182");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        org.apache.commons.cli.Option.Builder builder21 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder23 = builder21.argName("");
        org.apache.commons.cli.Option.Builder builder25 = builder23.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder26 = builder25.hasArgs();
        org.apache.commons.cli.Option.Builder builder28 = builder25.hasArg(true);
        org.apache.commons.cli.Option.Builder builder30 = builder25.longOpt("[]");
        org.apache.commons.cli.Option option31 = builder25.build();
        boolean boolean32 = option31.isRequired();
        boolean boolean33 = option31.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter34 = option31.getConverter();
        boolean boolean35 = option31.isDeprecated();
        java.lang.Object obj36 = option31.clone();
        org.apache.commons.cli.OptionGroup optionGroup37 = options0.getOptionGroup(option31);
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(option31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(wildcardConverter34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(obj36);
        org.junit.Assert.assertEquals(obj36.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj36), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj36), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(optionGroup37);
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test183");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.acceptsArg();
        int int14 = option10.getArgs();
        boolean boolean15 = option10.hasValueSeparator();
        java.lang.String str16 = option10.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
    }

    @Test
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test184");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        org.apache.commons.cli.OptionGroup optionGroup21 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str22 = optionGroup21.getSelected();
        java.util.Collection<java.lang.String> strCollection23 = optionGroup21.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection24 = optionGroup21.getOptions();
        org.apache.commons.cli.Option option25 = null;
        optionGroup21.setSelected(option25);
        org.apache.commons.cli.Options options27 = options0.addOptionGroup(optionGroup21);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection28 = options27.getOptionGroups();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNotNull(strCollection23);
        org.junit.Assert.assertNotNull(optionCollection24);
        org.junit.Assert.assertNotNull(options27);
        org.junit.Assert.assertNotNull(optionGroupCollection28);
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test185");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.isRequired();
        java.lang.String str14 = option10.toDeprecatedString();
        java.util.List<java.lang.String> strList15 = option10.getValuesList();
        boolean boolean16 = option10.requiresArg();
        java.lang.String str17 = option10.getOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(strList15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test186");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null [] [ARG] :: null :: class java.lang.String ]", "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test187");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]", false, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test188");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", true, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test189");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder16 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder18 = builder16.required();
        boolean boolean19 = option10.equals((java.lang.Object) builder16);
        char char20 = option10.getValueSeparator();
        java.lang.String str21 = option10.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '\000' + "'", char20 == '\000');
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test190");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        java.lang.String str21 = options20.toString();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options24 = options20.addOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]", "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]" + "'", str21, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test191");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasLongOption("[]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options4.getOptionGroups();
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        java.lang.String str13 = options12.toString();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options12.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = new org.apache.commons.cli.Options();
        java.lang.String str20 = options19.toString();
        java.util.List<org.apache.commons.cli.Option> optionList21 = options19.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList22 = options19.helpOptions();
        org.apache.commons.cli.Options options23 = options15.addOptions(options19);
        boolean boolean25 = options23.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options26 = new org.apache.commons.cli.Options();
        java.lang.String str27 = options26.toString();
        java.util.List<org.apache.commons.cli.Option> optionList28 = options26.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList29 = options26.helpOptions();
        org.apache.commons.cli.Options options30 = options23.addOptions(options26);
        boolean boolean32 = options26.hasShortOption("");
        boolean boolean34 = options26.hasLongOption("[]");
        org.apache.commons.cli.Options options35 = options12.addOptions(options26);
        org.apache.commons.cli.Options options36 = options4.addOptions(options26);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options39 = options4.addOption("[]", "[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str13, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str20, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList21);
        org.junit.Assert.assertNotNull(optionList22);
        org.junit.Assert.assertNotNull(options23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str27, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList28);
        org.junit.Assert.assertNotNull(optionList29);
        org.junit.Assert.assertNotNull(options30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertNotNull(options36);
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test192");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        boolean boolean2 = options0.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option option4 = options0.getOption("hi!");
        java.lang.String str5 = options0.toString();
        org.apache.commons.cli.Options options6 = new org.apache.commons.cli.Options();
        java.lang.String str7 = options6.toString();
        java.util.List<org.apache.commons.cli.Option> optionList8 = options6.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList9 = options6.helpOptions();
        org.apache.commons.cli.Options options10 = new org.apache.commons.cli.Options();
        java.lang.String str11 = options10.toString();
        java.util.List<org.apache.commons.cli.Option> optionList12 = options10.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options10.helpOptions();
        org.apache.commons.cli.Options options14 = options6.addOptions(options10);
        boolean boolean16 = options14.hasShortOption("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection17 = options14.getOptionGroups();
        org.apache.commons.cli.Options options18 = options0.addOptions(options14);
        boolean boolean20 = options14.hasShortOption("[ Options: [ short {} ] [ long {} ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options24 = options14.addOption("[]", false, "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str7, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str11, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList12);
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(options14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection17);
        org.junit.Assert.assertNotNull(options18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test193");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        java.lang.String str13 = option10.getSince();
        java.lang.String str15 = option10.getValue((int) (short) 1);
        option10.setOptionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test194");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder0.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option5 = builder4.get();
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
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test195");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        java.lang.String str12 = option10.getOpt();
        java.lang.Object obj13 = null;
        option10.setType(obj13);
        java.lang.String str15 = option10.getArgName();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option10.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertNotNull(wildcardConverter16);
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test196");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        java.util.List<java.lang.String> strList11 = options8.getMatchingOptions("");
        boolean boolean13 = options8.hasLongOption("[]");
        boolean boolean15 = options8.hasOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNotNull(strList11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test197");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasLongOption("[]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options4.getOptionGroups();
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        java.lang.String str13 = options12.toString();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options12.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = new org.apache.commons.cli.Options();
        java.lang.String str20 = options19.toString();
        java.util.List<org.apache.commons.cli.Option> optionList21 = options19.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList22 = options19.helpOptions();
        org.apache.commons.cli.Options options23 = options15.addOptions(options19);
        boolean boolean25 = options23.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options26 = new org.apache.commons.cli.Options();
        java.lang.String str27 = options26.toString();
        java.util.List<org.apache.commons.cli.Option> optionList28 = options26.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList29 = options26.helpOptions();
        org.apache.commons.cli.Options options30 = options23.addOptions(options26);
        boolean boolean32 = options26.hasShortOption("");
        boolean boolean34 = options26.hasLongOption("[]");
        org.apache.commons.cli.Options options35 = options12.addOptions(options26);
        org.apache.commons.cli.Options options36 = options4.addOptions(options26);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options41 = options36.addRequiredOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]", "[]", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str13, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str20, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList21);
        org.junit.Assert.assertNotNull(optionList22);
        org.junit.Assert.assertNotNull(options23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str27, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList28);
        org.junit.Assert.assertNotNull(optionList29);
        org.junit.Assert.assertNotNull(options30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertNotNull(options36);
    }

    @Test
    public void test198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test198");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.requiresArg();
        java.lang.Object obj12 = option10.clone();
        java.lang.String str13 = option10.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test199");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        java.lang.String str12 = option10.getOpt();
        boolean boolean13 = option10.isDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test200");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        char char12 = option10.getValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
    }

    @Test
    public void test201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test201");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        org.apache.commons.cli.Options options3 = new org.apache.commons.cli.Options();
        java.lang.String str4 = options3.toString();
        java.util.List<org.apache.commons.cli.Option> optionList5 = options3.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options3.helpOptions();
        org.apache.commons.cli.Options options7 = new org.apache.commons.cli.Options();
        java.lang.String str8 = options7.toString();
        java.util.List<org.apache.commons.cli.Option> optionList9 = options7.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList10 = options7.helpOptions();
        org.apache.commons.cli.Options options11 = options3.addOptions(options7);
        boolean boolean13 = options11.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options14 = new org.apache.commons.cli.Options();
        java.lang.String str15 = options14.toString();
        java.util.List<org.apache.commons.cli.Option> optionList16 = options14.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options14.helpOptions();
        org.apache.commons.cli.Options options18 = options11.addOptions(options14);
        boolean boolean20 = options14.hasShortOption("");
        boolean boolean22 = options14.hasLongOption("[]");
        org.apache.commons.cli.Options options23 = options0.addOptions(options14);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection24 = options0.getOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str4, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList5);
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str8, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNotNull(optionList10);
        org.junit.Assert.assertNotNull(options11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str15, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList16);
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(options18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(options23);
        org.junit.Assert.assertNotNull(optionCollection24);
    }

    @Test
    public void test202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test202");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.getSelected();
        boolean boolean5 = optionGroup0.isSelected();
        org.apache.commons.cli.Options options6 = new org.apache.commons.cli.Options();
        boolean boolean8 = options6.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option option10 = options6.getOption("hi!");
        java.util.List<java.lang.String> strList12 = options6.getMatchingOptions("[]");
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder17.hasArg(true);
        org.apache.commons.cli.Option.Builder builder22 = builder17.longOpt("[]");
        org.apache.commons.cli.Option option23 = builder17.build();
        boolean boolean24 = option23.isRequired();
        boolean boolean25 = option23.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter26 = option23.getConverter();
        java.lang.String str27 = option23.getLongOpt();
        java.lang.Object obj28 = option23.clone();
        boolean boolean29 = option23.hasArg();
        boolean boolean30 = option23.hasOptionalArg();
        org.apache.commons.cli.Options options31 = options6.addOption(option23);
        optionGroup0.setSelected(option23);
        java.lang.String str33 = option23.getKey();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(option10);
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(wildcardConverter26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
        org.junit.Assert.assertNotNull(obj28);
        org.junit.Assert.assertEquals(obj28.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(options31);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "[]" + "'", str33, "[]");
    }

    @Test
    public void test203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test203");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder10 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder11 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder13 = builder6.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test204");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        boolean boolean16 = option10.hasArgName();
        option10.setArgName("");
        org.apache.commons.cli.Option.Builder builder19 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder21 = builder19.argName("");
        org.apache.commons.cli.Option.Builder builder23 = builder21.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder24 = builder23.hasArgs();
        org.apache.commons.cli.Option.Builder builder26 = builder23.hasArg(true);
        org.apache.commons.cli.Option.Builder builder28 = builder23.longOpt("[]");
        org.apache.commons.cli.Option option29 = builder23.build();
        boolean boolean30 = option29.isRequired();
        boolean boolean31 = option29.isValuesEmpty();
        boolean boolean32 = option29.acceptsArg();
        boolean boolean33 = option10.equals((java.lang.Object) boolean32);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(option29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test205");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        boolean boolean3 = options0.hasShortOption("hi!");
        boolean boolean5 = options0.hasLongOption("hi!");
        boolean boolean7 = options0.hasShortOption("hi!");
        java.util.List<org.apache.commons.cli.Option> optionList8 = options0.helpOptions();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(optionList8);
    }

    @Test
    public void test206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test206");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        org.apache.commons.cli.Option option4 = options0.getOption("");
        java.lang.String str5 = options0.toString();
        boolean boolean7 = options0.hasLongOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options12 = options0.addRequiredOption("[ Option null [] [ARG] :: null :: class java.lang.String ]", "hi!", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test207");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder12.argName("hi!");
        org.apache.commons.cli.Option.Builder builder16 = builder14.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder18 = builder14.argName("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
    }

    @Test
    public void test208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test208");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option.Builder builder4 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder6 = builder4.argName("");
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder8.hasArg(true);
        org.apache.commons.cli.Option.Builder builder13 = builder8.longOpt("[]");
        org.apache.commons.cli.Option option14 = builder8.build();
        boolean boolean15 = option14.isRequired();
        boolean boolean16 = option14.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter17 = option14.getConverter();
        java.lang.String str18 = option14.getLongOpt();
        java.lang.Object obj19 = option14.clone();
        boolean boolean20 = option14.hasArg();
        boolean boolean21 = option14.hasOptionalArg();
        optionGroup0.setSelected(option14);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection23 = optionGroup0.getOptions();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(wildcardConverter17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(optionCollection23);
    }

    @Test
    public void test209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test209");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        java.lang.String str13 = option10.getKey();
        java.lang.String str14 = option10.toString();
        java.lang.String str15 = option10.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str14, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[]" + "'", str15, "[]");
    }

    @Test
    public void test210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test210");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        org.apache.commons.cli.Options options3 = new org.apache.commons.cli.Options();
        java.lang.String str4 = options3.toString();
        java.util.List<org.apache.commons.cli.Option> optionList5 = options3.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options3.helpOptions();
        org.apache.commons.cli.Options options7 = new org.apache.commons.cli.Options();
        java.lang.String str8 = options7.toString();
        java.util.List<org.apache.commons.cli.Option> optionList9 = options7.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList10 = options7.helpOptions();
        org.apache.commons.cli.Options options11 = options3.addOptions(options7);
        boolean boolean13 = options11.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options14 = new org.apache.commons.cli.Options();
        java.lang.String str15 = options14.toString();
        java.util.List<org.apache.commons.cli.Option> optionList16 = options14.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options14.helpOptions();
        org.apache.commons.cli.Options options18 = options11.addOptions(options14);
        boolean boolean20 = options14.hasShortOption("");
        boolean boolean22 = options14.hasLongOption("[]");
        org.apache.commons.cli.Options options23 = options0.addOptions(options14);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection24 = options14.getOptionGroups();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str4, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList5);
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str8, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNotNull(optionList10);
        org.junit.Assert.assertNotNull(options11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str15, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList16);
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(options18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(options23);
        org.junit.Assert.assertNotNull(optionGroupCollection24);
    }

    @Test
    public void test211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test211");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.lang.String str3 = optionGroup0.toString();
        optionGroup0.setRequired(false);
        boolean boolean6 = optionGroup0.isRequired();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[]" + "'", str3, "[]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test212");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasLongOption("[]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options4.getOptionGroups();
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        java.lang.String str13 = options12.toString();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options12.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = new org.apache.commons.cli.Options();
        java.lang.String str20 = options19.toString();
        java.util.List<org.apache.commons.cli.Option> optionList21 = options19.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList22 = options19.helpOptions();
        org.apache.commons.cli.Options options23 = options15.addOptions(options19);
        boolean boolean25 = options23.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options26 = new org.apache.commons.cli.Options();
        java.lang.String str27 = options26.toString();
        java.util.List<org.apache.commons.cli.Option> optionList28 = options26.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList29 = options26.helpOptions();
        org.apache.commons.cli.Options options30 = options23.addOptions(options26);
        boolean boolean32 = options26.hasShortOption("");
        boolean boolean34 = options26.hasLongOption("[]");
        org.apache.commons.cli.Options options35 = options12.addOptions(options26);
        org.apache.commons.cli.Options options36 = options4.addOptions(options26);
        boolean boolean38 = options36.hasLongOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str13, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str20, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList21);
        org.junit.Assert.assertNotNull(optionList22);
        org.junit.Assert.assertNotNull(options23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str27, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList28);
        org.junit.Assert.assertNotNull(optionList29);
        org.junit.Assert.assertNotNull(options30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertNotNull(options36);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
    }

    @Test
    public void test213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test213");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasLongOption("[]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options4.getOptionGroups();
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        java.lang.String str13 = options12.toString();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options12.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = new org.apache.commons.cli.Options();
        java.lang.String str20 = options19.toString();
        java.util.List<org.apache.commons.cli.Option> optionList21 = options19.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList22 = options19.helpOptions();
        org.apache.commons.cli.Options options23 = options15.addOptions(options19);
        boolean boolean25 = options23.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options26 = new org.apache.commons.cli.Options();
        java.lang.String str27 = options26.toString();
        java.util.List<org.apache.commons.cli.Option> optionList28 = options26.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList29 = options26.helpOptions();
        org.apache.commons.cli.Options options30 = options23.addOptions(options26);
        boolean boolean32 = options26.hasShortOption("");
        boolean boolean34 = options26.hasLongOption("[]");
        org.apache.commons.cli.Options options35 = options12.addOptions(options26);
        org.apache.commons.cli.Options options36 = options4.addOptions(options26);
        java.util.List<org.apache.commons.cli.Option> optionList37 = options26.helpOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str13, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str20, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList21);
        org.junit.Assert.assertNotNull(optionList22);
        org.junit.Assert.assertNotNull(options23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str27, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList28);
        org.junit.Assert.assertNotNull(optionList29);
        org.junit.Assert.assertNotNull(options30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertNotNull(options36);
        org.junit.Assert.assertNotNull(optionList37);
    }

    @Test
    public void test214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test214");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        boolean boolean14 = option10.isDeprecated();
        boolean boolean15 = option10.hasArg();
        boolean boolean16 = option10.isValuesEmpty();
        java.lang.String str17 = option10.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str17, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test215");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        org.apache.commons.cli.OptionGroup optionGroup9 = new org.apache.commons.cli.OptionGroup();
        optionGroup9.setRequired(false);
        org.apache.commons.cli.Options options12 = options8.addOptionGroup(optionGroup9);
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder17.hasArg(true);
        org.apache.commons.cli.Option.Builder builder22 = builder17.longOpt("[]");
        org.apache.commons.cli.Option option23 = builder17.build();
        boolean boolean24 = option23.isRequired();
        boolean boolean25 = option23.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter26 = option23.getConverter();
        java.lang.String str27 = option23.getLongOpt();
        java.lang.Object obj28 = option23.clone();
        org.apache.commons.cli.Options options29 = options8.addOption(option23);
        org.apache.commons.cli.OptionGroup optionGroup30 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str31 = optionGroup30.getSelected();
        java.util.Collection<java.lang.String> strCollection32 = optionGroup30.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection33 = optionGroup30.getOptions();
        java.lang.String str34 = optionGroup30.getSelected();
        org.apache.commons.cli.Options options35 = options8.addOptionGroup(optionGroup30);
        org.apache.commons.cli.Option.Builder builder36 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder38 = builder36.argName("");
        org.apache.commons.cli.Option.Builder builder40 = builder38.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder41 = builder40.hasArgs();
        org.apache.commons.cli.Option.Builder builder43 = builder40.hasArg(true);
        org.apache.commons.cli.Option.Builder builder45 = builder40.longOpt("[]");
        org.apache.commons.cli.Option option46 = builder40.build();
        boolean boolean47 = option46.isRequired();
        boolean boolean48 = option46.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter49 = option46.getConverter();
        java.lang.String str50 = option46.getLongOpt();
        java.lang.Object obj51 = option46.clone();
        boolean boolean52 = option46.hasArgName();
        java.lang.Object obj53 = option46.getType();
        org.apache.commons.cli.Options options54 = options8.addOption(option46);
        boolean boolean56 = options54.hasShortOption("hi!");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection57 = options54.getOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(options12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(wildcardConverter26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
        org.junit.Assert.assertNotNull(obj28);
        org.junit.Assert.assertEquals(obj28.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options29);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNotNull(strCollection32);
        org.junit.Assert.assertNotNull(optionCollection33);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(option46);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertNotNull(wildcardConverter49);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "[]" + "'", str50, "[]");
        org.junit.Assert.assertNotNull(obj51);
        org.junit.Assert.assertEquals(obj51.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj51), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj51), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertNotNull(obj53);
        org.junit.Assert.assertEquals(obj53.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj53), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj53), "class java.lang.String");
        org.junit.Assert.assertNotNull(options54);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNotNull(optionCollection57);
    }

    @Test
    public void test216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test216");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder5.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test217");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(optionCollection5);
    }

    @Test
    public void test218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test218");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        org.apache.commons.cli.OptionGroup optionGroup9 = new org.apache.commons.cli.OptionGroup();
        optionGroup9.setRequired(false);
        org.apache.commons.cli.Options options12 = options8.addOptionGroup(optionGroup9);
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder17.hasArg(true);
        org.apache.commons.cli.Option.Builder builder22 = builder17.longOpt("[]");
        org.apache.commons.cli.Option option23 = builder17.build();
        boolean boolean24 = option23.isRequired();
        boolean boolean25 = option23.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter26 = option23.getConverter();
        java.lang.String str27 = option23.getLongOpt();
        java.lang.Object obj28 = option23.clone();
        org.apache.commons.cli.Options options29 = options8.addOption(option23);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options34 = options29.addRequiredOption("[--hi!]", "[ Options: [ short {} ] [ long {} ]", false, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(options12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(wildcardConverter26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
        org.junit.Assert.assertNotNull(obj28);
        org.junit.Assert.assertEquals(obj28.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options29);
    }

    @Test
    public void test219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test219");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder10 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder11 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option option14 = builder11.build();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder16 = builder11.option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
    }

    @Test
    public void test220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test220");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.acceptsArg();
        int int14 = option10.getArgs();
        java.lang.String str15 = option10.toDeprecatedString();
        boolean boolean16 = option10.hasLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test221");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        java.util.List<java.lang.String> strList22 = options0.getMatchingOptions("hi!");
        java.lang.String str23 = options0.toString();
        java.lang.Class<?> wildcardClass24 = options0.getClass();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNotNull(strList22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]" + "'", str23, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(wildcardClass24);
    }

    @Test
    public void test222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test222");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        org.apache.commons.cli.Option.Builder builder21 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder23 = builder21.argName("");
        org.apache.commons.cli.Option.Builder builder25 = builder23.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder26 = builder25.hasArgs();
        org.apache.commons.cli.Option.Builder builder28 = builder25.hasArg(true);
        org.apache.commons.cli.Option.Builder builder30 = builder25.longOpt("[]");
        org.apache.commons.cli.Option option31 = builder25.build();
        boolean boolean32 = option31.isRequired();
        boolean boolean33 = option31.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter34 = option31.getConverter();
        java.lang.String str35 = option31.toDeprecatedString();
        java.util.List<java.lang.String> strList36 = option31.getValuesList();
        boolean boolean37 = option15.equals((java.lang.Object) option31);
        option15.setDescription("hi!");
        org.apache.commons.cli.Option.Builder builder40 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder42 = builder40.argName("");
        org.apache.commons.cli.Option.Builder builder43 = builder42.hasArg();
        org.apache.commons.cli.Option.Builder builder45 = builder42.hasArg(false);
        // The following exception was thrown during execution in test generation
        try {
            option15.setType((java.lang.Object) builder42);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option$Builder cannot be cast to class java.lang.Class (org.apache.commons.cli.Option$Builder is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(option31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(wildcardConverter34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "" + "'", str35, "");
        org.junit.Assert.assertNotNull(strList36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder45);
    }

    @Test
    public void test223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test223");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.lang.String str2 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        org.apache.commons.cli.Option.Builder builder4 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder6 = builder4.argName("");
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder8.hasArg(true);
        org.apache.commons.cli.Option.Builder builder13 = builder8.longOpt("[]");
        org.apache.commons.cli.Option option14 = builder8.build();
        boolean boolean15 = option14.isRequired();
        optionGroup0.setSelected(option14);
        option14.setDescription("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[]" + "'", str2, "[]");
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test224");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs(1);
        org.apache.commons.cli.Option.Builder builder12 = builder11.required();
        org.apache.commons.cli.Option.Builder builder14 = builder12.valueSeparator(' ');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test225");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasShortOption("");
        java.util.List<?> wildcardList11 = options4.getRequiredOptions();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options14 = options4.addOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(wildcardList11);
    }

    @Test
    public void test226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test226");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option5 = builder4.get();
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
    public void test227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test227");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", "[ Option null [] [ARG] :: null :: class java.lang.String ]", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test228");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        boolean boolean19 = options8.hasOption("[ Options: [ short {} ] [ long {} ]");
        boolean boolean21 = options8.hasShortOption("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options26 = options8.addOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", "[ Option null [] [ARG] :: null :: class java.lang.String ]", false, "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test229");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.hasArgs();
        java.lang.Class<?> wildcardClass6 = builder5.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test230");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        boolean boolean14 = option10.isDeprecated();
        option10.setOptionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test231");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        org.apache.commons.cli.Option.Builder builder21 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder23 = builder21.argName("");
        org.apache.commons.cli.Option.Builder builder25 = builder23.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder26 = builder25.hasArgs();
        org.apache.commons.cli.Option.Builder builder28 = builder25.hasArg(true);
        org.apache.commons.cli.Option.Builder builder30 = builder25.longOpt("[]");
        org.apache.commons.cli.Option option31 = builder25.build();
        boolean boolean32 = option31.isRequired();
        boolean boolean33 = option31.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter34 = option31.getConverter();
        java.lang.String str35 = option31.toDeprecatedString();
        java.util.List<java.lang.String> strList36 = option31.getValuesList();
        boolean boolean37 = option15.equals((java.lang.Object) option31);
        boolean boolean38 = option31.isRequired();
        boolean boolean39 = option31.isRequired();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(option31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(wildcardConverter34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "" + "'", str35, "");
        org.junit.Assert.assertNotNull(strList36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
    }

    @Test
    public void test232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test232");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder18.argName("");
        org.apache.commons.cli.Option.Builder builder22 = builder20.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder23 = builder22.hasArgs();
        org.apache.commons.cli.Option.Builder builder25 = builder22.hasArg(true);
        org.apache.commons.cli.Option.Builder builder27 = builder22.longOpt("[]");
        org.apache.commons.cli.Option option28 = builder22.build();
        boolean boolean29 = option28.requiresArg();
        org.apache.commons.cli.OptionGroup optionGroup30 = optionGroup11.addOption(option28);
        org.apache.commons.cli.Option.Builder builder31 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder33 = builder31.argName("");
        org.apache.commons.cli.Option.Builder builder35 = builder33.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder36 = builder35.hasArgs();
        org.apache.commons.cli.Option.Builder builder38 = builder35.hasArg(true);
        org.apache.commons.cli.Option.Builder builder40 = builder35.longOpt("[]");
        org.apache.commons.cli.Option option41 = builder35.build();
        boolean boolean42 = option41.isRequired();
        boolean boolean43 = option41.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter44 = option41.getConverter();
        java.lang.String str45 = option41.getLongOpt();
        java.lang.Object obj46 = option41.clone();
        java.lang.String str47 = option41.getValue();
        option41.clearValues();
        optionGroup11.setSelected(option41);
        boolean boolean50 = optionGroup11.isRequired();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(option28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(optionGroup30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(option41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNotNull(wildcardConverter44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "[]" + "'", str45, "[]");
        org.junit.Assert.assertNotNull(obj46);
        org.junit.Assert.assertEquals(obj46.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj46), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj46), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str47);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
    }

    @Test
    public void test233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test233");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        java.lang.Object obj17 = option10.getType();
        boolean boolean18 = option10.hasArg();
        boolean boolean19 = option10.isDeprecated();
        boolean boolean20 = option10.hasValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test234");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test235");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        boolean boolean14 = option10.isDeprecated();
        boolean boolean15 = option10.hasArg();
        boolean boolean16 = option10.acceptsArg();
        java.lang.String str17 = option10.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
    }

    @Test
    public void test236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test236");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasOption("hi!");
        boolean boolean12 = options4.hasOption("[]");
        java.util.List<org.apache.commons.cli.Option> optionList13 = options4.helpOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection14 = options4.getOptionGroups();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionGroupCollection14);
    }

    @Test
    public void test237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test237");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.isRequired();
        boolean boolean14 = option10.hasArgName();
        java.lang.String str15 = option10.getDescription();
        java.lang.String[] strArray16 = option10.getValues();
        option10.setArgName("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(strArray16);
    }

    @Test
    public void test238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test238");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = null;
        org.apache.commons.cli.Option.Builder builder13 = builder11.deprecated(deprecatedAttributes12);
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
    public void test239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test239");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options14 = options8.addOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", true, "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test240");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasShortOption("");
        java.util.List<java.lang.String> strList12 = options4.getMatchingOptions("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strList12);
    }

    @Test
    public void test241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test241");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        java.lang.Object obj17 = option10.getType();
        java.lang.String str18 = option10.getValue();
        java.lang.Object obj19 = option10.clone();
        java.lang.String str21 = option10.getValue("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str21, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test242");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        java.lang.String str11 = option10.getValue();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter12 = option10.getConverter();
        java.lang.String str13 = option10.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNotNull(wildcardConverter12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
    }

    @Test
    public void test243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test243");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder7 = builder3.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder3.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test244");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        org.apache.commons.cli.OptionGroup optionGroup9 = new org.apache.commons.cli.OptionGroup();
        optionGroup9.setRequired(false);
        org.apache.commons.cli.Options options12 = options8.addOptionGroup(optionGroup9);
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder17.hasArg(true);
        org.apache.commons.cli.Option.Builder builder22 = builder17.longOpt("[]");
        org.apache.commons.cli.Option option23 = builder17.build();
        boolean boolean24 = option23.isRequired();
        boolean boolean25 = option23.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter26 = option23.getConverter();
        java.lang.String str27 = option23.getLongOpt();
        java.lang.Object obj28 = option23.clone();
        org.apache.commons.cli.Options options29 = options8.addOption(option23);
        org.apache.commons.cli.OptionGroup optionGroup30 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str31 = optionGroup30.getSelected();
        java.util.Collection<java.lang.String> strCollection32 = optionGroup30.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection33 = optionGroup30.getOptions();
        java.lang.String str34 = optionGroup30.getSelected();
        org.apache.commons.cli.Options options35 = options8.addOptionGroup(optionGroup30);
        org.apache.commons.cli.OptionGroup optionGroup36 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str37 = optionGroup36.getSelected();
        java.lang.String str38 = optionGroup36.getSelected();
        boolean boolean39 = optionGroup36.isSelected();
        org.apache.commons.cli.Options options40 = options8.addOptionGroup(optionGroup36);
        boolean boolean42 = options8.hasOption("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options47 = options8.addOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", "[]", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(options12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(wildcardConverter26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
        org.junit.Assert.assertNotNull(obj28);
        org.junit.Assert.assertEquals(obj28.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options29);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNotNull(strCollection32);
        org.junit.Assert.assertNotNull(optionCollection33);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertNull(str37);
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(options40);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
    }

    @Test
    public void test245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test245");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        org.apache.commons.cli.Option option4 = null;
        optionGroup0.setSelected(option4);
        boolean boolean6 = optionGroup0.isSelected();
        boolean boolean7 = optionGroup0.isSelected();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test246");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs(1);
        org.apache.commons.cli.Option.Builder builder13 = builder11.numberOfArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder15 = builder13.desc("hi!");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test247");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        boolean boolean18 = optionGroup11.isSelected();
        java.util.Collection<java.lang.String> strCollection19 = optionGroup11.getNames();
        boolean boolean20 = optionGroup11.isSelected();
        java.lang.String str21 = optionGroup11.toString();
        java.util.Collection<java.lang.String> strCollection22 = optionGroup11.getNames();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(strCollection19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertNotNull(strCollection22);
    }

    @Test
    public void test248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test248");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs(1);
        org.apache.commons.cli.Option.Builder builder12 = builder11.required();
        org.apache.commons.cli.Option.Builder builder14 = builder11.argName("[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test249");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        java.lang.String str11 = option10.getArgName();
        option10.setArgName("[--hi!]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test250");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options4 = options0.addOption("", "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test251");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasOption("hi!");
        boolean boolean12 = options4.hasOption("[]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options16 = options4.addOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test252");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        org.apache.commons.cli.OptionGroup optionGroup21 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str22 = optionGroup21.getSelected();
        java.util.Collection<java.lang.String> strCollection23 = optionGroup21.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection24 = optionGroup21.getOptions();
        org.apache.commons.cli.Option option25 = null;
        optionGroup21.setSelected(option25);
        org.apache.commons.cli.Options options27 = options0.addOptionGroup(optionGroup21);
        java.lang.String str28 = optionGroup21.toString();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNotNull(strCollection23);
        org.junit.Assert.assertNotNull(optionCollection24);
        org.junit.Assert.assertNotNull(options27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "[]" + "'", str28, "[]");
    }

    @Test
    public void test253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test253");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        java.util.List<java.lang.String> strList11 = options8.getMatchingOptions("");
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder14 = builder12.argName("");
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArgs();
        org.apache.commons.cli.Option.Builder builder19 = builder16.hasArg(true);
        org.apache.commons.cli.Option.Builder builder21 = builder16.longOpt("[]");
        org.apache.commons.cli.Option option22 = builder16.build();
        java.lang.String str24 = option22.getValue((int) 'a');
        org.apache.commons.cli.OptionGroup optionGroup25 = options8.getOptionGroup(option22);
        boolean boolean26 = option22.acceptsArg();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNotNull(strList11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(option22);
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertNull(optionGroup25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
    }

    @Test
    public void test254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test254");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options8.getOptionGroups();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection12 = options8.getOptionGroups();
        java.util.List<java.lang.String> strList14 = options8.getMatchingOptions("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection11);
        org.junit.Assert.assertNotNull(optionGroupCollection12);
        org.junit.Assert.assertNotNull(strList14);
    }

    @Test
    public void test255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test255");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        org.apache.commons.cli.Option option3 = options0.getOption("hi!");
        boolean boolean5 = options0.hasShortOption("[--[]]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNull(option3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test256");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = null;
        org.apache.commons.cli.Option.Builder builder8 = builder2.deprecated(deprecatedAttributes7);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder8.deprecated(deprecatedAttributes9);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test257");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        java.lang.String str12 = option10.getOpt();
        java.lang.Object obj13 = null;
        option10.setType(obj13);
        int int15 = option10.getId();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 91 + "'", int15 == 91);
    }

    @Test
    public void test258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test258");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        java.lang.String str11 = option10.getValue();
        option10.clearValues();
        boolean boolean13 = option10.hasArgName();
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.argName("");
        org.apache.commons.cli.Option.Builder builder18 = builder16.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder20 = builder16.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder22 = builder16.valueSeparator('#');
        // The following exception was thrown during execution in test generation
        try {
            option10.setType((java.lang.Object) builder22);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option$Builder cannot be cast to class java.lang.Class (org.apache.commons.cli.Option$Builder is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
    }

    @Test
    public void test259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test259");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        boolean boolean14 = option10.isDeprecated();
        boolean boolean15 = option10.hasArg();
        boolean boolean16 = option10.acceptsArg();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = option10.addValue("[--hi!]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test260");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        option10.setArgName("[ Options: [ short {} ] [ long {} ]");
        java.lang.String str16 = option10.getSince();
        boolean boolean17 = option10.acceptsArg();
        option10.setDescription("[]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test261");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        boolean boolean2 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        optionGroup0.setRequired(false);
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(strCollection3);
        org.junit.Assert.assertNotNull(strCollection6);
    }

    @Test
    public void test262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test262");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test263");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        option10.setArgName("[]");
        option10.setRequired(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test264");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder12.argName("hi!");
        org.apache.commons.cli.Option.Builder builder16 = builder14.argName("[ Options: [ short {} ] [ long {} ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder18 = builder14.option("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test265");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        boolean boolean3 = options0.hasShortOption("hi!");
        boolean boolean5 = options0.hasLongOption("hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options10 = options0.addOption("[ Options: [ short {} ] [ long {} ]", "hi!", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test266");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasOption("hi!");
        boolean boolean12 = options4.hasOption("[]");
        boolean boolean14 = options4.hasLongOption("hi!");
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection19 = options15.getOptions();
        java.util.List<org.apache.commons.cli.Option> optionList20 = options15.helpOptions();
        org.apache.commons.cli.Options options21 = options4.addOptions(options15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options26 = options15.addOption("[--hi!]", "[--[]]", true, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(optionCollection19);
        org.junit.Assert.assertNotNull(optionList20);
        org.junit.Assert.assertNotNull(options21);
    }

    @Test
    public void test267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test267");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        optionGroup0.setRequired(false);
        java.lang.String str4 = optionGroup0.toString();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        java.lang.String str6 = optionGroup0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
    }

    @Test
    public void test268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test268");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder6 = builder4.longOpt("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.apache.commons.cli.Option.Builder builder8 = builder4.argName("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test269");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArg();
        org.apache.commons.cli.Option.Builder builder5 = builder2.hasArg(false);
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder9 = builder7.option("[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test270");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder18.argName("");
        org.apache.commons.cli.Option.Builder builder22 = builder20.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder23 = builder22.hasArgs();
        org.apache.commons.cli.Option.Builder builder25 = builder22.hasArg(true);
        org.apache.commons.cli.Option.Builder builder27 = builder22.longOpt("[]");
        org.apache.commons.cli.Option option28 = builder22.build();
        boolean boolean29 = option28.requiresArg();
        org.apache.commons.cli.OptionGroup optionGroup30 = optionGroup11.addOption(option28);
        option28.setDescription("hi!");
        option28.setArgs((int) (byte) 1);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(option28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(optionGroup30);
    }

    @Test
    public void test271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test271");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        java.lang.String str13 = option10.getSince();
        option10.setArgName("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        java.lang.String str17 = option10.getValue("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
    }

    @Test
    public void test272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test272");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        org.apache.commons.cli.Option option11 = options8.getOption("[ Options: [ short {} ] [ long {} ]");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection12 = options8.getOptions();
        java.util.List<java.lang.String> strList14 = options8.getMatchingOptions("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNull(option11);
        org.junit.Assert.assertNotNull(optionCollection12);
        org.junit.Assert.assertNotNull(strList14);
    }

    @Test
    public void test273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test273");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder16 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder18 = builder16.required();
        boolean boolean19 = option10.equals((java.lang.Object) builder16);
        char char20 = option10.getValueSeparator();
        option10.setOptionalArg(false);
        option10.processValue("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '\000' + "'", char20 == '\000');
    }

    @Test
    public void test274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test274");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[--[]]", "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test275");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.since("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder9.numberOfArgs(10);
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test276");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test277");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.toDeprecatedString();
        java.util.List<java.lang.String> strList15 = option10.getValuesList();
        int int16 = option10.getArgs();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter17 = option10.getConverter();
        boolean boolean18 = option10.isDeprecated();
        boolean boolean19 = option10.hasArgName();
        option10.setArgName("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(strList15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 1 + "'", int16 == 1);
        org.junit.Assert.assertNotNull(wildcardConverter17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test278");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.List<?> wildcardList2 = options0.getRequiredOptions();
        boolean boolean4 = options0.hasLongOption("[]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options9 = options0.addOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(wildcardList2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test279");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = null;
        org.apache.commons.cli.Option.Builder builder8 = builder6.deprecated(deprecatedAttributes7);
        org.apache.commons.cli.Option.Builder builder10 = builder6.numberOfArgs(32);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test280");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options21 = options8.addOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", true, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
    }

    @Test
    public void test281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test281");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        java.util.List<java.lang.String> strList22 = options0.getMatchingOptions("hi!");
        java.lang.String str23 = options0.toString();
        boolean boolean25 = options0.hasLongOption("");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection26 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection27 = options0.getOptions();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNotNull(strList22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]" + "'", str23, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(optionCollection26);
        org.junit.Assert.assertNotNull(optionCollection27);
    }

    @Test
    public void test282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test282");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArg();
        org.apache.commons.cli.Option.Builder builder13 = builder11.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test283");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.desc("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder13 = builder11.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder14 = builder13.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test284");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        org.apache.commons.cli.Options options3 = new org.apache.commons.cli.Options();
        java.lang.String str4 = options3.toString();
        java.util.List<org.apache.commons.cli.Option> optionList5 = options3.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options3.helpOptions();
        org.apache.commons.cli.Options options7 = new org.apache.commons.cli.Options();
        java.lang.String str8 = options7.toString();
        java.util.List<org.apache.commons.cli.Option> optionList9 = options7.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList10 = options7.helpOptions();
        org.apache.commons.cli.Options options11 = options3.addOptions(options7);
        boolean boolean13 = options11.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options14 = new org.apache.commons.cli.Options();
        java.lang.String str15 = options14.toString();
        java.util.List<org.apache.commons.cli.Option> optionList16 = options14.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options14.helpOptions();
        org.apache.commons.cli.Options options18 = options11.addOptions(options14);
        boolean boolean20 = options14.hasShortOption("");
        boolean boolean22 = options14.hasLongOption("[]");
        org.apache.commons.cli.Options options23 = options0.addOptions(options14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options28 = options14.addOption("", "[ Option null [] [ARG] :: null :: class java.lang.String ]", false, "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str4, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList5);
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str8, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNotNull(optionList10);
        org.junit.Assert.assertNotNull(options11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str15, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList16);
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(options18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(options23);
    }

    @Test
    public void test285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test285");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.desc("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.hasArg(true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option8 = builder3.get();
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
    public void test286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test286");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = options8.addOptions(options11);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection16 = options8.getOptions();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options8.helpOptions();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options22 = options8.addOption("[ Option null [] [ARG] :: null :: class java.lang.String ]", "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", false, "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertNotNull(options15);
        org.junit.Assert.assertNotNull(optionCollection16);
        org.junit.Assert.assertNotNull(optionList17);
    }

    @Test
    public void test287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test287");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<?> wildcardList9 = options4.getRequiredOptions();
        java.util.List<?> wildcardList10 = options4.getRequiredOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(wildcardList9);
        org.junit.Assert.assertNotNull(wildcardList10);
    }

    @Test
    public void test288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test288");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]", "[--hi!]", false, "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test289");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        org.apache.commons.cli.Option option11 = options8.getOption("[ Options: [ short {} ] [ long {} ]");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection12 = options8.getOptions();
        org.apache.commons.cli.Option option14 = options8.getOption("[--hi!]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNull(option11);
        org.junit.Assert.assertNotNull(optionCollection12);
        org.junit.Assert.assertNull(option14);
    }

    @Test
    public void test290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test290");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArg();
        org.apache.commons.cli.Option.Builder builder5 = builder2.valueSeparator('#');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test291");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        boolean boolean16 = option10.hasArg();
        boolean boolean17 = option10.hasOptionalArg();
        boolean boolean18 = option10.requiresArg();
        org.apache.commons.cli.Options options19 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection20 = options19.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection21 = options19.getOptionGroups();
        boolean boolean23 = options19.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder24 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder26 = builder24.argName("");
        org.apache.commons.cli.Option.Builder builder28 = builder26.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder29 = builder28.hasArgs();
        org.apache.commons.cli.Option.Builder builder31 = builder28.hasArg(true);
        org.apache.commons.cli.Option.Builder builder33 = builder28.longOpt("[]");
        org.apache.commons.cli.Option option34 = builder28.build();
        boolean boolean35 = option34.isRequired();
        boolean boolean36 = option34.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter37 = option34.getConverter();
        boolean boolean38 = option34.isDeprecated();
        org.apache.commons.cli.Options options39 = options19.addOption(option34);
        org.apache.commons.cli.Option.Builder builder40 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder42 = builder40.argName("");
        org.apache.commons.cli.Option.Builder builder44 = builder42.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder45 = builder44.hasArgs();
        org.apache.commons.cli.Option.Builder builder47 = builder44.hasArg(true);
        org.apache.commons.cli.Option.Builder builder49 = builder44.longOpt("[]");
        org.apache.commons.cli.Option option50 = builder44.build();
        boolean boolean51 = option50.isRequired();
        boolean boolean52 = option50.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter53 = option50.getConverter();
        java.lang.String str54 = option50.toDeprecatedString();
        java.util.List<java.lang.String> strList55 = option50.getValuesList();
        boolean boolean56 = option34.equals((java.lang.Object) option50);
        option34.setDescription("hi!");
        int int59 = option34.getId();
        option34.setValueSeparator(' ');
        java.lang.String[] strArray62 = option34.getValues();
        boolean boolean63 = option34.hasArg();
        // The following exception was thrown during execution in test generation
        try {
            option10.setType((java.lang.Object) option34);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option cannot be cast to class java.lang.Class (org.apache.commons.cli.Option is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(optionCollection20);
        org.junit.Assert.assertNotNull(optionGroupCollection21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(option34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(wildcardConverter37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(options39);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(option50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertNotNull(wildcardConverter53);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "" + "'", str54, "");
        org.junit.Assert.assertNotNull(strList55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 91 + "'", int59 == 91);
        org.junit.Assert.assertNull(strArray62);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
    }

    @Test
    public void test292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test292");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.isRequired();
        boolean boolean14 = option10.hasArgName();
        java.lang.String str15 = option10.getDescription();
        java.lang.String[] strArray16 = option10.getValues();
        boolean boolean17 = option10.isValuesEmpty();
        option10.setOptionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(strArray16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test293");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", "[ Options: [ short {} ] [ long {} ]", false, "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test294");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null [] [ARG] :: null :: class java.lang.String ]", "[--[]]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test295");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[]", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test296");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = options8.addOptions(options11);
        boolean boolean17 = options11.hasShortOption("");
        org.apache.commons.cli.OptionGroup optionGroup18 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str19 = optionGroup18.getSelected();
        java.util.Collection<java.lang.String> strCollection20 = optionGroup18.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection21 = optionGroup18.getOptions();
        boolean boolean22 = optionGroup18.isRequired();
        org.apache.commons.cli.Options options23 = options11.addOptionGroup(optionGroup18);
        boolean boolean25 = options23.hasOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertNotNull(options15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertNotNull(strCollection20);
        org.junit.Assert.assertNotNull(optionCollection21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(options23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test297");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        java.lang.String str11 = option10.getValue();
        option10.clearValues();
        boolean boolean13 = option10.hasArgName();
        boolean boolean14 = option10.isValuesEmpty();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean16 = option10.addValue("[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test298");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup4 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str5 = optionGroup4.getSelected();
        optionGroup4.setRequired(false);
        org.apache.commons.cli.Options options8 = options0.addOptionGroup(optionGroup4);
        java.lang.String str9 = optionGroup4.getSelected();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test299");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.Option.Builder builder6 = builder2.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test300");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("hi!", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test301");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.requiresArg();
        boolean boolean12 = option10.isValuesEmpty();
        char char13 = option10.getValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '\000' + "'", char13 == '\000');
    }

    @Test
    public void test302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test302");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        option10.setArgName("[]");
        int int19 = option10.getArgs();
        boolean boolean20 = option10.isValuesEmpty();
        boolean boolean21 = option10.acceptsArg();
        java.lang.Object obj22 = option10.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 1 + "'", int19 == 1);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(obj22);
        org.junit.Assert.assertEquals(obj22.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj22), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj22), "class java.lang.String");
    }

    @Test
    public void test303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test303");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test304");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder12.argName("hi!");
        org.apache.commons.cli.Option.Builder builder16 = builder14.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder18 = builder16.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
    }

    @Test
    public void test305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test305");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        java.lang.String str17 = option10.toString();
        java.lang.String str18 = option10.getValue();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str17, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test306");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        boolean boolean2 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        java.lang.String str4 = optionGroup0.getSelected();
        java.lang.String str5 = optionGroup0.getSelected();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(strCollection3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test307");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder6 = builder4.longOpt("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        java.lang.Class<?> wildcardClass7 = builder6.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test308");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs(1);
        org.apache.commons.cli.Option.Builder builder12 = builder11.required();
        org.apache.commons.cli.Option.Builder builder14 = builder12.required(false);
        org.apache.commons.cli.Option.Builder builder15 = builder12.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test309");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        boolean boolean14 = option10.isDeprecated();
        option10.clearValues();
        java.lang.Object obj16 = option10.getType();
        java.lang.String[] strArray17 = option10.getValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "class java.lang.String");
        org.junit.Assert.assertNull(strArray17);
    }

    @Test
    public void test310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test310");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = options11.addOptions(options15);
        boolean boolean21 = options15.hasOption("hi!");
        boolean boolean23 = options15.hasOption("[]");
        boolean boolean25 = options15.hasLongOption("hi!");
        org.apache.commons.cli.Options options26 = options8.addOptions(options15);
        java.util.List<?> wildcardList27 = options26.getRequiredOptions();
        org.apache.commons.cli.Options options28 = new org.apache.commons.cli.Options();
        java.lang.String str29 = options28.toString();
        java.util.List<org.apache.commons.cli.Option> optionList30 = options28.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList31 = options28.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup32 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str33 = optionGroup32.getSelected();
        optionGroup32.setRequired(false);
        org.apache.commons.cli.Options options36 = options28.addOptionGroup(optionGroup32);
        org.apache.commons.cli.Options options37 = options26.addOptionGroup(optionGroup32);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options42 = options26.addOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]", "[--hi!]", false, "[--[]]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(options26);
        org.junit.Assert.assertNotNull(wildcardList27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str29, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList30);
        org.junit.Assert.assertNotNull(optionList31);
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertNotNull(options36);
        org.junit.Assert.assertNotNull(options37);
    }

    @Test
    public void test311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test311");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test312");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        option10.setArgName("[]");
        org.apache.commons.cli.Converter<?, ?> wildcardConverter19 = option10.getConverter();
        boolean boolean20 = option10.requiresArg();
        java.lang.String str21 = option10.getValue();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(wildcardConverter19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNull(str21);
    }

    @Test
    public void test313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test313");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder7 = builder3.argName("[--hi!]");
        org.apache.commons.cli.Option.Builder builder9 = builder7.optionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test314");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "[--hi!]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test315");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        java.lang.String str11 = option10.getValue();
        option10.clearValues();
        boolean boolean13 = option10.hasArgName();
        option10.setOptionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test316");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder9 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder11 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder12 = builder9.valueSeparator();
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test317");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        java.lang.String str13 = option10.getKey();
        java.lang.String str14 = option10.toString();
        option10.setDescription("[]");
        int int17 = option10.getArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str14, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 1 + "'", int17 == 1);
    }

    @Test
    public void test318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test318");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs(1);
        org.apache.commons.cli.Option.Builder builder12 = builder11.required();
        org.apache.commons.cli.Option.Builder builder13 = builder12.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test319");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.since("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder8.hasArg(false);
        org.apache.commons.cli.Option.Builder builder12 = builder8.optionalArg(true);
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
    public void test320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test320");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder16 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder18 = builder16.required();
        boolean boolean19 = option10.equals((java.lang.Object) builder16);
        char char20 = option10.getValueSeparator();
        option10.setOptionalArg(false);
        option10.clearValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '\000' + "'", char20 == '\000');
    }

    @Test
    public void test321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test321");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", true, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test322");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        boolean boolean12 = options8.hasShortOption("[]");
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder17.hasArg(true);
        org.apache.commons.cli.Option.Builder builder22 = builder17.longOpt("[]");
        org.apache.commons.cli.Option option23 = builder17.build();
        boolean boolean24 = option23.isRequired();
        boolean boolean25 = option23.isValuesEmpty();
        boolean boolean26 = option23.acceptsArg();
        int int27 = option23.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup28 = options8.getOptionGroup(option23);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options33 = options8.addRequiredOption("[ Option null [] [ARG] :: null :: class java.lang.String ]", "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", false, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 1 + "'", int27 == 1);
        org.junit.Assert.assertNull(optionGroup28);
    }

    @Test
    public void test323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test323");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArg(false);
        org.apache.commons.cli.Option.Builder builder13 = builder11.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder15 = builder13.valueSeparator('4');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test324");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("");
        org.apache.commons.cli.Option.Builder builder11 = builder9.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder12 = builder9.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test325");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        org.apache.commons.cli.Option option11 = options8.getOption("[ Options: [ short {} ] [ long {} ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options15 = options8.addOption("[--hi!]", false, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNull(option11);
    }

    @Test
    public void test326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test326");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        java.util.List<org.apache.commons.cli.Option> optionList18 = options17.helpOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertNotNull(optionList18);
    }

    @Test
    public void test327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test327");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        boolean boolean2 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.toString();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(strCollection3);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
    }

    @Test
    public void test328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test328");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder13 = builder11.numberOfArgs((int) '\000');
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
    public void test329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test329");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[--hi!]", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test330");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        java.lang.String str13 = option10.getKey();
        java.lang.String str14 = option10.toString();
        option10.setValueSeparator('\000');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str14, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test331");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder4.since("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test332");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        boolean boolean3 = options0.hasShortOption("hi!");
        org.apache.commons.cli.Option option5 = options0.getOption("[]");
        org.apache.commons.cli.Option option7 = options0.getOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(option5);
        org.junit.Assert.assertNull(option7);
    }

    @Test
    public void test333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test333");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.acceptsArg();
        int int14 = option10.getArgs();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes15 = option10.getDeprecated();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes16 = option10.getDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertNull(deprecatedAttributes15);
        org.junit.Assert.assertNull(deprecatedAttributes16);
    }

    @Test
    public void test334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test334");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder4.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder10 = builder4.required(true);
        org.apache.commons.cli.Option.Builder builder12 = builder4.since("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Option.Builder builder14 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder16 = builder4.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test335");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder16 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder18 = builder16.required();
        boolean boolean19 = option10.equals((java.lang.Object) builder16);
        java.lang.String str20 = option10.getArgName();
        java.lang.String str21 = option10.getKey();
        boolean boolean22 = option10.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test336");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        boolean boolean19 = options8.hasOption("[ Options: [ short {} ] [ long {} ]");
        boolean boolean21 = options8.hasShortOption("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options26 = options8.addRequiredOption("[]", "hi!", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test337");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        org.apache.commons.cli.Option.Builder builder21 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder23 = builder21.argName("");
        org.apache.commons.cli.Option.Builder builder25 = builder23.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder26 = builder25.hasArgs();
        org.apache.commons.cli.Option.Builder builder28 = builder25.hasArg(true);
        org.apache.commons.cli.Option.Builder builder30 = builder25.longOpt("[]");
        org.apache.commons.cli.Option option31 = builder25.build();
        boolean boolean32 = option31.isRequired();
        boolean boolean33 = option31.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter34 = option31.getConverter();
        java.lang.String str35 = option31.toDeprecatedString();
        java.util.List<java.lang.String> strList36 = option31.getValuesList();
        boolean boolean37 = option15.equals((java.lang.Object) option31);
        option15.setDescription("hi!");
        int int40 = option15.getId();
        java.lang.String str41 = option15.getValue();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(option31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(wildcardConverter34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "" + "'", str35, "");
        org.junit.Assert.assertNotNull(strList36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 91 + "'", int40 == 91);
        org.junit.Assert.assertNull(str41);
    }

    @Test
    public void test338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test338");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        option10.setArgName("[]");
        int int19 = option10.getArgs();
        boolean boolean20 = option10.isValuesEmpty();
        java.lang.Object obj21 = option10.clone();
        int int22 = option10.getId();
        option10.setRequired(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 1 + "'", int19 == 1);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(obj21);
        org.junit.Assert.assertEquals(obj21.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj21), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj21), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 91 + "'", int22 == 91);
    }

    @Test
    public void test339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test339");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.requiresArg();
        boolean boolean12 = option10.isValuesEmpty();
        option10.processValue("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        java.lang.Object obj15 = option10.getType();
        boolean boolean16 = option10.hasLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test340");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder0.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option8 = builder7.build();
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
    public void test341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test341");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.desc("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder10.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test342");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.acceptsArg();
        java.lang.String str14 = option10.getOpt();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean16 = option10.addValue("[--hi!]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test343");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasOption("hi!");
        boolean boolean12 = options4.hasOption("[]");
        boolean boolean14 = options4.hasLongOption("hi!");
        boolean boolean16 = options4.hasOption("");
        java.util.List<java.lang.String> strList18 = options4.getMatchingOptions("");
        java.lang.String str19 = options4.toString();
        org.apache.commons.cli.Options options20 = new org.apache.commons.cli.Options();
        java.lang.String str21 = options20.toString();
        java.util.List<org.apache.commons.cli.Option> optionList22 = options20.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList23 = options20.helpOptions();
        org.apache.commons.cli.Options options24 = new org.apache.commons.cli.Options();
        java.lang.String str25 = options24.toString();
        java.util.List<org.apache.commons.cli.Option> optionList26 = options24.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList27 = options24.helpOptions();
        org.apache.commons.cli.Options options28 = options20.addOptions(options24);
        boolean boolean30 = options28.hasShortOption("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection31 = options28.getOptionGroups();
        boolean boolean33 = options28.hasShortOption("[]");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection34 = options28.getOptions();
        org.apache.commons.cli.Options options35 = options4.addOptions(options28);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options40 = options28.addOption("[]", "hi!", false, "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(strList18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str19, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str21, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList22);
        org.junit.Assert.assertNotNull(optionList23);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str25, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList26);
        org.junit.Assert.assertNotNull(optionList27);
        org.junit.Assert.assertNotNull(options28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection31);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(optionCollection34);
        org.junit.Assert.assertNotNull(options35);
    }

    @Test
    public void test344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test344");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder12.argName("hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder16 = builder12.option("[--hi!]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test345");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasLongOption("[]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options4.getOptionGroups();
        java.util.List<?> wildcardList12 = options4.getRequiredOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection11);
        org.junit.Assert.assertNotNull(wildcardList12);
    }

    @Test
    public void test346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test346");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder10 = builder6.required(true);
        org.apache.commons.cli.Option.Builder builder12 = builder10.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder13 = builder10.deprecated();
        org.apache.commons.cli.Option.Builder builder15 = builder10.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder10.required(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
    }

    @Test
    public void test347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test347");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        java.util.List<java.lang.String> strList13 = option10.getValuesList();
        option10.setLongOpt("[ Options: [ short {} ] [ long {} ]");
        int int16 = option10.getArgs();
        option10.setRequired(false);
        java.lang.Object obj19 = option10.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strList13);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 1 + "'", int16 == 1);
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "class java.lang.String");
    }

    @Test
    public void test348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test348");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        boolean boolean14 = option10.isDeprecated();
        option10.setOptionalArg(true);
        java.lang.Object obj17 = option10.getType();
        boolean boolean18 = option10.isRequired();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test349");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.lang.Class<?> wildcardClass2 = optionGroup0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test350");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        org.apache.commons.cli.OptionGroup optionGroup21 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str22 = optionGroup21.getSelected();
        java.util.Collection<java.lang.String> strCollection23 = optionGroup21.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection24 = optionGroup21.getOptions();
        org.apache.commons.cli.Option option25 = null;
        optionGroup21.setSelected(option25);
        org.apache.commons.cli.Options options27 = options0.addOptionGroup(optionGroup21);
        java.util.List<java.lang.String> strList29 = options27.getMatchingOptions("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        java.util.List<org.apache.commons.cli.Option> optionList30 = options27.helpOptions();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options35 = options27.addRequiredOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", "[ Option null [] [ARG] :: null :: class java.lang.String ]", true, "[--hi!]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNotNull(strCollection23);
        org.junit.Assert.assertNotNull(optionCollection24);
        org.junit.Assert.assertNotNull(options27);
        org.junit.Assert.assertNotNull(strList29);
        org.junit.Assert.assertNotNull(optionList30);
    }

    @Test
    public void test351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test351");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.isRequired();
        boolean boolean14 = option10.hasArgName();
        java.lang.String str15 = option10.getDescription();
        java.lang.String[] strArray16 = option10.getValues();
        boolean boolean17 = option10.hasArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(strArray16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test352");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        java.lang.String str13 = option10.getKey();
        java.lang.String str14 = option10.toString();
        boolean boolean15 = option10.hasOptionalArg();
        java.lang.String str16 = option10.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str14, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
    }

    @Test
    public void test353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test353");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder8 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder5.optionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test354");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.toString();
        java.lang.String str15 = option10.getArgName();
        java.lang.String str17 = option10.getValue("[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str14, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str17, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test355");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder10.required(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option13 = builder12.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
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
    public void test356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test356");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.toString();
        java.lang.String str15 = option10.getArgName();
        java.lang.String str16 = option10.getArgName();
        boolean boolean17 = option10.isRequired();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str14, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test357");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        boolean boolean19 = options8.hasOption("[ Options: [ short {} ] [ long {} ]");
        java.lang.String str20 = options8.toString();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection21 = options8.getOptionGroups();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str20, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionGroupCollection21);
    }

    @Test
    public void test358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test358");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.acceptsArg();
        java.lang.String[] strArray14 = option10.getValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(strArray14);
    }

    @Test
    public void test359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test359");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.toDeprecatedString();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter15 = option10.getConverter();
        option10.setValueSeparator('#');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(wildcardConverter15);
    }

    @Test
    public void test360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test360");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        org.apache.commons.cli.OptionGroup optionGroup21 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str22 = optionGroup21.getSelected();
        java.util.Collection<java.lang.String> strCollection23 = optionGroup21.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection24 = optionGroup21.getOptions();
        org.apache.commons.cli.Option option25 = null;
        optionGroup21.setSelected(option25);
        org.apache.commons.cli.Options options27 = options0.addOptionGroup(optionGroup21);
        boolean boolean28 = optionGroup21.isSelected();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNotNull(strCollection23);
        org.junit.Assert.assertNotNull(optionCollection24);
        org.junit.Assert.assertNotNull(options27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test361");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        option10.setRequired(true);
        java.lang.String str15 = option10.getLongOpt();
        java.lang.String str17 = option10.getValue(91);
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option10.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[]" + "'", str15, "[]");
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNotNull(wildcardConverter18);
    }

    @Test
    public void test362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test362");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.desc("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder13 = builder11.required(true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option14 = builder11.get();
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
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test363");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder10.required(false);
        org.apache.commons.cli.Option.Builder builder13 = builder12.valueSeparator();
        org.apache.commons.cli.Option.Builder builder14 = builder12.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test364");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = options0.getOptions();
        org.apache.commons.cli.Options options5 = new org.apache.commons.cli.Options();
        java.lang.String str6 = options5.toString();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options5.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList8 = options5.helpOptions();
        org.apache.commons.cli.Options options9 = new org.apache.commons.cli.Options();
        java.lang.String str10 = options9.toString();
        java.util.List<org.apache.commons.cli.Option> optionList11 = options9.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList12 = options9.helpOptions();
        org.apache.commons.cli.Options options13 = options5.addOptions(options9);
        boolean boolean15 = options13.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options16 = new org.apache.commons.cli.Options();
        java.lang.String str17 = options16.toString();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options16.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList19 = options16.helpOptions();
        org.apache.commons.cli.Options options20 = options13.addOptions(options16);
        boolean boolean22 = options16.hasShortOption("");
        org.apache.commons.cli.OptionGroup optionGroup23 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str24 = optionGroup23.getSelected();
        java.util.Collection<java.lang.String> strCollection25 = optionGroup23.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection26 = optionGroup23.getOptions();
        boolean boolean27 = optionGroup23.isRequired();
        org.apache.commons.cli.Options options28 = options16.addOptionGroup(optionGroup23);
        org.apache.commons.cli.Options options29 = options0.addOptionGroup(optionGroup23);
        boolean boolean31 = options29.hasLongOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str6, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(optionList8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str10, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList11);
        org.junit.Assert.assertNotNull(optionList12);
        org.junit.Assert.assertNotNull(options13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str17, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(optionList19);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertNotNull(strCollection25);
        org.junit.Assert.assertNotNull(optionCollection26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(options28);
        org.junit.Assert.assertNotNull(options29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test365");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = null;
        org.apache.commons.cli.Option.Builder builder8 = builder6.deprecated(deprecatedAttributes7);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder10 = builder6.option("[--[]]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test366");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        java.lang.String str11 = option10.getValue();
        option10.clearValues();
        boolean boolean13 = option10.hasArgName();
        java.lang.String str14 = option10.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test367");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        java.util.List<java.lang.String> strList13 = option10.getValuesList();
        option10.setLongOpt("[ Options: [ short {} ] [ long {} ]");
        int int16 = option10.getArgs();
        option10.setRequired(false);
        option10.setValueSeparator('\000');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strList13);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 1 + "'", int16 == 1);
    }

    @Test
    public void test368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test368");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasOption("hi!");
        boolean boolean12 = options4.hasOption("[]");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection13 = options4.getOptions();
        org.apache.commons.cli.OptionGroup optionGroup14 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str15 = optionGroup14.getSelected();
        java.lang.String str16 = optionGroup14.getSelected();
        optionGroup14.setRequired(true);
        org.apache.commons.cli.Options options19 = options4.addOptionGroup(optionGroup14);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(optionCollection13);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(options19);
    }

    @Test
    public void test369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test369");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test370");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        boolean boolean4 = optionGroup0.isRequired();
        java.lang.String str5 = optionGroup0.toString();
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder6.argName("");
        org.apache.commons.cli.Option.Builder builder10 = builder8.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArgs();
        org.apache.commons.cli.Option.Builder builder13 = builder10.hasArg(true);
        org.apache.commons.cli.Option.Builder builder15 = builder10.longOpt("[]");
        org.apache.commons.cli.Option option16 = builder10.build();
        java.lang.String str17 = option16.getArgName();
        org.apache.commons.cli.OptionGroup optionGroup18 = optionGroup0.addOption(option16);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[]" + "'", str5, "[]");
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(option16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertNotNull(optionGroup18);
    }

    @Test
    public void test371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test371");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder0.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[--hi!]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test372");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.lang.String str2 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        org.apache.commons.cli.Option.Builder builder4 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder6 = builder4.argName("");
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder8.hasArg(true);
        org.apache.commons.cli.Option.Builder builder13 = builder8.longOpt("[]");
        org.apache.commons.cli.Option option14 = builder8.build();
        boolean boolean15 = option14.isRequired();
        optionGroup0.setSelected(option14);
        option14.setOptionalArg(false);
        java.lang.String str19 = option14.getArgName();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[]" + "'", str2, "[]");
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
    }

    @Test
    public void test373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test373");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator('#');
        org.apache.commons.cli.Option option9 = builder8.build();
        org.apache.commons.cli.Option.Builder builder11 = builder8.argName("hi!");
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test374");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options8.getOptionGroups();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection12 = options8.getOptionGroups();
        org.apache.commons.cli.OptionGroup optionGroup13 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str14 = optionGroup13.getSelected();
        org.apache.commons.cli.Options options15 = options8.addOptionGroup(optionGroup13);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection11);
        org.junit.Assert.assertNotNull(optionGroupCollection12);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(options15);
    }

    @Test
    public void test375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test375");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        java.util.List<java.lang.String> strList11 = options8.getMatchingOptions("");
        boolean boolean13 = options8.hasLongOption("[]");
        org.apache.commons.cli.Option option15 = options8.getOption("[--[]]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNotNull(strList11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNull(option15);
    }

    @Test
    public void test376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test376");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder8.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option option11 = builder8.get();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(option11);
    }

    @Test
    public void test377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test377");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.deprecated();
        org.apache.commons.cli.Option.Builder builder6 = builder3.required(true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder8 = builder6.option("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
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
    public void test378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test378");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options8.getOptionGroups();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection12 = options8.getOptionGroups();
        java.lang.String str13 = options8.toString();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection14 = options8.getOptionGroups();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection11);
        org.junit.Assert.assertNotNull(optionGroupCollection12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str13, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionGroupCollection14);
    }

    @Test
    public void test379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test379");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        boolean boolean16 = option10.hasArgName();
        option10.setArgName("");
        java.lang.String str19 = option10.getOpt();
        boolean boolean20 = option10.hasLongOpt();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter21 = option10.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(wildcardConverter21);
    }

    @Test
    public void test380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test380");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        boolean boolean14 = option10.isDeprecated();
        option10.clearValues();
        java.lang.Object obj16 = option10.getType();
        option10.setLongOpt("");
        boolean boolean19 = option10.hasArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test381");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection21 = options20.getOptions();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNotNull(optionCollection21);
    }

    @Test
    public void test382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test382");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.required();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder7 = builder3.option("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test383");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "hi!", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test384");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.since("");
        org.apache.commons.cli.Option.Builder builder10 = builder2.since("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder12 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder14 = builder12.longOpt("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test385");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = options11.addOptions(options15);
        boolean boolean21 = options15.hasOption("hi!");
        boolean boolean23 = options15.hasOption("[]");
        boolean boolean25 = options15.hasLongOption("hi!");
        org.apache.commons.cli.Options options26 = options8.addOptions(options15);
        boolean boolean28 = options26.hasShortOption("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(options26);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test386");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.desc("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder7 = builder3.desc("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test387");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        boolean boolean2 = options0.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option option4 = options0.getOption("hi!");
        java.util.List<java.lang.String> strList6 = options0.getMatchingOptions("[]");
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("");
        org.apache.commons.cli.Option.Builder builder11 = builder9.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder11.hasArg(true);
        org.apache.commons.cli.Option.Builder builder16 = builder11.longOpt("[]");
        org.apache.commons.cli.Option option17 = builder11.build();
        boolean boolean18 = option17.isRequired();
        boolean boolean19 = option17.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter20 = option17.getConverter();
        java.lang.String str21 = option17.getLongOpt();
        java.lang.Object obj22 = option17.clone();
        boolean boolean23 = option17.hasArg();
        boolean boolean24 = option17.hasOptionalArg();
        org.apache.commons.cli.Options options25 = options0.addOption(option17);
        org.apache.commons.cli.OptionGroup optionGroup26 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str27 = optionGroup26.getSelected();
        optionGroup26.setRequired(false);
        java.lang.String str30 = optionGroup26.toString();
        org.apache.commons.cli.Options options31 = options25.addOptionGroup(optionGroup26);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertNotNull(strList6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(wildcardConverter20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertNotNull(obj22);
        org.junit.Assert.assertEquals(obj22.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj22), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj22), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(options25);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "[]" + "'", str30, "[]");
        org.junit.Assert.assertNotNull(options31);
    }

    @Test
    public void test388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test388");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        java.lang.Object obj17 = option10.getType();
        boolean boolean18 = option10.hasArg();
        boolean boolean19 = option10.isDeprecated();
        java.lang.String str20 = option10.toString();
        boolean boolean21 = option10.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str20, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test389");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        java.util.List<?> wildcardList10 = options8.getRequiredOptions();
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder11.argName("");
        org.apache.commons.cli.Option.Builder builder15 = builder13.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder18 = builder15.hasArg(true);
        org.apache.commons.cli.Option.Builder builder20 = builder15.longOpt("[]");
        org.apache.commons.cli.Option option21 = builder15.build();
        boolean boolean22 = option21.isRequired();
        boolean boolean23 = option21.isValuesEmpty();
        option21.setRequired(true);
        int int26 = option21.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup27 = options8.getOptionGroup(option21);
        boolean boolean29 = options8.hasLongOption("hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options32 = options8.addOption("hi!", "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNotNull(wildcardList10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(option21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 1 + "'", int26 == 1);
        org.junit.Assert.assertNull(optionGroup27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test390");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        boolean boolean2 = options0.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option option4 = options0.getOption("hi!");
        java.lang.String str5 = options0.toString();
        org.apache.commons.cli.Options options6 = new org.apache.commons.cli.Options();
        java.lang.String str7 = options6.toString();
        java.util.List<org.apache.commons.cli.Option> optionList8 = options6.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList9 = options6.helpOptions();
        org.apache.commons.cli.Options options10 = new org.apache.commons.cli.Options();
        java.lang.String str11 = options10.toString();
        java.util.List<org.apache.commons.cli.Option> optionList12 = options10.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options10.helpOptions();
        org.apache.commons.cli.Options options14 = options6.addOptions(options10);
        boolean boolean16 = options14.hasShortOption("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection17 = options14.getOptionGroups();
        org.apache.commons.cli.Options options18 = options0.addOptions(options14);
        java.util.List<java.lang.String> strList20 = options14.getMatchingOptions("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options25 = options14.addRequiredOption("[--[]]", "", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str7, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str11, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList12);
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(options14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection17);
        org.junit.Assert.assertNotNull(options18);
        org.junit.Assert.assertNotNull(strList20);
    }

    @Test
    public void test391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test391");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasLongOption("[]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options4.getOptionGroups();
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        java.lang.String str13 = options12.toString();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options12.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = new org.apache.commons.cli.Options();
        java.lang.String str20 = options19.toString();
        java.util.List<org.apache.commons.cli.Option> optionList21 = options19.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList22 = options19.helpOptions();
        org.apache.commons.cli.Options options23 = options15.addOptions(options19);
        boolean boolean25 = options23.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options26 = new org.apache.commons.cli.Options();
        java.lang.String str27 = options26.toString();
        java.util.List<org.apache.commons.cli.Option> optionList28 = options26.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList29 = options26.helpOptions();
        org.apache.commons.cli.Options options30 = options23.addOptions(options26);
        boolean boolean32 = options26.hasShortOption("");
        boolean boolean34 = options26.hasLongOption("[]");
        org.apache.commons.cli.Options options35 = options12.addOptions(options26);
        org.apache.commons.cli.Options options36 = options4.addOptions(options26);
        org.apache.commons.cli.Option option38 = options36.getOption("hi!");
        boolean boolean40 = options36.hasLongOption("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options44 = options36.addOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str13, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str20, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList21);
        org.junit.Assert.assertNotNull(optionList22);
        org.junit.Assert.assertNotNull(options23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str27, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList28);
        org.junit.Assert.assertNotNull(optionList29);
        org.junit.Assert.assertNotNull(options30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertNotNull(options36);
        org.junit.Assert.assertNull(option38);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test392");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasOption("hi!");
        boolean boolean12 = options4.hasOption("[]");
        boolean boolean14 = options4.hasLongOption("hi!");
        boolean boolean16 = options4.hasOption("");
        java.util.List<java.lang.String> strList18 = options4.getMatchingOptions("");
        java.util.List<org.apache.commons.cli.Option> optionList19 = options4.helpOptions();
        java.lang.String str20 = options4.toString();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(strList18);
        org.junit.Assert.assertNotNull(optionList19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str20, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test393");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder4.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder10 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder11 = builder10.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test394");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        option10.setArgName("[]");
        int int19 = option10.getArgs();
        option10.setDescription("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.apache.commons.cli.Option.Builder builder22 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder24 = builder22.argName("");
        org.apache.commons.cli.Option.Builder builder26 = builder24.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder27 = builder26.hasArgs();
        org.apache.commons.cli.Option.Builder builder28 = builder26.hasArg();
        org.apache.commons.cli.Option.Builder builder30 = builder28.numberOfArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder32 = builder28.since("");
        org.apache.commons.cli.Option.Builder builder33 = builder28.valueSeparator();
        org.apache.commons.cli.Option.Builder builder35 = builder33.longOpt("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option option36 = builder33.build();
        // The following exception was thrown during execution in test generation
        try {
            option10.setType((java.lang.Object) option36);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option cannot be cast to class java.lang.Class (org.apache.commons.cli.Option is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 1 + "'", int19 == 1);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(option36);
    }

    @Test
    public void test395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test395");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        boolean boolean16 = option10.hasArg();
        boolean boolean17 = option10.hasOptionalArg();
        option10.setArgName("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        boolean boolean20 = option10.isDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test396");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test397");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]", true, "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test398");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        boolean boolean3 = options0.hasShortOption("hi!");
        boolean boolean5 = options0.hasLongOption("hi!");
        org.apache.commons.cli.Option option7 = options0.getOption("[ Options: [ short {} ] [ long {} ]");
        java.util.List<org.apache.commons.cli.Option> optionList8 = options0.helpOptions();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNull(option7);
        org.junit.Assert.assertNotNull(optionList8);
    }

    @Test
    public void test399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test399");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder16 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder18 = builder16.required();
        boolean boolean19 = option10.equals((java.lang.Object) builder16);
        boolean boolean20 = option10.isDeprecated();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean22 = option10.addValue("[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test400");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", "[ Option null [] [ARG] :: null :: class java.lang.String ]", true, "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test401");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        java.util.List<java.lang.String> strList22 = options0.getMatchingOptions("hi!");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection23 = options0.getOptions();
        org.apache.commons.cli.Options options24 = new org.apache.commons.cli.Options();
        java.lang.String str25 = options24.toString();
        java.util.List<org.apache.commons.cli.Option> optionList26 = options24.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList27 = options24.helpOptions();
        org.apache.commons.cli.Options options28 = new org.apache.commons.cli.Options();
        java.lang.String str29 = options28.toString();
        java.util.List<org.apache.commons.cli.Option> optionList30 = options28.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList31 = options28.helpOptions();
        org.apache.commons.cli.Options options32 = options24.addOptions(options28);
        boolean boolean34 = options32.hasShortOption("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection35 = options32.getOptionGroups();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection36 = options32.getOptionGroups();
        org.apache.commons.cli.Options options37 = options0.addOptions(options32);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options41 = options0.addOption("[--hi!]", true, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNotNull(strList22);
        org.junit.Assert.assertNotNull(optionCollection23);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str25, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList26);
        org.junit.Assert.assertNotNull(optionList27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str29, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList30);
        org.junit.Assert.assertNotNull(optionList31);
        org.junit.Assert.assertNotNull(options32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection35);
        org.junit.Assert.assertNotNull(optionGroupCollection36);
        org.junit.Assert.assertNotNull(options37);
    }

    @Test
    public void test402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test402");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = options11.addOptions(options15);
        boolean boolean21 = options15.hasOption("hi!");
        boolean boolean23 = options15.hasOption("[]");
        boolean boolean25 = options15.hasLongOption("hi!");
        org.apache.commons.cli.Options options26 = options8.addOptions(options15);
        boolean boolean28 = options15.hasOption("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection29 = options15.getOptionGroups();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(options26);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection29);
    }

    @Test
    public void test403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test403");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasOption("hi!");
        boolean boolean12 = options4.hasShortOption("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options17 = options4.addOption("", "hi!", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test404");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder18.argName("");
        org.apache.commons.cli.Option.Builder builder22 = builder20.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder23 = builder22.hasArgs();
        org.apache.commons.cli.Option.Builder builder25 = builder22.hasArg(true);
        org.apache.commons.cli.Option.Builder builder27 = builder22.longOpt("[]");
        org.apache.commons.cli.Option option28 = builder22.build();
        boolean boolean29 = option28.requiresArg();
        org.apache.commons.cli.OptionGroup optionGroup30 = optionGroup11.addOption(option28);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection31 = optionGroup11.getOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(option28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(optionGroup30);
        org.junit.Assert.assertNotNull(optionCollection31);
    }

    @Test
    public void test405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test405");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = options8.addOptions(options11);
        boolean boolean17 = options11.hasShortOption("");
        org.apache.commons.cli.OptionGroup optionGroup18 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str19 = optionGroup18.getSelected();
        java.util.Collection<java.lang.String> strCollection20 = optionGroup18.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection21 = optionGroup18.getOptions();
        boolean boolean22 = optionGroup18.isRequired();
        org.apache.commons.cli.Options options23 = options11.addOptionGroup(optionGroup18);
        java.util.Collection<java.lang.String> strCollection24 = optionGroup18.getNames();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertNotNull(options15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertNotNull(strCollection20);
        org.junit.Assert.assertNotNull(optionCollection21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(options23);
        org.junit.Assert.assertNotNull(strCollection24);
    }

    @Test
    public void test406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test406");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder8.since("hi!");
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
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test407");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        java.lang.String str12 = option10.getOpt();
        boolean boolean13 = option10.isValuesEmpty();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test408");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder10.required(false);
        org.apache.commons.cli.Option.Builder builder14 = builder10.hasArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test409");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.toString();
        option10.setArgs(0);
        java.lang.Object obj17 = option10.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str14, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
    }

    @Test
    public void test410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test410");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasOption("hi!");
        boolean boolean12 = options4.hasOption("[]");
        boolean boolean14 = options4.hasLongOption("hi!");
        boolean boolean16 = options4.hasOption("");
        java.util.List<java.lang.String> strList18 = options4.getMatchingOptions("");
        java.lang.String str19 = options4.toString();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options22 = options4.addOption("", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(strList18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str19, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test411");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[--hi!]", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test412");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder8.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder12 = builder8.numberOfArgs(91);
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test413");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.toDeprecatedString();
        java.util.List<java.lang.String> strList15 = option10.getValuesList();
        int int16 = option10.getArgs();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter17 = option10.getConverter();
        boolean boolean18 = option10.isDeprecated();
        option10.setArgs((int) (short) 1);
        java.lang.String str21 = option10.getOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(strList15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 1 + "'", int16 == 1);
        org.junit.Assert.assertNotNull(wildcardConverter17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNull(str21);
    }

    @Test
    public void test414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test414");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        java.lang.String str13 = option10.getSince();
        java.lang.String str15 = option10.getValue((int) (short) 1);
        option10.setArgs(104);
        java.lang.String str18 = option10.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
    }

    @Test
    public void test415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test415");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        boolean boolean2 = options0.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection3 = options0.getOptionGroups();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options6 = options0.addOption("", "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection3);
    }

    @Test
    public void test416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test416");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = options11.addOptions(options15);
        boolean boolean21 = options15.hasOption("hi!");
        boolean boolean23 = options15.hasOption("[]");
        boolean boolean25 = options15.hasLongOption("hi!");
        org.apache.commons.cli.Options options26 = options8.addOptions(options15);
        java.util.List<?> wildcardList27 = options26.getRequiredOptions();
        org.apache.commons.cli.Options options28 = new org.apache.commons.cli.Options();
        java.lang.String str29 = options28.toString();
        java.util.List<org.apache.commons.cli.Option> optionList30 = options28.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList31 = options28.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup32 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str33 = optionGroup32.getSelected();
        optionGroup32.setRequired(false);
        org.apache.commons.cli.Options options36 = options28.addOptionGroup(optionGroup32);
        org.apache.commons.cli.Options options37 = options26.addOptionGroup(optionGroup32);
        java.util.List<?> wildcardList38 = options37.getRequiredOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(options26);
        org.junit.Assert.assertNotNull(wildcardList27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str29, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList30);
        org.junit.Assert.assertNotNull(optionList31);
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertNotNull(options36);
        org.junit.Assert.assertNotNull(options37);
        org.junit.Assert.assertNotNull(wildcardList38);
    }

    @Test
    public void test417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test417");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = options11.addOptions(options15);
        boolean boolean21 = options15.hasOption("hi!");
        boolean boolean23 = options15.hasOption("[]");
        boolean boolean25 = options15.hasLongOption("hi!");
        org.apache.commons.cli.Options options26 = options8.addOptions(options15);
        java.util.List<java.lang.String> strList28 = options8.getMatchingOptions("[]");
        boolean boolean30 = options8.hasShortOption("[]");
        java.lang.String str31 = options8.toString();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options35 = options8.addOption("[--[]]", true, "[--hi!]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(options26);
        org.junit.Assert.assertNotNull(strList28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str31, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test418");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder9 = builder7.option("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test419");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        boolean boolean14 = option10.isDeprecated();
        option10.setOptionalArg(true);
        boolean boolean17 = option10.acceptsArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test420");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        org.apache.commons.cli.Options options14 = new org.apache.commons.cli.Options();
        java.lang.String str15 = options14.toString();
        java.util.List<org.apache.commons.cli.Option> optionList16 = options14.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options14.helpOptions();
        org.apache.commons.cli.Options options18 = new org.apache.commons.cli.Options();
        java.lang.String str19 = options18.toString();
        java.util.List<org.apache.commons.cli.Option> optionList20 = options18.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList21 = options18.helpOptions();
        org.apache.commons.cli.Options options22 = options14.addOptions(options18);
        boolean boolean24 = options22.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup25 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str26 = optionGroup25.getSelected();
        java.util.Collection<java.lang.String> strCollection27 = optionGroup25.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection28 = optionGroup25.getOptions();
        org.apache.commons.cli.Option option29 = null;
        optionGroup25.setSelected(option29);
        org.apache.commons.cli.Options options31 = options22.addOptionGroup(optionGroup25);
        org.apache.commons.cli.Option.Builder builder32 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder34 = builder32.argName("");
        org.apache.commons.cli.Option.Builder builder36 = builder34.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder37 = builder36.hasArgs();
        org.apache.commons.cli.Option.Builder builder39 = builder36.hasArg(true);
        org.apache.commons.cli.Option.Builder builder41 = builder36.longOpt("[]");
        org.apache.commons.cli.Option option42 = builder36.build();
        boolean boolean43 = option42.requiresArg();
        org.apache.commons.cli.OptionGroup optionGroup44 = optionGroup25.addOption(option42);
        boolean boolean45 = option10.equals((java.lang.Object) option42);
        java.lang.String str46 = option10.getSince();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter47 = option10.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str15, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList16);
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str19, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList20);
        org.junit.Assert.assertNotNull(optionList21);
        org.junit.Assert.assertNotNull(options22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertNotNull(strCollection27);
        org.junit.Assert.assertNotNull(optionCollection28);
        org.junit.Assert.assertNotNull(options31);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(option42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNotNull(optionGroup44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNull(str46);
        org.junit.Assert.assertNotNull(wildcardConverter47);
    }

    @Test
    public void test421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test421");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.since("");
        org.apache.commons.cli.Option.Builder builder10 = builder8.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test422");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        boolean boolean16 = option10.hasArg();
        boolean boolean17 = option10.hasOptionalArg();
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder18.argName("");
        org.apache.commons.cli.Option.Builder builder22 = builder20.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder23 = builder22.hasArgs();
        org.apache.commons.cli.Option.Builder builder25 = builder22.hasArg(true);
        org.apache.commons.cli.Option.Builder builder27 = builder22.longOpt("[]");
        org.apache.commons.cli.Option option28 = builder22.build();
        boolean boolean29 = option28.isRequired();
        boolean boolean30 = option28.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter31 = option28.getConverter();
        boolean boolean32 = option28.hasArg();
        boolean boolean33 = option28.hasLongOpt();
        // The following exception was thrown during execution in test generation
        try {
            option10.setType((java.lang.Object) option28);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option cannot be cast to class java.lang.Class (org.apache.commons.cli.Option is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(option28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(wildcardConverter31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test423");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder18.argName("");
        org.apache.commons.cli.Option.Builder builder22 = builder20.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder23 = builder22.hasArgs();
        org.apache.commons.cli.Option.Builder builder25 = builder22.hasArg(true);
        org.apache.commons.cli.Option.Builder builder27 = builder22.longOpt("[]");
        org.apache.commons.cli.Option option28 = builder22.build();
        boolean boolean29 = option28.requiresArg();
        org.apache.commons.cli.OptionGroup optionGroup30 = optionGroup11.addOption(option28);
        boolean boolean31 = option28.acceptsArg();
        java.lang.String str32 = option28.toString();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(option28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(optionGroup30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str32, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test424");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        boolean boolean13 = option10.hasLongOpt();
        char char14 = option10.getValueSeparator();
        int int15 = option10.getArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '\000' + "'", char14 == '\000');
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 32 + "'", int15 == 32);
    }

    @Test
    public void test425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test425");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        org.apache.commons.cli.Option.Builder builder21 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder23 = builder21.argName("");
        org.apache.commons.cli.Option.Builder builder25 = builder23.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder26 = builder25.hasArgs();
        org.apache.commons.cli.Option.Builder builder28 = builder25.hasArg(true);
        org.apache.commons.cli.Option.Builder builder30 = builder25.longOpt("[]");
        org.apache.commons.cli.Option option31 = builder25.build();
        boolean boolean32 = option31.isRequired();
        boolean boolean33 = option31.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter34 = option31.getConverter();
        java.lang.String str35 = option31.toDeprecatedString();
        java.util.List<java.lang.String> strList36 = option31.getValuesList();
        boolean boolean37 = option15.equals((java.lang.Object) option31);
        option15.setDescription("hi!");
        int int40 = option15.getId();
        option15.setValueSeparator(' ');
        option15.setDescription("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(option31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(wildcardConverter34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "" + "'", str35, "");
        org.junit.Assert.assertNotNull(strList36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 91 + "'", int40 == 91);
    }

    @Test
    public void test426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test426");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection5 = options0.getOptionGroups();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(optionGroupCollection5);
    }

    @Test
    public void test427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test427");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        boolean boolean14 = option10.isDeprecated();
        boolean boolean15 = option10.hasArg();
        boolean boolean16 = option10.isValuesEmpty();
        java.util.List<java.lang.String> strList17 = option10.getValuesList();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean19 = option10.addValue("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(strList17);
    }

    @Test
    public void test428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test428");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[--hi!]", "[--[]]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test429");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]", true, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test430");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        java.util.List<?> wildcardList10 = options8.getRequiredOptions();
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder11.argName("");
        org.apache.commons.cli.Option.Builder builder15 = builder13.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder18 = builder15.hasArg(true);
        org.apache.commons.cli.Option.Builder builder20 = builder15.longOpt("[]");
        org.apache.commons.cli.Option option21 = builder15.build();
        boolean boolean22 = option21.isRequired();
        boolean boolean23 = option21.isValuesEmpty();
        option21.setRequired(true);
        int int26 = option21.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup27 = options8.getOptionGroup(option21);
        org.apache.commons.cli.Converter<?, ?> wildcardConverter28 = option21.getConverter();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNotNull(wildcardList10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(option21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 1 + "'", int26 == 1);
        org.junit.Assert.assertNull(optionGroup27);
        org.junit.Assert.assertNotNull(wildcardConverter28);
    }

    @Test
    public void test431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test431");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = options11.addOptions(options15);
        boolean boolean21 = options15.hasOption("hi!");
        boolean boolean23 = options15.hasOption("[]");
        boolean boolean25 = options15.hasLongOption("hi!");
        org.apache.commons.cli.Options options26 = options8.addOptions(options15);
        java.util.List<java.lang.String> strList28 = options8.getMatchingOptions("[]");
        boolean boolean30 = options8.hasShortOption("[]");
        java.util.List<java.lang.String> strList32 = options8.getMatchingOptions("hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(options26);
        org.junit.Assert.assertNotNull(strList28);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(strList32);
    }

    @Test
    public void test432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test432");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder8.hasArg(false);
        org.apache.commons.cli.Option.Builder builder12 = builder8.valueSeparator('#');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option13 = builder8.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test433");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        org.apache.commons.cli.OptionGroup optionGroup9 = new org.apache.commons.cli.OptionGroup();
        optionGroup9.setRequired(false);
        org.apache.commons.cli.Options options12 = options8.addOptionGroup(optionGroup9);
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder17.hasArg(true);
        org.apache.commons.cli.Option.Builder builder22 = builder17.longOpt("[]");
        org.apache.commons.cli.Option option23 = builder17.build();
        boolean boolean24 = option23.isRequired();
        boolean boolean25 = option23.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter26 = option23.getConverter();
        java.lang.String str27 = option23.getLongOpt();
        java.lang.Object obj28 = option23.clone();
        org.apache.commons.cli.Options options29 = options8.addOption(option23);
        org.apache.commons.cli.OptionGroup optionGroup30 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str31 = optionGroup30.getSelected();
        java.util.Collection<java.lang.String> strCollection32 = optionGroup30.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection33 = optionGroup30.getOptions();
        java.lang.String str34 = optionGroup30.getSelected();
        org.apache.commons.cli.Options options35 = options8.addOptionGroup(optionGroup30);
        org.apache.commons.cli.Option.Builder builder36 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder38 = builder36.argName("");
        org.apache.commons.cli.Option.Builder builder40 = builder38.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder41 = builder40.hasArgs();
        org.apache.commons.cli.Option.Builder builder43 = builder40.hasArg(true);
        org.apache.commons.cli.Option.Builder builder45 = builder40.longOpt("[]");
        org.apache.commons.cli.Option option46 = builder40.build();
        boolean boolean47 = option46.isRequired();
        boolean boolean48 = option46.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter49 = option46.getConverter();
        java.lang.String str50 = option46.getLongOpt();
        java.lang.Object obj51 = option46.clone();
        boolean boolean52 = option46.hasArgName();
        java.lang.Object obj53 = option46.getType();
        org.apache.commons.cli.Options options54 = options8.addOption(option46);
        boolean boolean56 = options54.hasShortOption("hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options59 = options54.addOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(options12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(wildcardConverter26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
        org.junit.Assert.assertNotNull(obj28);
        org.junit.Assert.assertEquals(obj28.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options29);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNotNull(strCollection32);
        org.junit.Assert.assertNotNull(optionCollection33);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(option46);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertNotNull(wildcardConverter49);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "[]" + "'", str50, "[]");
        org.junit.Assert.assertNotNull(obj51);
        org.junit.Assert.assertEquals(obj51.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj51), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj51), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertNotNull(obj53);
        org.junit.Assert.assertEquals(obj53.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj53), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj53), "class java.lang.String");
        org.junit.Assert.assertNotNull(options54);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
    }

    @Test
    public void test434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test434");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", false, "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test435");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.lang.String str2 = optionGroup0.getSelected();
        java.lang.String str3 = optionGroup0.getSelected();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test436");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.desc("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder13 = builder11.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder14 = builder11.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test437");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes11 = null;
        org.apache.commons.cli.Option.Builder builder12 = builder9.deprecated(deprecatedAttributes11);
        org.apache.commons.cli.Option.Builder builder13 = builder12.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test438");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.requiresArg();
        java.lang.Object obj12 = option10.clone();
        java.lang.String str13 = option10.getLongOpt();
        java.lang.String str15 = option10.getValue((int) '#');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test439");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        boolean boolean3 = options0.hasShortOption("hi!");
        org.apache.commons.cli.Option option5 = options0.getOption("[]");
        org.apache.commons.cli.OptionGroup optionGroup6 = new org.apache.commons.cli.OptionGroup();
        boolean boolean7 = optionGroup6.isRequired();
        java.lang.String str8 = optionGroup6.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup6.getOptions();
        java.lang.String str10 = optionGroup6.getSelected();
        optionGroup6.setRequired(true);
        org.apache.commons.cli.Options options13 = options0.addOptionGroup(optionGroup6);
        java.lang.String str14 = optionGroup6.toString();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(option5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNotNull(options13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
    }

    @Test
    public void test440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test440");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder7.hasArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test441");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        java.lang.String str21 = option15.getLongOpt();
        java.lang.String str23 = option15.getValue((int) '4');
        option15.setDescription("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertNull(str23);
    }

    @Test
    public void test442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test442");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<?> wildcardList9 = options0.getRequiredOptions();
        org.apache.commons.cli.Option option11 = options0.getOption("[]");
        java.util.List<?> wildcardList12 = options0.getRequiredOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(wildcardList9);
        org.junit.Assert.assertNull(option11);
        org.junit.Assert.assertNotNull(wildcardList12);
    }

    @Test
    public void test443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test443");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder13 = builder11.option("[--hi!]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test444");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        java.lang.String str2 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.getSelected();
        java.lang.String str5 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[]" + "'", str2, "[]");
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(strCollection6);
    }

    @Test
    public void test445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test445");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test446");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        java.lang.String str13 = option10.getSince();
        java.lang.String str15 = option10.getValue((int) (short) 1);
        java.lang.String str16 = option10.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null [][ARG...] :: null :: class java.lang.String ]" + "'", str16, "[ Option null [][ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test447");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder16 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder18 = builder16.required();
        boolean boolean19 = option10.equals((java.lang.Object) builder16);
        boolean boolean20 = option10.isDeprecated();
        java.lang.String str21 = option10.getLongOpt();
        option10.processValue("[]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
    }

    @Test
    public void test448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test448");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test449");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        boolean boolean16 = option10.hasArgName();
        option10.setArgName("");
        java.lang.String str19 = option10.getOpt();
        java.lang.String str20 = option10.getValue();
        boolean boolean21 = option10.isDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test450");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        boolean boolean14 = option10.isDeprecated();
        java.lang.Object obj15 = option10.clone();
        boolean boolean16 = option10.hasValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test451");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options15 = options8.addOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]", "[ Options: [ short {} ] [ long {} ]", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test452");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        boolean boolean14 = option10.isDeprecated();
        option10.clearValues();
        java.lang.Object obj16 = option10.getType();
        java.lang.String str18 = option10.getValue((int) (short) 1);
        boolean boolean19 = option10.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "class java.lang.String");
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test453");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder8.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes11 = null;
        org.apache.commons.cli.Option.Builder builder12 = builder8.deprecated(deprecatedAttributes11);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test454");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        org.apache.commons.cli.OptionGroup optionGroup9 = new org.apache.commons.cli.OptionGroup();
        optionGroup9.setRequired(false);
        org.apache.commons.cli.Options options12 = options8.addOptionGroup(optionGroup9);
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder17.hasArg(true);
        org.apache.commons.cli.Option.Builder builder22 = builder17.longOpt("[]");
        org.apache.commons.cli.Option option23 = builder17.build();
        boolean boolean24 = option23.isRequired();
        boolean boolean25 = option23.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter26 = option23.getConverter();
        java.lang.String str27 = option23.getLongOpt();
        java.lang.Object obj28 = option23.clone();
        org.apache.commons.cli.Options options29 = options8.addOption(option23);
        org.apache.commons.cli.OptionGroup optionGroup30 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str31 = optionGroup30.getSelected();
        java.util.Collection<java.lang.String> strCollection32 = optionGroup30.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection33 = optionGroup30.getOptions();
        java.lang.String str34 = optionGroup30.getSelected();
        org.apache.commons.cli.Options options35 = options8.addOptionGroup(optionGroup30);
        org.apache.commons.cli.OptionGroup optionGroup36 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str37 = optionGroup36.getSelected();
        java.lang.String str38 = optionGroup36.getSelected();
        boolean boolean39 = optionGroup36.isSelected();
        org.apache.commons.cli.Options options40 = options8.addOptionGroup(optionGroup36);
        java.util.List<java.lang.String> strList42 = options40.getMatchingOptions("[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(options12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(wildcardConverter26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
        org.junit.Assert.assertNotNull(obj28);
        org.junit.Assert.assertEquals(obj28.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj28), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options29);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNotNull(strCollection32);
        org.junit.Assert.assertNotNull(optionCollection33);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertNull(str37);
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(options40);
        org.junit.Assert.assertNotNull(strList42);
    }

    @Test
    public void test455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test455");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        option10.setArgName("[]");
        java.lang.String str19 = option10.toString();
        boolean boolean20 = option10.isDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str19, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test456");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.requiresArg();
        java.lang.Object obj12 = option10.clone();
        option10.setValueSeparator('4');
        boolean boolean15 = option10.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test457");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.requiresArg();
        boolean boolean12 = option10.isValuesEmpty();
        option10.processValue("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        java.lang.Object obj15 = option10.getType();
        option10.setArgs(0);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "class java.lang.String");
    }

    @Test
    public void test458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test458");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup4 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str5 = optionGroup4.getSelected();
        optionGroup4.setRequired(false);
        org.apache.commons.cli.Options options8 = options0.addOptionGroup(optionGroup4);
        org.apache.commons.cli.Option option10 = options0.getOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options13 = options0.addOption("[ Options: [ short {} ] [ long {} ]", "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNull(option10);
    }

    @Test
    public void test459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test459");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        boolean boolean14 = option10.hasArg();
        boolean boolean15 = option10.hasLongOpt();
        option10.processValue("[--hi!]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test460");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder8.since("hi!");
        org.apache.commons.cli.Option.Builder builder12 = builder10.longOpt("[]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test461");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.acceptsArg();
        java.lang.String str14 = option10.getOpt();
        boolean boolean15 = option10.hasValueSeparator();
        java.lang.Object obj16 = option10.clone();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test462");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = null;
        org.apache.commons.cli.Option.Builder builder8 = builder6.deprecated(deprecatedAttributes7);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test463");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        java.lang.Object obj12 = null;
        option10.setType(obj12);
        option10.setArgs(0);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test464");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        boolean boolean13 = option10.hasLongOpt();
        char char14 = option10.getValueSeparator();
        boolean boolean15 = option10.isValuesEmpty();
        java.lang.String str16 = option10.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '\000' + "'", char14 == '\000');
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test465");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", "[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test466");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder16 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder18 = builder16.required();
        boolean boolean19 = option10.equals((java.lang.Object) builder16);
        java.lang.String str20 = option10.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[]" + "'", str20, "[]");
    }

    @Test
    public void test467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test467");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder18.argName("");
        org.apache.commons.cli.Option.Builder builder22 = builder20.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder23 = builder22.hasArgs();
        org.apache.commons.cli.Option.Builder builder25 = builder22.hasArg(true);
        org.apache.commons.cli.Option.Builder builder27 = builder22.longOpt("[]");
        org.apache.commons.cli.Option option28 = builder22.build();
        boolean boolean29 = option28.requiresArg();
        org.apache.commons.cli.OptionGroup optionGroup30 = optionGroup11.addOption(option28);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection31 = optionGroup30.getOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(option28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(optionGroup30);
        org.junit.Assert.assertNotNull(optionCollection31);
    }

    @Test
    public void test468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test468");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", "[--[]]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test469");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasLongOption("[]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options4.getOptionGroups();
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        java.lang.String str13 = options12.toString();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options12.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = new org.apache.commons.cli.Options();
        java.lang.String str20 = options19.toString();
        java.util.List<org.apache.commons.cli.Option> optionList21 = options19.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList22 = options19.helpOptions();
        org.apache.commons.cli.Options options23 = options15.addOptions(options19);
        boolean boolean25 = options23.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options26 = new org.apache.commons.cli.Options();
        java.lang.String str27 = options26.toString();
        java.util.List<org.apache.commons.cli.Option> optionList28 = options26.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList29 = options26.helpOptions();
        org.apache.commons.cli.Options options30 = options23.addOptions(options26);
        boolean boolean32 = options26.hasShortOption("");
        boolean boolean34 = options26.hasLongOption("[]");
        org.apache.commons.cli.Options options35 = options12.addOptions(options26);
        org.apache.commons.cli.Options options36 = options4.addOptions(options26);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options39 = options26.addOption("hi!", "[--[]]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str13, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str20, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList21);
        org.junit.Assert.assertNotNull(optionList22);
        org.junit.Assert.assertNotNull(options23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str27, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList28);
        org.junit.Assert.assertNotNull(optionList29);
        org.junit.Assert.assertNotNull(options30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertNotNull(options36);
    }

    @Test
    public void test470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test470");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder8.hasArg(false);
        org.apache.commons.cli.Option.Builder builder12 = builder8.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder14 = builder8.valueSeparator('\000');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test471");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.since("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test472");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArg(false);
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("[ Option null [] [ARG] :: null :: class java.lang.String ]");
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
    public void test473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test473");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[--[]]", true, "[--[]]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test474");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        boolean boolean2 = options0.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option option4 = options0.getOption("hi!");
        java.util.List<java.lang.String> strList6 = options0.getMatchingOptions("[]");
        boolean boolean8 = options0.hasLongOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertNotNull(strList6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test475");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.toString();
        option10.setLongOpt("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        boolean boolean17 = option10.hasArg();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean19 = option10.addValue("[--hi!]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str14, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test476");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        java.lang.Object obj17 = option10.getType();
        boolean boolean18 = option10.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test477");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        option10.setArgName("[]");
        boolean boolean19 = option10.isValuesEmpty();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test478");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder8 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder5.valueSeparator('a');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test479");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options8.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str12 = optionGroup11.getSelected();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup11.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup11.getOptions();
        org.apache.commons.cli.Option option15 = null;
        optionGroup11.setSelected(option15);
        org.apache.commons.cli.Options options17 = options8.addOptionGroup(optionGroup11);
        boolean boolean18 = optionGroup11.isSelected();
        java.lang.String str19 = optionGroup11.toString();
        java.util.Collection<java.lang.String> strCollection20 = optionGroup11.getNames();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strCollection13);
        org.junit.Assert.assertNotNull(optionCollection14);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[]" + "'", str19, "[]");
        org.junit.Assert.assertNotNull(strCollection20);
    }

    @Test
    public void test480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test480");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<?> wildcardList9 = options4.getRequiredOptions();
        org.apache.commons.cli.Option option11 = options4.getOption("");
        boolean boolean13 = options4.hasLongOption("hi!");
        java.util.List<org.apache.commons.cli.Option> optionList14 = options4.helpOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(wildcardList9);
        org.junit.Assert.assertNull(option11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(optionList14);
    }

    @Test
    public void test481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test481");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        boolean boolean16 = option15.isRequired();
        boolean boolean17 = option15.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option15.getConverter();
        boolean boolean19 = option15.isDeprecated();
        org.apache.commons.cli.Options options20 = options0.addOption(option15);
        java.util.List<java.lang.String> strList21 = option15.getValuesList();
        option15.setOptionalArg(true);
        java.lang.String str25 = option15.getValue((int) '\000');
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertNotNull(strList21);
        org.junit.Assert.assertNull(str25);
    }

    @Test
    public void test482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test482");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup4 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str5 = optionGroup4.getSelected();
        optionGroup4.setRequired(false);
        org.apache.commons.cli.Options options8 = options0.addOptionGroup(optionGroup4);
        org.apache.commons.cli.Option option10 = options0.getOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        boolean boolean12 = options0.hasOption("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNull(option10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test483");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        java.lang.String str13 = option10.getSince();
        java.lang.String str15 = option10.getValue((int) (short) 1);
        option10.setArgs(104);
        java.lang.Object obj18 = option10.clone();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNotNull(obj18);
        org.junit.Assert.assertEquals(obj18.toString(), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj18), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj18), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test484");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder10.required(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option13 = builder10.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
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
    public void test485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test485");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        org.apache.commons.cli.Option option11 = options8.getOption("[ Options: [ short {} ] [ long {} ]");
        boolean boolean13 = options8.hasOption("");
        boolean boolean15 = options8.hasOption("");
        boolean boolean17 = options8.hasLongOption("hi!");
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder18.argName("");
        org.apache.commons.cli.Option.Builder builder22 = builder20.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder23 = builder22.hasArgs();
        org.apache.commons.cli.Option.Builder builder25 = builder22.hasArg(true);
        org.apache.commons.cli.Option.Builder builder27 = builder22.longOpt("[]");
        org.apache.commons.cli.Option option28 = builder22.build();
        boolean boolean29 = option28.isRequired();
        boolean boolean30 = option28.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter31 = option28.getConverter();
        boolean boolean32 = option28.isDeprecated();
        boolean boolean33 = option28.hasArg();
        option28.clearValues();
        java.lang.String str35 = option28.getSince();
        org.apache.commons.cli.Options options36 = options8.addOption(option28);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNull(option11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(option28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(wildcardConverter31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNull(str35);
        org.junit.Assert.assertNotNull(options36);
    }

    @Test
    public void test486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test486");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        option10.setRequired(true);
        java.lang.String str15 = option10.getLongOpt();
        java.lang.String str17 = option10.getValue(91);
        java.lang.String str18 = option10.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[]" + "'", str15, "[]");
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test487");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.required();
        org.apache.commons.cli.Option.Builder builder5 = builder3.valueSeparator('#');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option6 = builder3.get();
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
    public void test488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test488");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        boolean boolean10 = options4.hasLongOption("[]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options4.getOptionGroups();
        java.util.List<org.apache.commons.cli.Option> optionList12 = options4.helpOptions();
        org.apache.commons.cli.Option option14 = options4.getOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection11);
        org.junit.Assert.assertNotNull(optionList12);
        org.junit.Assert.assertNull(option14);
    }

    @Test
    public void test489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test489");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.String str16 = option10.getValue();
        option10.setArgName("[]");
        int int19 = option10.getArgs();
        boolean boolean20 = option10.isValuesEmpty();
        boolean boolean21 = option10.acceptsArg();
        option10.setLongOpt("[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 1 + "'", int19 == 1);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test490");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.desc("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder7 = builder5.numberOfArgs((int) (short) 1);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[--hi!]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test491");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.List<org.apache.commons.cli.Option> optionList9 = options8.helpOptions();
        java.util.List<?> wildcardList10 = options8.getRequiredOptions();
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder11.argName("");
        org.apache.commons.cli.Option.Builder builder15 = builder13.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder18 = builder15.hasArg(true);
        org.apache.commons.cli.Option.Builder builder20 = builder15.longOpt("[]");
        org.apache.commons.cli.Option option21 = builder15.build();
        boolean boolean22 = option21.isRequired();
        boolean boolean23 = option21.isValuesEmpty();
        option21.setRequired(true);
        int int26 = option21.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup27 = options8.getOptionGroup(option21);
        option21.processValue("[]");
        option21.setLongOpt("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNotNull(wildcardList10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(option21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 1 + "'", int26 == 1);
        org.junit.Assert.assertNull(optionGroup27);
    }

    @Test
    public void test492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test492");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.required();
        org.apache.commons.cli.Option.Builder builder5 = builder3.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder6 = builder3.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test493");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        java.util.List<java.lang.String> strList13 = option10.getValuesList();
        option10.setLongOpt("[ Options: [ short {} ] [ long {} ]");
        int int16 = option10.getArgs();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes17 = option10.getDeprecated();
        java.lang.String str18 = option10.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strList13);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 1 + "'", int16 == 1);
        org.junit.Assert.assertNull(deprecatedAttributes17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str18, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test494");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option10.getConverter();
        java.lang.String str14 = option10.getLongOpt();
        java.lang.Object obj15 = option10.clone();
        java.lang.Object obj16 = option10.clone();
        java.lang.String str17 = option10.getValue();
        boolean boolean18 = option10.isValuesEmpty();
        option10.setRequired(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test495");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.lang.String str2 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[]" + "'", str2, "[]");
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertNotNull(optionCollection6);
    }

    @Test
    public void test496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test496");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = null;
        org.apache.commons.cli.Option.Builder builder8 = builder2.deprecated(deprecatedAttributes7);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder2.deprecated(deprecatedAttributes9);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder12 = builder2.option("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test497");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.lang.String str2 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        org.apache.commons.cli.Option.Builder builder4 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder6 = builder4.argName("");
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder8.hasArg(true);
        org.apache.commons.cli.Option.Builder builder13 = builder8.longOpt("[]");
        org.apache.commons.cli.Option option14 = builder8.build();
        boolean boolean15 = option14.isRequired();
        optionGroup0.setSelected(option14);
        option14.setOptionalArg(false);
        option14.setValueSeparator('4');
        org.apache.commons.cli.Options options21 = new org.apache.commons.cli.Options();
        java.lang.String str22 = options21.toString();
        java.util.List<org.apache.commons.cli.Option> optionList23 = options21.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList24 = options21.helpOptions();
        org.apache.commons.cli.Options options25 = new org.apache.commons.cli.Options();
        java.lang.String str26 = options25.toString();
        java.util.List<org.apache.commons.cli.Option> optionList27 = options25.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList28 = options25.helpOptions();
        org.apache.commons.cli.Options options29 = options21.addOptions(options25);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection30 = options21.getOptionGroups();
        boolean boolean31 = option14.equals((java.lang.Object) optionGroupCollection30);
        java.lang.String str32 = option14.toDeprecatedString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[]" + "'", str2, "[]");
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str22, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList23);
        org.junit.Assert.assertNotNull(optionList24);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str26, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList27);
        org.junit.Assert.assertNotNull(optionList28);
        org.junit.Assert.assertNotNull(options29);
        org.junit.Assert.assertNotNull(optionGroupCollection30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "" + "'", str32, "");
    }

    @Test
    public void test498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test498");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[--hi!]", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test499");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder10 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder11 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder13 = builder6.argName("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest0.test500");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.isRequired();
        java.lang.String str14 = option10.toDeprecatedString();
        java.util.List<java.lang.String> strList15 = option10.getValuesList();
        java.lang.String str16 = option10.getDescription();
        java.lang.String str18 = option10.getValue("[--hi!]");
        java.lang.String str19 = option10.getOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(strList15);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[--hi!]" + "'", str18, "[--hi!]");
        org.junit.Assert.assertNull(str19);
    }
}

