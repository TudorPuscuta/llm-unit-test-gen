package org.apache.commons.cli;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class OptionRandoopTest0 {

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
            System.out.format("%n%s%n", "OptionRandoopTest0.test0001");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0002");
        org.apache.commons.cli.Option[] optionArray0 = org.apache.commons.cli.Option.EMPTY_ARRAY;
        org.junit.Assert.assertNotNull(optionArray0);
        org.junit.Assert.assertArrayEquals(optionArray0, new org.apache.commons.cli.Option[] {});
    }

    @Test
    public void test0003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0003");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0004");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.Class<?> wildcardClass1 = deprecatedAttributes0.getClass();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test0005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0005");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "hi!", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0006");
        org.apache.commons.cli.Converter<java.net.URL, java.net.MalformedURLException> uRLConverter0 = org.apache.commons.cli.Converter.URL;
        org.junit.Assert.assertNotNull(uRLConverter0);
    }

    @Test
    public void test0007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0007");
        int int0 = org.apache.commons.cli.Option.UNINITIALIZED;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + (-1) + "'", int0 == (-1));
    }

    @Test
    public void test0008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0008");
        org.apache.commons.cli.Converter<java.lang.Object, java.lang.ReflectiveOperationException> objConverter0 = org.apache.commons.cli.Converter.OBJECT;
        org.junit.Assert.assertNotNull(objConverter0);
    }

    @Test
    public void test0009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0009");
        int int0 = org.apache.commons.cli.Option.UNLIMITED_VALUES;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + (-2) + "'", int0 == (-2));
    }

    @Test
    public void test0010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0010");
        org.apache.commons.cli.Converter<java.lang.Number, java.lang.NumberFormatException> numberConverter0 = org.apache.commons.cli.Converter.NUMBER;
        org.junit.Assert.assertNotNull(numberConverter0);
    }

    @Test
    public void test0011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0011");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "hi!", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0012");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        java.lang.Class<?> wildcardClass2 = builder1.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test0013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0013");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = builder1.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
    }

    @Test
    public void test0014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0014");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0015");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("hi!", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0016");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("hi!", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0017");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        java.lang.Class<?> wildcardClass3 = builder1.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0018");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = builder1.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
    }

    @Test
    public void test0019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0019");
        org.apache.commons.cli.Converter<java.util.Date, java.text.ParseException> dateConverter0 = org.apache.commons.cli.Converter.DATE;
        java.lang.Class<?> wildcardClass1 = dateConverter0.getClass();
        org.junit.Assert.assertNotNull(dateConverter0);
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test0020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0020");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("hi!", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0021");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0022");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "hi!", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0023");
        org.apache.commons.cli.Converter<?, java.lang.RuntimeException> wildcardConverter0 = org.apache.commons.cli.Converter.DEFAULT;
        java.lang.Class<?> wildcardClass1 = wildcardConverter0.getClass();
        org.junit.Assert.assertNotNull(wildcardConverter0);
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test0024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0024");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option1 = builder0.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
    }

    @Test
    public void test0025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0025");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = option8.addValue("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test0026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0026");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArg();
        org.apache.commons.cli.Option.Builder builder13 = builder11.numberOfArgs((int) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            option8.setType((java.lang.Object) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Byte cannot be cast to class java.lang.Class (java.lang.Byte and java.lang.Class are in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test0027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0027");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "hi!", false, "Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0028");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option6 = builder4.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0029");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]", "Deprecated", false, "Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0030");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0031");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setOptionalArg(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder11 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder13 = builder11.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder15 = builder13.setForRemoval(false);
        // The following exception was thrown during execution in test generation
        try {
            option8.setType((java.lang.Object) builder13);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.DeprecatedAttributes$Builder cannot be cast to class java.lang.Class (org.apache.commons.cli.DeprecatedAttributes$Builder is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test0032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0032");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder7 = builder5.option("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0033");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setSince("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setDescription("Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0034");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str1 = deprecatedAttributes0.getDescription();
        java.lang.String str2 = deprecatedAttributes0.toString();
        java.lang.String str3 = deprecatedAttributes0.getDescription();
        java.lang.String str4 = deprecatedAttributes0.getSince();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "Deprecated" + "'", str2, "Deprecated");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test0035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0035");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder1.argName("Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0036");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0037");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = option4.addValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0038");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.String str11 = option8.getLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option8.getDeprecated();
        // The following exception was thrown during execution in test generation
        try {
            int int13 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
    }

    @Test
    public void test0039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0039");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("Option 'null''': Deprecated", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0040");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setSince("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder8.setDescription("hi!");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0041");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        // The following exception was thrown during execution in test generation
        try {
            int int30 = option20.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test0042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0042");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = builder0.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
    }

    @Test
    public void test0043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0043");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = builder3.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
    }

    @Test
    public void test0044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0044");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder5 = builder2.option("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
    }

    @Test
    public void test0045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0045");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''Deprecated': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0046");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        boolean boolean13 = option8.hasLongOpt();
        option8.setValueSeparator('\000');
        java.lang.Class<?> wildcardClass16 = option8.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0047");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "", false, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0048");
        org.apache.commons.cli.Converter<java.lang.Class<?>, java.lang.ClassNotFoundException> wildcardClassConverter0 = org.apache.commons.cli.Converter.CLASS;
        org.junit.Assert.assertNotNull(wildcardClassConverter0);
    }

    @Test
    public void test0049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0049");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        boolean boolean14 = option8.hasArgName();
        boolean boolean15 = option8.hasArg();
        java.lang.Class<?> wildcardClass16 = option8.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0050");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.since("hi!");
        org.apache.commons.cli.Option.Builder builder6 = builder2.valueSeparator(' ');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option7 = builder6.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test0051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0051");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("Option 'null''Deprecated': Deprecated", true, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''Deprecated': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0052");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]", "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0053");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder12 = builder10.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder14 = builder12.setForRemoval(false);
        boolean boolean15 = option8.equals((java.lang.Object) builder14);
        boolean boolean16 = option8.hasLongOpt();
        // The following exception was thrown during execution in test generation
        try {
            int int17 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test0054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0054");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder1.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder5 = builder1.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0055");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.toDeprecatedString();
        boolean boolean15 = option8.hasArgName();
        java.lang.String str17 = option8.getValue((int) (byte) -1);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test0056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0056");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str14 = option8.getKey();
        boolean boolean15 = option8.requiresArg();
        boolean boolean17 = option8.equals((java.lang.Object) "Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test0057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0057");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder4 = builder2.required();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder6 = builder2.option("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0058");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        option8.clearValues();
        // The following exception was thrown during execution in test generation
        try {
            int int15 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test0059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0059");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean15 = option8.addValue("Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0060");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0061");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        option8.setDescription("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = option8.addValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
    }

    @Test
    public void test0062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0062");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.clearValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test0063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0063");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Option 'null''Deprecated': Deprecated", "Option 'null''Deprecated': Deprecated", false, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''Deprecated': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0064");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("Option 'null''': Deprecated", false, "Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0065");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        option20.setArgs(52);
        java.lang.String str32 = option20.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "" + "'", str32, "");
    }

    @Test
    public void test0066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0066");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str1 = deprecatedAttributes0.getDescription();
        boolean boolean2 = deprecatedAttributes0.isForRemoval();
        java.lang.String str3 = deprecatedAttributes0.getDescription();
        java.lang.String str4 = deprecatedAttributes0.toString();
        java.lang.String str5 = deprecatedAttributes0.getDescription();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "Deprecated" + "'", str4, "Deprecated");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test0067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0067");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        int int15 = option8.getArgs();
        boolean boolean16 = option8.acceptsArg();
        option8.setLongOpt("");
        java.lang.String str19 = option8.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str19, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0068");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        option8.processValue("");
        boolean boolean15 = option8.hasArg();
        boolean boolean16 = option8.isRequired();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = option8.addValue("Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test0069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0069");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        boolean boolean6 = option4.hasLongOpt();
        boolean boolean7 = option4.hasArgs();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0070");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.acceptsArg();
        java.lang.String str11 = option8.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            int int12 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test0071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0071");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        java.lang.String str15 = option8.toDeprecatedString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = option8.addValue("Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
    }

    @Test
    public void test0072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0072");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = builder0.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
    }

    @Test
    public void test0073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0073");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.since("hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option5 = builder4.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0074");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        option8.setLongOpt("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String str16 = option8.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str16, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0075");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        boolean boolean30 = option8.isDeprecated();
        boolean boolean31 = option8.hasOptionalArg();
        java.lang.String str32 = option8.toString();
        option8.setLongOpt("Option 'null''': Deprecated");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean36 = option8.addValue("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str32, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0076");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.toString();
        option8.setRequired(true);
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option8.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(wildcardConverter16);
    }

    @Test
    public void test0077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0077");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        boolean boolean15 = option8.hasArgName();
        java.lang.Object obj16 = option8.clone();
        java.lang.String str17 = option8.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Option 'null''': Deprecated" + "'", str17, "Option 'null''': Deprecated");
    }

    @Test
    public void test0078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0078");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str11 = option8.toDeprecatedString();
        option8.processValue("Option 'null''': Deprecated");
        option8.setValueSeparator('#');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str11, "Option 'null''Deprecated': Deprecated");
    }

    @Test
    public void test0079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0079");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        option8.clearValues();
        boolean boolean15 = option8.hasArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test0080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0080");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.toString();
        java.lang.String str14 = option8.getValue();
        int int15 = option8.getArgs();
        java.lang.Object obj16 = option8.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10 + "'", int15 == 10);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "class java.lang.String");
    }

    @Test
    public void test0081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0081");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder5.optionalArg(true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder10 = builder8.option("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0082");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str11 = option8.toDeprecatedString();
        char char12 = option8.getValueSeparator();
        option8.processValue("Deprecated");
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = builder17.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder20 = builder17.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("");
        org.apache.commons.cli.Option option23 = builder20.get();
        boolean boolean24 = option23.isDeprecated();
        option23.setArgs((int) '4');
        boolean boolean27 = option23.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter28 = option23.getConverter();
        boolean boolean29 = option23.hasArgName();
        boolean boolean30 = option23.hasArg();
        boolean boolean31 = option23.hasValueSeparator();
        boolean boolean32 = option8.equals((java.lang.Object) boolean31);
        java.lang.String str34 = option8.getValue("hi!");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str11, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(wildcardConverter28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "Deprecated" + "'", str34, "Deprecated");
    }

    @Test
    public void test0083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0083");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        boolean boolean15 = option8.hasArgName();
        java.lang.Object obj16 = option8.clone();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = option8.addValue("Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0084");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.hasArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
    }

    @Test
    public void test0085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0085");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder0.setDescription("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setSince("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test0086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0086");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str1 = deprecatedAttributes0.getDescription();
        boolean boolean2 = deprecatedAttributes0.isForRemoval();
        java.lang.String str3 = deprecatedAttributes0.getDescription();
        java.lang.String str4 = deprecatedAttributes0.toString();
        boolean boolean5 = deprecatedAttributes0.isForRemoval();
        java.lang.Class<?> wildcardClass6 = deprecatedAttributes0.getClass();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "Deprecated" + "'", str4, "Deprecated");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0087");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        java.lang.Class<?> wildcardClass3 = builder0.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0088");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean15 = option8.addValue("Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
    }

    @Test
    public void test0089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0089");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder4 = builder3.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter6 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder7 = builder4.converter(fileConverter6);
        org.apache.commons.cli.Option.Builder builder8 = builder2.converter(fileConverter6);
        org.apache.commons.cli.Option.Builder builder9 = builder8.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(fileConverter6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0090");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(true);
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder10.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter12 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder13 = builder10.converter(fileConverter12);
        org.apache.commons.cli.Option.Builder builder14 = builder8.converter(fileConverter12);
        org.apache.commons.cli.Option.Builder builder15 = builder2.converter(fileConverter12);
        org.apache.commons.cli.Option.Builder builder16 = builder2.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(fileConverter12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test0091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0091");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0092");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        boolean boolean13 = option8.requiresArg();
        java.lang.String str14 = option8.toDeprecatedString();
        java.lang.String str15 = option8.toDeprecatedString();
        java.lang.Object obj16 = option8.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "class java.lang.String");
    }

    @Test
    public void test0093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0093");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder1.valueSeparator('\000');
        org.apache.commons.cli.Option.Builder builder5 = builder1.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0094");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.Object obj13 = option8.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(obj13);
        org.junit.Assert.assertEquals(obj13.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj13), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj13), "class java.lang.String");
    }

    @Test
    public void test0095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0095");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Option 'null''Deprecated': Deprecated", "", false, "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''Deprecated': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0096");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setSince("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder8.setForRemoval(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0097");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setOptionalArg(true);
        boolean boolean11 = option8.acceptsArg();
        java.lang.String[] strArray12 = option8.getValues();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Class<?> wildcardClass13 = strArray12.getClass();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(strArray12);
    }

    @Test
    public void test0098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0098");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option6 = builder5.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0099");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder12 = builder10.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder14 = builder12.setForRemoval(false);
        boolean boolean15 = option8.equals((java.lang.Object) builder14);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder17 = builder14.setDescription("Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(builder17);
    }

    @Test
    public void test0100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0100");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        boolean boolean14 = option8.hasValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test0101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0101");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        boolean boolean13 = option8.requiresArg();
        java.lang.String str14 = option8.toDeprecatedString();
        java.lang.String str15 = option8.toDeprecatedString();
        // The following exception was thrown during execution in test generation
        try {
            int int16 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
    }

    @Test
    public void test0102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0102");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.String str11 = option8.getLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option8.getDeprecated();
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArgs();
        org.apache.commons.cli.Option.Builder builder15 = builder14.hasArg();
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder18 = builder15.deprecated();
        org.apache.commons.cli.Option.Builder builder20 = builder18.longOpt("");
        org.apache.commons.cli.Option option21 = builder18.get();
        option21.setLongOpt("Deprecated");
        java.lang.String str25 = option21.getValue("Option 'null''Deprecated': Deprecated");
        java.lang.String str26 = option21.getValue();
        // The following exception was thrown during execution in test generation
        try {
            option8.setType((java.lang.Object) option21);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option cannot be cast to class java.lang.Class (org.apache.commons.cli.Option is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(option21);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str25, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNull(str26);
    }

    @Test
    public void test0103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0103");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        java.lang.String str14 = deprecatedAttributes13.getDescription();
        boolean boolean15 = deprecatedAttributes13.isForRemoval();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0104");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        boolean boolean13 = option8.requiresArg();
        java.lang.String str14 = option8.getLongOpt();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter15 = option8.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(wildcardConverter15);
    }

    @Test
    public void test0105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0105");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", true, "Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0106");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", false, "Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0107");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        int int5 = option4.getArgs();
        java.lang.String str6 = option4.getArgName();
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test0108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0108");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("Option 'null''': Deprecated", true, "Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0109");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str14 = option8.getKey();
        boolean boolean15 = option8.requiresArg();
        boolean boolean16 = option8.isRequired();
        option8.setArgName("hi!");
        java.lang.String str20 = option8.getValue(10);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNull(str20);
    }

    @Test
    public void test0110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0110");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        java.lang.String str7 = option4.getValue((int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test0111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0111");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        java.lang.String str15 = option8.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = option8.addValue("");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str15, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0112");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        java.lang.String str6 = option4.getOpt();
        option4.setArgs(0);
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArg();
        org.apache.commons.cli.Option.Builder builder13 = builder11.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder14 = builder11.deprecated();
        org.apache.commons.cli.Option.Builder builder16 = builder14.longOpt("");
        org.apache.commons.cli.Option option17 = builder14.get();
        boolean boolean18 = option17.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter19 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass20 = pathConverter19.getClass();
        boolean boolean21 = option17.equals((java.lang.Object) pathConverter19);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes22 = option17.getDeprecated();
        option17.setDescription("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        // The following exception was thrown during execution in test generation
        try {
            option4.setType((java.lang.Object) option17);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option cannot be cast to class java.lang.Class (org.apache.commons.cli.Option is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Deprecated" + "'", str6, "Deprecated");
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(pathConverter19);
        org.junit.Assert.assertNotNull(wildcardClass20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes22);
    }

    @Test
    public void test0113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0113");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        boolean boolean11 = option8.acceptsArg();
        java.lang.String str12 = option8.toDeprecatedString();
        char char13 = option8.getValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Option 'null''': Deprecated" + "'", str12, "Option 'null''': Deprecated");
        org.junit.Assert.assertTrue("'" + char13 + "' != '" + '\000' + "'", char13 == '\000');
    }

    @Test
    public void test0114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0114");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", true, "Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0115");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        boolean boolean13 = option8.hasLongOpt();
        option8.setValueSeparator('\000');
        boolean boolean16 = option8.acceptsArg();
        org.apache.commons.cli.Option.Builder builder17 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder19 = builder18.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter20 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder21 = builder19.converter(fileConverter20);
        option8.setConverter(fileConverter20);
        option8.setArgs((int) (byte) 100);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(fileConverter20);
        org.junit.Assert.assertNotNull(builder21);
    }

    @Test
    public void test0116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0116");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        int int15 = option8.getArgs();
        boolean boolean16 = option8.acceptsArg();
        boolean boolean17 = option8.hasArg();
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder19 = builder18.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder19.hasArg();
        org.apache.commons.cli.Option.Builder builder22 = builder20.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder23 = builder20.deprecated();
        org.apache.commons.cli.Option.Builder builder25 = builder23.longOpt("");
        org.apache.commons.cli.Option option26 = builder23.get();
        option26.setLongOpt("Deprecated");
        java.lang.String str29 = option26.toDeprecatedString();
        option26.processValue("Option 'null''': Deprecated");
        // The following exception was thrown during execution in test generation
        try {
            option8.setType((java.lang.Object) "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.String cannot be cast to class java.lang.Class (java.lang.String and java.lang.Class are in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(option26);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str29, "Option 'null''Deprecated': Deprecated");
    }

    @Test
    public void test0117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0117");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        option8.setOptionalArg(false);
        java.util.List<java.lang.String> strList16 = option8.getValuesList();
        option8.setDescription("hi!");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes19 = option8.getDeprecated();
        java.lang.String str20 = deprecatedAttributes19.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertNotNull(strList16);
        org.junit.Assert.assertNotNull(deprecatedAttributes19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "Deprecated" + "'", str20, "Deprecated");
    }

    @Test
    public void test0118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0118");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        java.lang.String str14 = option8.toDeprecatedString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean16 = option8.addValue("Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
    }

    @Test
    public void test0119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0119");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.getKey();
        boolean boolean15 = option8.hasValueSeparator();
        boolean boolean16 = option8.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test0120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0120");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder1.valueSeparator('\000');
        org.apache.commons.cli.Option.Builder builder5 = builder4.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0121");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        option8.setLongOpt("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String str16 = option8.getSince();
        boolean boolean18 = option8.equals((java.lang.Object) 100.0f);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test0122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0122");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        boolean boolean14 = option8.hasArgName();
        option8.setDescription("");
        java.lang.String str17 = option8.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Option 'null''': Deprecated" + "'", str17, "Option 'null''': Deprecated");
    }

    @Test
    public void test0123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0123");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str15 = option8.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder16 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArgs();
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArg();
        org.apache.commons.cli.Option.Builder builder20 = builder18.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder21 = builder18.deprecated();
        org.apache.commons.cli.Option.Builder builder23 = builder21.longOpt("");
        org.apache.commons.cli.Option option24 = builder21.get();
        boolean boolean25 = option24.isDeprecated();
        boolean boolean26 = option24.isRequired();
        java.lang.Object obj27 = option24.clone();
        org.apache.commons.cli.Option.Builder builder28 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder29 = builder28.hasArgs();
        org.apache.commons.cli.Option.Builder builder30 = builder29.hasArg();
        org.apache.commons.cli.Option.Builder builder32 = builder30.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder33 = builder30.deprecated();
        org.apache.commons.cli.Option.Builder builder35 = builder33.longOpt("");
        org.apache.commons.cli.Option option36 = builder33.get();
        boolean boolean37 = option36.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder38 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder40 = builder38.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder42 = builder40.setForRemoval(false);
        boolean boolean43 = option36.equals((java.lang.Object) builder42);
        boolean boolean44 = option36.hasLongOpt();
        boolean boolean45 = option24.equals((java.lang.Object) option36);
        boolean boolean46 = option24.isDeprecated();
        boolean boolean47 = option8.equals((java.lang.Object) boolean46);
        java.lang.String str48 = option8.getArgName();
        option8.setArgName("Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str15, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(option24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(obj27);
        org.junit.Assert.assertEquals(obj27.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj27), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj27), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(option36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "Deprecated" + "'", str48, "Deprecated");
    }

    @Test
    public void test0124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0124");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        boolean boolean14 = option8.hasArgs();
        java.lang.Object obj15 = option8.clone();
        // The following exception was thrown during execution in test generation
        try {
            int int16 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0125");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("Option 'null''Deprecated': Deprecated", "Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''Deprecated': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0126");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.String str11 = option8.getLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option8.getDeprecated();
        java.lang.Class<?> wildcardClass13 = deprecatedAttributes12.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0127");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setDescription("Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setDescription("hi!");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0128");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        boolean boolean13 = option8.requiresArg();
        java.lang.String str14 = option8.getLongOpt();
        java.lang.String str15 = option8.getSince();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option8.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNotNull(wildcardConverter16);
    }

    @Test
    public void test0129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0129");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        // The following exception was thrown during execution in test generation
        try {
            int int14 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
    }

    @Test
    public void test0130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0130");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str15 = option8.getValue("Option 'null''': Deprecated");
        boolean boolean16 = option8.requiresArg();
        boolean boolean17 = option8.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test0131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0131");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.getValue();
        // The following exception was thrown during execution in test generation
        try {
            int int15 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test0132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0132");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        boolean boolean6 = option4.hasLongOpt();
        java.lang.String str7 = option4.getArgName();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test0133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0133");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("Option 'null''': Deprecated", true, "Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0134");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        boolean boolean6 = option4.hasLongOpt();
        boolean boolean7 = option4.isValuesEmpty();
        java.lang.String str8 = option4.toDeprecatedString();
        boolean boolean9 = option4.hasOptionalArg();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0135");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "Option 'null''': Deprecated", false, "Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0136");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        boolean boolean1 = deprecatedAttributes0.isForRemoval();
        java.lang.String str2 = deprecatedAttributes0.getSince();
        java.lang.String str3 = deprecatedAttributes0.getSince();
        java.lang.String str4 = deprecatedAttributes0.getSince();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test0137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0137");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]", "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0138");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        java.lang.String str14 = option8.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test0139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0139");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        boolean boolean14 = option8.hasLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test0140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0140");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        int int15 = option8.getArgs();
        java.lang.String str16 = option8.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0141");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        option20.setArgName("Deprecated");
        boolean boolean24 = option20.hasLongOpt();
        java.lang.String str25 = option20.getSince();
        java.lang.String str27 = option20.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder28 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder29 = builder28.hasArgs();
        org.apache.commons.cli.Option.Builder builder30 = builder29.hasArg();
        org.apache.commons.cli.Option.Builder builder32 = builder30.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder33 = builder30.deprecated();
        org.apache.commons.cli.Option.Builder builder35 = builder33.longOpt("");
        org.apache.commons.cli.Option option36 = builder33.get();
        boolean boolean37 = option36.isDeprecated();
        boolean boolean38 = option36.isRequired();
        java.lang.Object obj39 = option36.clone();
        org.apache.commons.cli.Option.Builder builder40 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder41 = builder40.hasArgs();
        org.apache.commons.cli.Option.Builder builder42 = builder41.hasArg();
        org.apache.commons.cli.Option.Builder builder44 = builder42.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder45 = builder42.deprecated();
        org.apache.commons.cli.Option.Builder builder47 = builder45.longOpt("");
        org.apache.commons.cli.Option option48 = builder45.get();
        boolean boolean49 = option48.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder50 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder52 = builder50.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder54 = builder52.setForRemoval(false);
        boolean boolean55 = option48.equals((java.lang.Object) builder54);
        boolean boolean56 = option48.hasLongOpt();
        boolean boolean57 = option36.equals((java.lang.Object) option48);
        boolean boolean58 = option36.isDeprecated();
        boolean boolean59 = option20.equals((java.lang.Object) boolean58);
        boolean boolean60 = option8.equals((java.lang.Object) boolean59);
        java.lang.Object obj61 = option8.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str27, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(option36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(obj39);
        org.junit.Assert.assertEquals(obj39.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj39), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj39), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(option48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertNotNull(obj61);
        org.junit.Assert.assertEquals(obj61.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj61), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj61), "class java.lang.String");
    }

    @Test
    public void test0142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0142");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        option20.setArgName("Deprecated");
        boolean boolean24 = option20.hasLongOpt();
        java.lang.String str25 = option20.getSince();
        java.lang.String str27 = option20.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder28 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder29 = builder28.hasArgs();
        org.apache.commons.cli.Option.Builder builder30 = builder29.hasArg();
        org.apache.commons.cli.Option.Builder builder32 = builder30.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder33 = builder30.deprecated();
        org.apache.commons.cli.Option.Builder builder35 = builder33.longOpt("");
        org.apache.commons.cli.Option option36 = builder33.get();
        boolean boolean37 = option36.isDeprecated();
        boolean boolean38 = option36.isRequired();
        java.lang.Object obj39 = option36.clone();
        org.apache.commons.cli.Option.Builder builder40 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder41 = builder40.hasArgs();
        org.apache.commons.cli.Option.Builder builder42 = builder41.hasArg();
        org.apache.commons.cli.Option.Builder builder44 = builder42.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder45 = builder42.deprecated();
        org.apache.commons.cli.Option.Builder builder47 = builder45.longOpt("");
        org.apache.commons.cli.Option option48 = builder45.get();
        boolean boolean49 = option48.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder50 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder52 = builder50.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder54 = builder52.setForRemoval(false);
        boolean boolean55 = option48.equals((java.lang.Object) builder54);
        boolean boolean56 = option48.hasLongOpt();
        boolean boolean57 = option36.equals((java.lang.Object) option48);
        boolean boolean58 = option36.isDeprecated();
        boolean boolean59 = option20.equals((java.lang.Object) boolean58);
        boolean boolean60 = option8.equals((java.lang.Object) boolean59);
        boolean boolean61 = option8.requiresArg();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean63 = option8.addValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str27, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(option36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(obj39);
        org.junit.Assert.assertEquals(obj39.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj39), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj39), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(option48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
    }

    @Test
    public void test0143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0143");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        option8.setOptionalArg(false);
        boolean boolean16 = option8.hasArgName();
        // The following exception was thrown during execution in test generation
        try {
            int int17 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test0144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0144");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        boolean boolean30 = option8.isDeprecated();
        org.apache.commons.cli.Option.Builder builder31 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder32 = builder31.hasArgs();
        org.apache.commons.cli.Option.Builder builder33 = builder32.hasArg();
        org.apache.commons.cli.Option.Builder builder35 = builder33.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder36 = builder33.deprecated();
        org.apache.commons.cli.Option.Builder builder38 = builder36.longOpt("");
        org.apache.commons.cli.Option option39 = builder36.get();
        boolean boolean40 = option39.isDeprecated();
        option39.setArgName("Deprecated");
        char char43 = option39.getValueSeparator();
        java.lang.String str44 = option39.getLongOpt();
        java.lang.String str45 = option39.getKey();
        boolean boolean46 = option8.equals((java.lang.Object) option39);
        java.lang.String str47 = option39.getOpt();
        boolean boolean48 = option39.isValuesEmpty();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(option39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + char43 + "' != '" + '\000' + "'", char43 == '\000');
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "" + "'", str44, "");
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "" + "'", str45, "");
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNull(str47);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
    }

    @Test
    public void test0145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0145");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", "Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0146");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        java.lang.String str14 = option8.getSince();
        boolean boolean15 = option8.hasArgs();
        option8.processValue("");
        java.lang.String str18 = option8.getDescription();
        java.lang.String str19 = option8.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test0147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0147");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        boolean boolean13 = option8.hasLongOpt();
        option8.setValueSeparator('\000');
        boolean boolean16 = option8.acceptsArg();
        org.apache.commons.cli.Option.Builder builder17 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder19 = builder18.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter20 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder21 = builder19.converter(fileConverter20);
        option8.setConverter(fileConverter20);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes23 = option8.getDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(fileConverter20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(deprecatedAttributes23);
    }

    @Test
    public void test0148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0148");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder0.setDescription("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = builder4.get();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = builder4.get();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setForRemoval(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(deprecatedAttributes5);
        org.junit.Assert.assertNotNull(deprecatedAttributes6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0149");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        java.lang.String str14 = option8.getSince();
        boolean boolean15 = option8.hasArgs();
        option8.processValue("");
        java.lang.String str18 = option8.getDescription();
        org.apache.commons.cli.Option.Builder builder19 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder19.hasArgs();
        org.apache.commons.cli.Option.Builder builder21 = builder19.valueSeparator();
        org.apache.commons.cli.Option.Builder builder23 = builder21.longOpt("");
        org.apache.commons.cli.Option.Builder builder24 = builder21.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            option8.setType((java.lang.Object) builder24);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option$Builder cannot be cast to class java.lang.Class (org.apache.commons.cli.Option$Builder is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
    }

    @Test
    public void test0150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0150");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.getKey();
        boolean boolean15 = option8.hasValueSeparator();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option8.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(wildcardConverter16);
    }

    @Test
    public void test0151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0151");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        boolean boolean30 = option20.hasArgs();
        java.lang.String str31 = option20.getValue();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNull(str31);
    }

    @Test
    public void test0152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0152");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Option.Builder builder7 = builder4.longOpt("Deprecated");
        org.apache.commons.cli.Option.Builder builder8 = builder7.required();
        java.lang.Class<?> wildcardClass9 = builder8.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0153");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder5.optionalArg(true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option9 = builder8.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0154");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0155");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        java.lang.String str14 = option8.getOpt();
        boolean boolean15 = option8.requiresArg();
        java.lang.String str16 = option8.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test0156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0156");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        java.lang.String str13 = option8.getDescription();
        java.lang.Object obj14 = option8.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(obj14);
        org.junit.Assert.assertEquals(obj14.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj14), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj14), "class java.lang.String");
    }

    @Test
    public void test0157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0157");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str14 = option8.getKey();
        boolean boolean15 = option8.hasOptionalArg();
        boolean boolean16 = option8.hasArgs();
        java.lang.String str17 = option8.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
    }

    @Test
    public void test0158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0158");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder4 = builder0.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder6.required(true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder10 = builder6.option("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0159");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.acceptsArg();
        java.lang.String str11 = option8.getDescription();
        boolean boolean12 = option8.acceptsArg();
        boolean boolean13 = option8.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test0160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0160");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder12 = builder10.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder14 = builder12.setForRemoval(false);
        boolean boolean15 = option8.equals((java.lang.Object) builder14);
        boolean boolean16 = option8.hasLongOpt();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = option8.addValue("Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test0161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0161");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        boolean boolean13 = option8.requiresArg();
        option8.setDescription("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String str16 = option8.getDescription();
        java.lang.String str18 = option8.getValue("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str16, "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test0162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0162");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder4 = builder3.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter6 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder7 = builder4.converter(fileConverter6);
        org.apache.commons.cli.Option.Builder builder8 = builder2.converter(fileConverter6);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str10 = deprecatedAttributes9.getDescription();
        boolean boolean11 = deprecatedAttributes9.isForRemoval();
        java.lang.String str12 = deprecatedAttributes9.getDescription();
        java.lang.String str13 = deprecatedAttributes9.getDescription();
        java.lang.String str14 = deprecatedAttributes9.getDescription();
        java.lang.String str15 = deprecatedAttributes9.getSince();
        org.apache.commons.cli.Option.Builder builder16 = builder2.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes17 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str18 = deprecatedAttributes17.getDescription();
        boolean boolean19 = deprecatedAttributes17.isForRemoval();
        java.lang.String str20 = deprecatedAttributes17.getDescription();
        java.lang.String str21 = deprecatedAttributes17.getDescription();
        java.lang.String str22 = deprecatedAttributes17.getDescription();
        org.apache.commons.cli.Option.Builder builder23 = builder2.deprecated(deprecatedAttributes17);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option24 = builder23.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(fileConverter6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(deprecatedAttributes9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(deprecatedAttributes17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNotNull(builder23);
    }

    @Test
    public void test0163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0163");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        java.lang.String str15 = option8.getValue("Option 'null''Deprecated': Deprecated");
        java.lang.String str17 = option8.getValue((int) (short) 10);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str15, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test0164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0164");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        boolean boolean30 = option8.isDeprecated();
        boolean boolean31 = option8.hasLongOpt();
        boolean boolean32 = option8.isDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test0165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0165");
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter0 = org.apache.commons.cli.Converter.FILE;
        java.io.File file2 = fileConverter0.apply("Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(fileConverter0);
        org.junit.Assert.assertNotNull(file2);
        org.junit.Assert.assertNull("file2.getParent() == null", file2.getParent());
        org.junit.Assert.assertEquals(file2.toString(), "Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0166");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder4 = builder3.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter6 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder7 = builder4.converter(fileConverter6);
        org.apache.commons.cli.Option.Builder builder8 = builder2.converter(fileConverter6);
        java.io.File file10 = fileConverter6.apply("");
        java.io.File file12 = fileConverter6.apply("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(fileConverter6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(file10);
        org.junit.Assert.assertNull("file10.getParent() == null", file10.getParent());
        org.junit.Assert.assertEquals(file10.toString(), "");
        org.junit.Assert.assertNotNull(file12);
        org.junit.Assert.assertNull("file12.getParent() == null", file12.getParent());
        org.junit.Assert.assertEquals(file12.toString(), "");
    }

    @Test
    public void test0167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0167");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("", false, "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0168");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        java.lang.String str15 = option8.getValue("Option 'null''Deprecated': Deprecated");
        boolean boolean16 = option8.acceptsArg();
        option8.setArgs((int) ' ');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str15, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test0169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0169");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("Option 'null''': Deprecated", true, "Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0170");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option5 = builder4.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0171");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder4.setDescription("Option 'null''': Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder12 = builder10.setSince("hi!");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0172");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        java.lang.String str13 = option8.toString();
        option8.processValue("hi!");
        boolean boolean16 = option8.hasArgs();
        option8.processValue("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test0173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0173");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.toString();
        option8.setRequired(true);
        java.util.List<java.lang.String> strList16 = option8.getValuesList();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(strList16);
    }

    @Test
    public void test0174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0174");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setOptionalArg(true);
        java.lang.Object obj11 = option8.clone();
        java.lang.String str12 = option8.getArgName();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(wildcardConverter13);
    }

    @Test
    public void test0175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0175");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("Option 'null''': Deprecated", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0176");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        boolean boolean13 = option8.hasLongOpt();
        option8.setValueSeparator('\000');
        boolean boolean16 = option8.acceptsArg();
        boolean boolean17 = option8.hasLongOpt();
        option8.setDescription("hi!");
        option8.setRequired(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test0177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0177");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", "", true, "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0178");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        int int15 = option8.getArgs();
        boolean boolean16 = option8.acceptsArg();
        java.lang.String str17 = option8.getLongOpt();
        java.lang.String str18 = option8.getOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test0179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0179");
        org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("Deprecated");
        org.apache.commons.cli.Option.Builder builder2 = builder1.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder4 = builder2.option("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
    }

    @Test
    public void test0180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0180");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0181");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.toString();
        option8.setRequired(true);
        java.lang.String str17 = option8.getValue((int) 'a');
        boolean boolean18 = option8.isDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test0182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0182");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.since("");
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArg(true);
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder6.required();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option8 = builder6.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0183");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str1 = deprecatedAttributes0.getDescription();
        boolean boolean2 = deprecatedAttributes0.isForRemoval();
        java.lang.String str3 = deprecatedAttributes0.getDescription();
        java.lang.String str4 = deprecatedAttributes0.getDescription();
        java.lang.String str5 = deprecatedAttributes0.getSince();
        java.lang.String str6 = deprecatedAttributes0.toString();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Deprecated" + "'", str6, "Deprecated");
    }

    @Test
    public void test0184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0184");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("Option 'null''': Deprecated", "Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0185");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0186");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        option8.setOptionalArg(false);
        boolean boolean16 = option8.hasArgName();
        java.lang.String str17 = option8.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test0187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0187");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder7 = builder5.option("Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''Deprecated': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0188");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]", "", false, "Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0189");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder2 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
    }

    @Test
    public void test0190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0190");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        java.lang.String str13 = option8.toString();
        option8.processValue("hi!");
        boolean boolean16 = option8.hasArgs();
        boolean boolean17 = option8.hasValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test0191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0191");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setDescription("Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder0.setForRemoval(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0192");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        option8.setRequired(true);
        boolean boolean13 = option8.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test0193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0193");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str14 = option8.getKey();
        boolean boolean15 = option8.requiresArg();
        boolean boolean16 = option8.hasValueSeparator();
        java.lang.String str17 = option8.getValue();
        java.lang.String str18 = option8.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str18, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0194");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str1 = deprecatedAttributes0.getDescription();
        boolean boolean2 = deprecatedAttributes0.isForRemoval();
        java.lang.String str3 = deprecatedAttributes0.getDescription();
        java.lang.String str4 = deprecatedAttributes0.getDescription();
        java.lang.String str5 = deprecatedAttributes0.getDescription();
        java.lang.String str6 = deprecatedAttributes0.getSince();
        java.lang.Class<?> wildcardClass7 = deprecatedAttributes0.getClass();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0195");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder1.valueSeparator('\000');
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option6 = builder5.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0196");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.getValue();
        java.lang.String str15 = option8.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test0197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0197");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        option8.setOptionalArg(false);
        boolean boolean16 = option8.acceptsArg();
        option8.processValue("hi!");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test0198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0198");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Option 'null''Deprecated': Deprecated", "Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''Deprecated': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0199");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.toString();
        option8.setRequired(true);
        java.lang.String str17 = option8.getValue(100);
        option8.setRequired(false);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean21 = option8.addValue("Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test0200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0200");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        boolean boolean1 = deprecatedAttributes0.isForRemoval();
        java.lang.String str2 = deprecatedAttributes0.getSince();
        java.lang.String str3 = deprecatedAttributes0.toString();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Deprecated" + "'", str3, "Deprecated");
    }

    @Test
    public void test0201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0201");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        boolean boolean13 = option8.requiresArg();
        java.lang.String str14 = option8.toDeprecatedString();
        java.lang.String str15 = option8.toDeprecatedString();
        option8.setValueSeparator('a');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
    }

    @Test
    public void test0202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0202");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        option8.processValue("");
        boolean boolean15 = option8.hasArg();
        boolean boolean16 = option8.isRequired();
        java.lang.String str17 = option8.toString();
        int int18 = option8.getArgs();
        boolean boolean19 = option8.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str17, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 10 + "'", int18 == 10);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test0203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0203");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder0.setForRemoval(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0204");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder4 = builder0.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder6 = builder4.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder8 = builder4.optionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0205");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder0.setDescription("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = builder0.get();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder7 = builder0.setDescription("Option 'null''': Deprecated");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes8 = builder7.get();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(deprecatedAttributes5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(deprecatedAttributes8);
    }

    @Test
    public void test0206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0206");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        java.lang.String str30 = option20.getArgName();
        int int31 = option20.getArgs();
        boolean boolean32 = option20.hasLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 10 + "'", int31 == 10);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test0207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0207");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0208");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        boolean boolean6 = option4.hasLongOpt();
        boolean boolean7 = option4.isValuesEmpty();
        boolean boolean8 = option4.requiresArg();
        java.lang.Object obj9 = option4.clone();
        boolean boolean10 = option4.isValuesEmpty();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(obj9);
        org.junit.Assert.assertEquals(obj9.toString(), "[ Option Deprecated  ::  :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj9), "[ Option Deprecated  ::  :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj9), "[ Option Deprecated  ::  :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test0209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0209");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        java.lang.String str15 = option8.getValue("Option 'null''Deprecated': Deprecated");
        boolean boolean16 = option8.acceptsArg();
        char char17 = option8.getValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str15, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '\000' + "'", char17 == '\000');
    }

    @Test
    public void test0210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0210");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        boolean boolean14 = option8.isDeprecated();
        java.lang.String str15 = option8.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = option8.addValue("Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str15, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0211");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder10 = builder5.option("Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''Deprecated': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0212");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        boolean boolean15 = option8.hasArgName();
        java.lang.Object obj16 = option8.clone();
        java.lang.Object obj17 = option8.getType();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option8.getConverter();
        java.lang.String str20 = option8.getValue((int) (short) 0);
        option8.setLongOpt("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertNull(str20);
    }

    @Test
    public void test0213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0213");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]", "Option 'null''Deprecated': Deprecated", true, "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0214");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        option8.setOptionalArg(false);
        boolean boolean16 = option8.hasArgName();
        option8.setRequired(false);
        java.lang.Class<?> wildcardClass19 = option8.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0215");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        boolean boolean13 = option8.requiresArg();
        java.lang.String str14 = option8.getLongOpt();
        java.lang.String str15 = option8.getSince();
        org.apache.commons.cli.Option.Builder builder16 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArgs();
        org.apache.commons.cli.Option.Builder builder18 = builder17.valueSeparator();
        org.apache.commons.cli.Option.Builder builder19 = builder18.hasArgs();
        org.apache.commons.cli.Option.Builder builder21 = builder18.required(true);
        org.apache.commons.cli.Option.Builder builder22 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder23 = builder22.hasArgs();
        org.apache.commons.cli.Option.Builder builder24 = builder23.valueSeparator();
        org.apache.commons.cli.Option.Builder builder25 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder26 = builder25.hasArgs();
        org.apache.commons.cli.Option.Builder builder27 = builder26.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter28 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder29 = builder26.converter(fileConverter28);
        org.apache.commons.cli.Option.Builder builder30 = builder24.converter(fileConverter28);
        org.apache.commons.cli.Option.Builder builder31 = builder18.converter(fileConverter28);
        option8.setConverter(fileConverter28);
        option8.setArgs((int) (byte) -1);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(fileConverter28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder31);
    }

    @Test
    public void test0216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0216");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str15 = option8.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        option8.setRequired(true);
        boolean boolean18 = option8.hasOptionalArg();
        java.lang.String str19 = option8.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str15, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test0217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0217");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        boolean boolean14 = option8.hasArgName();
        boolean boolean15 = option8.hasArg();
        option8.processValue("Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test0218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0218");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        java.lang.String str15 = option8.toDeprecatedString();
        option8.setDescription("hi!");
        java.lang.String str18 = option8.getLongOpt();
        java.lang.String str19 = option8.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]" + "'", str19, "[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]");
    }

    @Test
    public void test0219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0219");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        boolean boolean14 = option8.hasArgs();
        boolean boolean15 = option8.hasArgs();
        java.lang.String str16 = option8.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0220");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        java.lang.String str15 = option8.getValue("Option 'null''Deprecated': Deprecated");
        boolean boolean16 = option8.acceptsArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes17 = option8.getDeprecated();
        boolean boolean18 = deprecatedAttributes17.isForRemoval();
        java.lang.String str19 = deprecatedAttributes17.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str15, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
    }

    @Test
    public void test0221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0221");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        option8.setLongOpt("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String str16 = option8.getSince();
        java.lang.String str17 = option8.getValue();
        boolean boolean18 = option8.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test0222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0222");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        option8.clearValues();
        option8.setArgs(0);
        java.lang.String str18 = option8.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test0223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0223");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        java.lang.String str14 = deprecatedAttributes13.toString();
        java.lang.String str15 = deprecatedAttributes13.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Deprecated" + "'", str14, "Deprecated");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test0224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0224");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder4 = builder2.required();
        org.apache.commons.cli.Option.Builder builder6 = builder2.optionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test0225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0225");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]", true, "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0226");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str15 = option8.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        option8.clearValues();
        option8.setDescription("Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str15, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0227");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder0.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = builder0.get();
        java.lang.String str6 = deprecatedAttributes5.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(deprecatedAttributes5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
    }

    @Test
    public void test0228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0228");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str15 = option8.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String str17 = option8.getValue("hi!");
        java.util.List<java.lang.String> strList18 = option8.getValuesList();
        char char19 = option8.getValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str15, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertNotNull(strList18);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '\000' + "'", char19 == '\000');
    }

    @Test
    public void test0229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0229");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        boolean boolean30 = option8.isDeprecated();
        boolean boolean31 = option8.hasOptionalArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter32 = option8.getConverter();
        java.lang.String str34 = option8.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String str35 = option8.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(wildcardConverter32);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str34, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str35);
    }

    @Test
    public void test0230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0230");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder4 = builder0.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option6 = builder5.get();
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
    public void test0231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0231");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.toDeprecatedString();
        boolean boolean15 = option8.hasArgName();
        option8.setRequired(false);
        boolean boolean18 = option8.isDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test0232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0232");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str11 = option8.toDeprecatedString();
        char char12 = option8.getValueSeparator();
        option8.processValue("Deprecated");
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = builder17.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder20 = builder17.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("");
        org.apache.commons.cli.Option option23 = builder20.get();
        boolean boolean24 = option23.isDeprecated();
        option23.setArgs((int) '4');
        boolean boolean27 = option23.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter28 = option23.getConverter();
        boolean boolean29 = option23.hasArgName();
        boolean boolean30 = option23.hasArg();
        boolean boolean31 = option23.hasValueSeparator();
        boolean boolean32 = option8.equals((java.lang.Object) boolean31);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes33 = option8.getDeprecated();
        boolean boolean34 = option8.isRequired();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str11, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(wildcardConverter28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }

    @Test
    public void test0233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0233");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean15 = option8.addValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0234");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str12 = option8.getValue("Option 'null''Deprecated': Deprecated");
        java.lang.String str13 = option8.getValue();
        boolean boolean14 = option8.hasArgName();
        option8.setArgs((int) (short) 100);
        java.lang.Class<?> wildcardClass17 = option8.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str12, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test0235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0235");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setSince("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setForRemoval(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0236");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]", false, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0237");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder6 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0238");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.since("");
        org.apache.commons.cli.Option.Builder builder5 = builder3.numberOfArgs(100);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0239");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        java.lang.String str15 = option8.getValue("Option 'null''Deprecated': Deprecated");
        boolean boolean16 = option8.acceptsArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes17 = option8.getDeprecated();
        java.lang.String str18 = deprecatedAttributes17.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str15, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Deprecated" + "'", str18, "Deprecated");
    }

    @Test
    public void test0240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0240");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.toDeprecatedString();
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder16.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter18 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder19 = builder17.converter(fileConverter18);
        option8.setConverter(fileConverter18);
        java.lang.String str21 = option8.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(fileConverter18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNull(str21);
    }

    @Test
    public void test0241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0241");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        option8.processValue("");
        boolean boolean15 = option8.hasArg();
        option8.setValueSeparator('a');
        java.lang.String str18 = option8.getValue();
        java.lang.String str19 = option8.toString();
        java.lang.String str20 = option8.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str19, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str20);
    }

    @Test
    public void test0242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0242");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.since("");
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArg(true);
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter6 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder7 = builder5.converter(fileConverter6);
        org.apache.commons.cli.Option.Builder builder8 = builder5.valueSeparator();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder10 = builder5.option("Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(fileConverter6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0243");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.String str11 = option8.getLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option8.getDeprecated();
        boolean boolean13 = option8.hasLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test0244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0244");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.toDeprecatedString();
        java.lang.String str15 = option8.toDeprecatedString();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option8.getConverter();
        java.lang.String[] strArray17 = option8.getValues();
        boolean boolean18 = option8.isValuesEmpty();
        java.lang.Object obj19 = option8.clone();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(wildcardConverter16);
        org.junit.Assert.assertNull(strArray17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0245");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.since("hi!");
        org.apache.commons.cli.Option.Builder builder6 = builder4.since("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test0246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0246");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        option8.setOptionalArg(false);
        java.lang.String str16 = option8.getOpt();
        // The following exception was thrown during execution in test generation
        try {
            int int17 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0247");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        boolean boolean14 = option8.isDeprecated();
        java.lang.String str15 = option8.toString();
        java.lang.String str16 = option8.getLongOpt();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter17 = option8.getConverter();
        java.lang.String str18 = option8.getOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str15, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNotNull(wildcardConverter17);
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test0248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0248");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str11 = option8.toDeprecatedString();
        char char12 = option8.getValueSeparator();
        option8.processValue("Deprecated");
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = builder17.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder20 = builder17.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("");
        org.apache.commons.cli.Option option23 = builder20.get();
        boolean boolean24 = option23.isDeprecated();
        option23.setArgs((int) '4');
        boolean boolean27 = option23.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter28 = option23.getConverter();
        boolean boolean29 = option23.hasArgName();
        boolean boolean30 = option23.hasArg();
        boolean boolean31 = option23.hasValueSeparator();
        boolean boolean32 = option8.equals((java.lang.Object) boolean31);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes33 = option8.getDeprecated();
        java.lang.String str34 = deprecatedAttributes33.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str11, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(wildcardConverter28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "Deprecated" + "'", str34, "Deprecated");
    }

    @Test
    public void test0249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0249");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        boolean boolean15 = option8.hasArgName();
        java.lang.Object obj16 = option8.clone();
        java.lang.Object obj17 = option8.getType();
        boolean boolean18 = option8.hasLongOpt();
        java.lang.String str19 = option8.getValue();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test0250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0250");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter3 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder4 = builder1.converter(fileConverter3);
        org.apache.commons.cli.Option.Builder builder6 = builder4.longOpt("Option 'null''': Deprecated");
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs((int) '\000');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(fileConverter3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0251");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder0.setSince("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0252");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        java.lang.String str13 = option8.toString();
        option8.processValue("hi!");
        boolean boolean16 = option8.acceptsArg();
        java.util.List<java.lang.String> strList17 = option8.getValuesList();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(strList17);
    }

    @Test
    public void test0253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0253");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", false, "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0254");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str15 = option8.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        option8.setRequired(true);
        boolean boolean18 = option8.hasOptionalArg();
        option8.processValue("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str15, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test0255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0255");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        boolean boolean6 = option4.hasLongOpt();
        boolean boolean7 = option4.isValuesEmpty();
        boolean boolean8 = option4.requiresArg();
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArg();
        org.apache.commons.cli.Option.Builder builder13 = builder11.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder14 = builder11.deprecated();
        org.apache.commons.cli.Option.Builder builder16 = builder14.longOpt("");
        org.apache.commons.cli.Option option17 = builder14.get();
        boolean boolean18 = option17.isDeprecated();
        boolean boolean19 = option17.isRequired();
        java.lang.Object obj20 = option17.clone();
        org.apache.commons.cli.Option.Builder builder21 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder22 = builder21.hasArgs();
        org.apache.commons.cli.Option.Builder builder23 = builder22.hasArg();
        org.apache.commons.cli.Option.Builder builder25 = builder23.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder26 = builder23.deprecated();
        org.apache.commons.cli.Option.Builder builder28 = builder26.longOpt("");
        org.apache.commons.cli.Option option29 = builder26.get();
        boolean boolean30 = option29.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder31 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder33 = builder31.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder35 = builder33.setForRemoval(false);
        boolean boolean36 = option29.equals((java.lang.Object) builder35);
        boolean boolean37 = option29.hasLongOpt();
        boolean boolean38 = option17.equals((java.lang.Object) option29);
        // The following exception was thrown during execution in test generation
        try {
            option4.setType((java.lang.Object) boolean38);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class java.lang.Class (java.lang.Boolean and java.lang.Class are in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(obj20);
        org.junit.Assert.assertEquals(obj20.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj20), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj20), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(option29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
    }

    @Test
    public void test0256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0256");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder2.longOpt("");
        org.apache.commons.cli.Option.Builder builder6 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder7 = builder2.required();
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder11 = builder7.desc("Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test0257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0257");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "Option 'null''': Deprecated", false, "Deprecated");
    }

    @Test
    public void test0258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0258");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.toDeprecatedString();
        option8.setDescription("hi!");
        java.lang.Object obj17 = option8.getType();
        char char18 = option8.getValueSeparator();
        boolean boolean19 = option8.acceptsArg();
        boolean boolean20 = option8.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '\000' + "'", char18 == '\000');
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test0259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0259");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        option8.setOptionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test0260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0260");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        java.lang.String str15 = option8.getValue("Option 'null''Deprecated': Deprecated");
        boolean boolean16 = option8.acceptsArg();
        boolean boolean17 = option8.hasArgName();
        option8.setOptionalArg(true);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean21 = option8.addValue("Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str15, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test0261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0261");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("hi!", false, "Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0262");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        int int5 = option4.getArgs();
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder8.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder11 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("");
        org.apache.commons.cli.Option option14 = builder11.get();
        boolean boolean15 = option14.isDeprecated();
        option14.setArgName("Deprecated");
        boolean boolean18 = option4.equals((java.lang.Object) option14);
        java.lang.Class<?> wildcardClass19 = option14.getClass();
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0263");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder4 = builder2.required();
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option6 = builder4.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0264");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        java.lang.String str13 = option8.getDescription();
        option8.processValue("Option 'null''': Deprecated");
        java.lang.Object obj16 = option8.clone();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = option8.getValue((-2));
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index -2 out of bounds for length 1");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0265");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        option8.setRequired(false);
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = builder17.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder20 = builder17.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("");
        org.apache.commons.cli.Option option23 = builder20.get();
        boolean boolean24 = option23.isDeprecated();
        option23.setArgName("Deprecated");
        boolean boolean27 = option23.hasLongOpt();
        java.lang.String str28 = option23.getSince();
        java.lang.String str29 = option23.getKey();
        boolean boolean30 = option23.requiresArg();
        boolean boolean31 = option23.hasValueSeparator();
        java.util.List<java.lang.String> strList32 = option23.getValuesList();
        boolean boolean33 = option8.equals((java.lang.Object) option23);
        java.lang.String str34 = option8.getArgName();
        boolean boolean35 = option8.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(strList32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "Deprecated" + "'", str34, "Deprecated");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
    }

    @Test
    public void test0266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0266");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        option8.setOptionalArg(false);
        boolean boolean16 = option8.acceptsArg();
        // The following exception was thrown during execution in test generation
        try {
            int int17 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test0267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0267");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        java.lang.String str14 = option8.getOpt();
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = builder17.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder20 = builder17.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("");
        org.apache.commons.cli.Option option23 = builder20.get();
        boolean boolean24 = option23.isDeprecated();
        option23.setArgName("Deprecated");
        char char27 = option23.getValueSeparator();
        java.lang.String str28 = option23.getLongOpt();
        java.lang.String str29 = option23.getKey();
        boolean boolean30 = option23.hasArg();
        // The following exception was thrown during execution in test generation
        try {
            option8.setType((java.lang.Object) boolean30);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class java.lang.Class (java.lang.Boolean and java.lang.Class are in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + char27 + "' != '" + '\000' + "'", char27 == '\000');
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test0268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0268");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder4 = builder0.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder6.desc("Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0269");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0270");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str12 = option8.getValue("Option 'null''Deprecated': Deprecated");
        option8.setRequired(true);
        boolean boolean15 = option8.requiresArg();
        java.lang.String str16 = option8.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str12, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0271");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0272");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder4 = builder0.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArgs();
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
    public void test0273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0273");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str11 = option8.toDeprecatedString();
        option8.setRequired(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str11, "Option 'null''Deprecated': Deprecated");
    }

    @Test
    public void test0274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0274");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder2.longOpt("");
        org.apache.commons.cli.Option.Builder builder6 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder7 = builder2.required();
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder11 = builder7.since("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test0275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0275");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        boolean boolean13 = option8.requiresArg();
        option8.setDescription("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String str16 = option8.getDescription();
        java.lang.String str18 = option8.getValue((int) (byte) 0);
        java.lang.String str19 = option8.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str16, "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test0276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0276");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.since("hi!");
        org.apache.commons.cli.Option.Builder builder5 = builder2.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder2.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test0277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0277");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(true);
        org.apache.commons.cli.Option.Builder builder6 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs(10);
        org.apache.commons.cli.Option.Builder builder10 = builder8.hasArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0278");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        boolean boolean13 = option8.hasArgName();
        boolean boolean14 = option8.requiresArg();
        option8.setRequired(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test0279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0279");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        java.lang.Object obj10 = option8.clone();
        java.lang.String str11 = option8.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj10);
        org.junit.Assert.assertEquals(obj10.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj10), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj10), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test0280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0280");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        option8.setOptionalArg(false);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes16 = option8.getDeprecated();
        java.lang.String str17 = option8.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertNotNull(deprecatedAttributes16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str17, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0281");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0282");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder8.setSince("Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0283");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0284");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        boolean boolean1 = deprecatedAttributes0.isForRemoval();
        java.lang.String str2 = deprecatedAttributes0.getSince();
        boolean boolean3 = deprecatedAttributes0.isForRemoval();
        boolean boolean4 = deprecatedAttributes0.isForRemoval();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0285");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]", true, "Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0286");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        boolean boolean13 = option8.hasArgName();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter14 = option8.getConverter();
        option8.setRequired(true);
        option8.setLongOpt("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(wildcardConverter14);
    }

    @Test
    public void test0287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0287");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder2 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(true);
        org.apache.commons.cli.Option.Builder builder8 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder9.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder13 = builder12.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter14 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder15 = builder12.converter(fileConverter14);
        org.apache.commons.cli.Option.Builder builder16 = builder10.converter(fileConverter14);
        org.apache.commons.cli.Option.Builder builder17 = builder4.converter(fileConverter14);
        org.apache.commons.cli.Option.Builder builder18 = builder0.converter(fileConverter14);
        org.apache.commons.cli.Option.Builder builder19 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder21 = builder0.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder23 = builder21.desc("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(fileConverter14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
    }

    @Test
    public void test0288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0288");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str14 = option8.getKey();
        boolean boolean15 = option8.requiresArg();
        org.apache.commons.cli.Option.Builder builder16 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArgs();
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArg();
        org.apache.commons.cli.Option.Builder builder20 = builder18.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder21 = builder18.deprecated();
        org.apache.commons.cli.Option.Builder builder23 = builder21.longOpt("");
        org.apache.commons.cli.Option option24 = builder21.get();
        boolean boolean25 = option24.isDeprecated();
        option24.setArgs((int) '4');
        boolean boolean28 = option24.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter29 = option24.getConverter();
        boolean boolean30 = option24.hasArgName();
        option24.setDescription("");
        org.apache.commons.cli.Option.Builder builder33 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder34 = builder33.hasArgs();
        org.apache.commons.cli.Option.Builder builder35 = builder34.hasArg();
        org.apache.commons.cli.Option.Builder builder37 = builder35.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder38 = builder35.deprecated();
        org.apache.commons.cli.Option.Builder builder40 = builder38.longOpt("");
        org.apache.commons.cli.Option option41 = builder38.get();
        boolean boolean42 = option41.isDeprecated();
        option41.setArgName("Deprecated");
        boolean boolean45 = option41.hasLongOpt();
        option41.setLongOpt("hi!");
        org.apache.commons.cli.Option.Builder builder48 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder49 = builder48.hasArgs();
        org.apache.commons.cli.Option.Builder builder50 = builder49.valueSeparator();
        org.apache.commons.cli.Option.Builder builder51 = builder50.hasArgs();
        org.apache.commons.cli.Option.Builder builder53 = builder50.required(true);
        org.apache.commons.cli.Option.Builder builder54 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder55 = builder54.hasArgs();
        org.apache.commons.cli.Option.Builder builder56 = builder55.valueSeparator();
        org.apache.commons.cli.Option.Builder builder57 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder58 = builder57.hasArgs();
        org.apache.commons.cli.Option.Builder builder59 = builder58.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter60 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder61 = builder58.converter(fileConverter60);
        org.apache.commons.cli.Option.Builder builder62 = builder56.converter(fileConverter60);
        org.apache.commons.cli.Option.Builder builder63 = builder50.converter(fileConverter60);
        option41.setConverter(fileConverter60);
        java.io.File file66 = fileConverter60.apply("Option 'null''': Deprecated");
        option24.setConverter(fileConverter60);
        option8.setConverter(fileConverter60);
        boolean boolean69 = option8.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(option24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(wildcardConverter29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(option41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertNotNull(builder53);
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(builder56);
        org.junit.Assert.assertNotNull(builder57);
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertNotNull(builder59);
        org.junit.Assert.assertNotNull(fileConverter60);
        org.junit.Assert.assertNotNull(builder61);
        org.junit.Assert.assertNotNull(builder62);
        org.junit.Assert.assertNotNull(builder63);
        org.junit.Assert.assertNotNull(file66);
        org.junit.Assert.assertNull("file66.getParent() == null", file66.getParent());
        org.junit.Assert.assertEquals(file66.toString(), "Option 'null''': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
    }

    @Test
    public void test0289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0289");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0290");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]", "Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0291");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str11 = option8.toDeprecatedString();
        char char12 = option8.getValueSeparator();
        option8.processValue("Deprecated");
        int int15 = option8.getArgs();
        boolean boolean16 = option8.isDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str11, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10 + "'", int15 == 10);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test0292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0292");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str15 = option8.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String[] strArray16 = option8.getValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str15, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(strArray16);
    }

    @Test
    public void test0293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0293");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder3 = builder2.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
    }

    @Test
    public void test0294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0294");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.since("");
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArg(true);
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("Option 'null''Deprecated': Deprecated");
        org.apache.commons.cli.Option.Builder builder10 = builder8.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder12 = builder8.valueSeparator('4');
        org.apache.commons.cli.DeprecatedAttributes.Builder builder13 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder15 = builder13.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder17 = builder15.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder19 = builder17.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder21 = builder17.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes22 = builder17.get();
        org.apache.commons.cli.Option.Builder builder23 = builder8.deprecated(deprecatedAttributes22);
        org.apache.commons.cli.Option.Builder builder25 = builder8.required(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(deprecatedAttributes22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
    }

    @Test
    public void test0295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0295");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Option.Builder builder7 = builder4.longOpt("Deprecated");
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0296");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        boolean boolean13 = option8.hasArgName();
        boolean boolean14 = option8.isValuesEmpty();
        java.lang.String str15 = option8.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
    }

    @Test
    public void test0297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0297");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0298");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        boolean boolean14 = option8.hasArgs();
        java.lang.Object obj15 = option8.clone();
        java.lang.String str16 = option8.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0299");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.getValue();
        java.lang.Object obj15 = option8.clone();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0300");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder2 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder3 = builder0.required();
        org.apache.commons.cli.Option.Builder builder5 = builder0.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0301");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        option20.setArgs(52);
        java.lang.Object obj32 = option20.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(obj32);
        org.junit.Assert.assertEquals(obj32.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj32), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj32), "class java.lang.String");
    }

    @Test
    public void test0302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0302");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        option8.setOptionalArg(false);
        java.util.List<java.lang.String> strList16 = option8.getValuesList();
        option8.setDescription("hi!");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes19 = option8.getDeprecated();
        boolean boolean20 = deprecatedAttributes19.isForRemoval();
        java.lang.String str21 = deprecatedAttributes19.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertNotNull(strList16);
        org.junit.Assert.assertNotNull(deprecatedAttributes19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
    }

    @Test
    public void test0303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0303");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder2.longOpt("");
        org.apache.commons.cli.Option.Builder builder6 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder7 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder7.argName("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0304");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        boolean boolean13 = option8.hasLongOpt();
        option8.setValueSeparator('\000');
        boolean boolean16 = option8.acceptsArg();
        org.apache.commons.cli.Option.Builder builder17 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder19 = builder18.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter20 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder21 = builder19.converter(fileConverter20);
        option8.setConverter(fileConverter20);
        java.lang.String str23 = option8.getValue();
        boolean boolean24 = option8.acceptsArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(fileConverter20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test0305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0305");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder0.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder0.setSince("Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder6.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = builder8.get();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(deprecatedAttributes9);
    }

    @Test
    public void test0306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0306");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        boolean boolean13 = option8.hasArgName();
        boolean boolean14 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter15 = option8.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(wildcardConverter15);
    }

    @Test
    public void test0307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0307");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.getValue();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter15 = option8.getConverter();
        java.lang.String str16 = option8.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(wildcardConverter15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test0308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0308");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        boolean boolean15 = option8.hasArgName();
        option8.processValue("Deprecated");
        option8.setValueSeparator('#');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0309");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("", true, "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0310");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        option8.clearValues();
        option8.setOptionalArg(false);
        boolean boolean17 = option8.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test0311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0311");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder4 = builder2.required(false);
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
    public void test0312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0312");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Option.Builder builder7 = builder4.longOpt("Deprecated");
        org.apache.commons.cli.Option.Builder builder8 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder9.valueSeparator();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("");
        org.apache.commons.cli.Option.Builder builder15 = builder11.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder16 = builder11.required();
        org.apache.commons.cli.Option.Builder builder18 = builder16.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder20 = builder18.longOpt("hi!");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes21 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str22 = deprecatedAttributes21.getDescription();
        boolean boolean23 = deprecatedAttributes21.isForRemoval();
        org.apache.commons.cli.Option.Builder builder24 = builder20.deprecated(deprecatedAttributes21);
        org.apache.commons.cli.Option.Builder builder25 = builder8.deprecated(deprecatedAttributes21);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(deprecatedAttributes21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
    }

    @Test
    public void test0313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0313");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.acceptsArg();
        java.lang.String str11 = option8.getDescription();
        option8.setDescription("");
        boolean boolean15 = option8.equals((java.lang.Object) (short) -1);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0314");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        int int15 = option8.getArgs();
        boolean boolean16 = option8.acceptsArg();
        option8.setLongOpt("");
        java.lang.Object obj19 = option8.getType();
        java.lang.Object obj20 = option8.getType();
        boolean boolean21 = option8.hasValueSeparator();
        java.lang.String str22 = option8.getValue();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "class java.lang.String");
        org.junit.Assert.assertNotNull(obj20);
        org.junit.Assert.assertEquals(obj20.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj20), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj20), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNull(str22);
    }

    @Test
    public void test0315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0315");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", false, "[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0316");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        java.lang.String str30 = option20.getArgName();
        java.lang.String str31 = option20.getOpt();
        char char32 = option20.getValueSeparator();
        option20.setArgs((int) (short) 100);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '\000' + "'", char32 == '\000');
    }

    @Test
    public void test0317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0317");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        option8.setRequired(false);
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = builder17.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder20 = builder17.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("");
        org.apache.commons.cli.Option option23 = builder20.get();
        boolean boolean24 = option23.isDeprecated();
        option23.setArgName("Deprecated");
        boolean boolean27 = option23.hasLongOpt();
        java.lang.String str28 = option23.getSince();
        java.lang.String str29 = option23.getKey();
        boolean boolean30 = option23.requiresArg();
        boolean boolean31 = option23.hasValueSeparator();
        java.util.List<java.lang.String> strList32 = option23.getValuesList();
        boolean boolean33 = option8.equals((java.lang.Object) option23);
        java.lang.String str34 = option23.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(strList32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str34, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0318");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        boolean boolean15 = option8.hasArgName();
        java.lang.Object obj16 = option8.clone();
        java.lang.String str17 = option8.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
    }

    @Test
    public void test0319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0319");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        java.lang.String str15 = option8.getValue("Option 'null''Deprecated': Deprecated");
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option8.getConverter();
        option8.setValueSeparator('4');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str15, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNotNull(wildcardConverter16);
    }

    @Test
    public void test0320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0320");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        boolean boolean13 = option8.requiresArg();
        java.lang.String str14 = option8.toDeprecatedString();
        java.lang.String str15 = option8.toDeprecatedString();
        java.lang.String str16 = option8.toString();
        java.lang.String str18 = option8.getValue((int) (short) 0);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str16, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test0321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0321");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        int int15 = option8.getArgs();
        boolean boolean16 = option8.acceptsArg();
        option8.setLongOpt("");
        java.lang.Object obj19 = option8.getType();
        java.lang.Object obj20 = option8.getType();
        boolean boolean21 = option8.hasValueSeparator();
        boolean boolean22 = option8.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "class java.lang.String");
        org.junit.Assert.assertNotNull(obj20);
        org.junit.Assert.assertEquals(obj20.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj20), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj20), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test0322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0322");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.toDeprecatedString();
        java.lang.String str15 = option8.toDeprecatedString();
        option8.clearValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
    }

    @Test
    public void test0323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0323");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        option8.setOptionalArg(false);
        boolean boolean16 = option8.hasArgName();
        option8.clearValues();
        boolean boolean18 = option8.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test0324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0324");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder4 = builder0.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder6.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder6.desc("Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0325");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("Option 'null''Deprecated': Deprecated", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''Deprecated': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0326");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str12 = option8.getValue("Option 'null''Deprecated': Deprecated");
        java.lang.String str13 = option8.toString();
        java.lang.String str14 = option8.getOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes15 = option8.getDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str12, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(deprecatedAttributes15);
    }

    @Test
    public void test0327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0327");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder4 = builder0.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder4.required(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0328");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        option4.setOptionalArg(true);
        boolean boolean7 = option4.hasArgs();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0329");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        boolean boolean13 = option8.hasLongOpt();
        java.lang.String[] strArray14 = option8.getValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(strArray14);
    }

    @Test
    public void test0330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0330");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.since("");
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArg(true);
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("Option 'null''Deprecated': Deprecated");
        org.apache.commons.cli.Option.Builder builder10 = builder8.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder12 = builder8.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder14 = builder12.valueSeparator('\000');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test0331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0331");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        java.lang.String str13 = option8.toString();
        option8.processValue("hi!");
        boolean boolean16 = option8.acceptsArg();
        org.apache.commons.cli.Option.Builder builder17 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder18 = builder17.valueSeparator();
        org.apache.commons.cli.Option.Builder builder19 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder19.hasArgs();
        org.apache.commons.cli.Option.Builder builder21 = builder20.valueSeparator();
        org.apache.commons.cli.Option.Builder builder22 = builder21.hasArgs();
        org.apache.commons.cli.Option.Builder builder24 = builder21.required(true);
        org.apache.commons.cli.Option.Builder builder25 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder26 = builder25.hasArgs();
        org.apache.commons.cli.Option.Builder builder27 = builder26.valueSeparator();
        org.apache.commons.cli.Option.Builder builder28 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder29 = builder28.hasArgs();
        org.apache.commons.cli.Option.Builder builder30 = builder29.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter31 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder32 = builder29.converter(fileConverter31);
        org.apache.commons.cli.Option.Builder builder33 = builder27.converter(fileConverter31);
        org.apache.commons.cli.Option.Builder builder34 = builder21.converter(fileConverter31);
        org.apache.commons.cli.Option.Builder builder35 = builder17.converter(fileConverter31);
        option8.setConverter(fileConverter31);
        // The following exception was thrown during execution in test generation
        try {
            int int37 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(fileConverter31);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder35);
    }

    @Test
    public void test0332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0332");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str1 = deprecatedAttributes0.getDescription();
        boolean boolean2 = deprecatedAttributes0.isForRemoval();
        java.lang.String str3 = deprecatedAttributes0.getDescription();
        java.lang.String str4 = deprecatedAttributes0.getSince();
        boolean boolean5 = deprecatedAttributes0.isForRemoval();
        java.lang.String str6 = deprecatedAttributes0.toString();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Deprecated" + "'", str6, "Deprecated");
    }

    @Test
    public void test0333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0333");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str12 = option8.getValue("Option 'null''Deprecated': Deprecated");
        option8.setRequired(true);
        boolean boolean15 = option8.requiresArg();
        option8.setLongOpt("Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str12, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test0334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0334");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str14 = option8.getKey();
        boolean boolean15 = option8.requiresArg();
        boolean boolean16 = option8.isRequired();
        option8.setArgs((int) (byte) 10);
        boolean boolean19 = option8.acceptsArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test0335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0335");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]", true, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0336");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        java.lang.String str13 = option8.getDescription();
        option8.processValue("Option 'null''': Deprecated");
        option8.setValueSeparator('a');
        java.lang.Object obj18 = option8.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(obj18);
        org.junit.Assert.assertEquals(obj18.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj18), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj18), "class java.lang.String");
    }

    @Test
    public void test0337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0337");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        option8.setArgName("Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test0338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0338");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str11 = option8.toDeprecatedString();
        java.lang.Object obj12 = option8.clone();
        boolean boolean13 = option8.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str11, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test0339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0339");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder6 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder8 = builder6.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder8.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0340");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        java.lang.String str15 = option8.toDeprecatedString();
        java.lang.String str16 = option8.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0341");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        java.lang.String str13 = option8.toString();
        option8.setOptionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0342");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setSince("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder8.setSince("Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder12 = builder10.setForRemoval(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0343");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        boolean boolean13 = option8.requiresArg();
        java.lang.String str14 = option8.getLongOpt();
        option8.setArgs((int) (byte) 100);
        java.lang.String str17 = option8.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test0344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0344");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        boolean boolean30 = option8.isDeprecated();
        org.apache.commons.cli.Option.Builder builder31 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder32 = builder31.hasArgs();
        org.apache.commons.cli.Option.Builder builder33 = builder32.hasArg();
        org.apache.commons.cli.Option.Builder builder35 = builder33.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder36 = builder33.deprecated();
        org.apache.commons.cli.Option.Builder builder38 = builder36.longOpt("");
        org.apache.commons.cli.Option option39 = builder36.get();
        boolean boolean40 = option39.isDeprecated();
        option39.setArgName("Deprecated");
        boolean boolean43 = option39.hasLongOpt();
        java.lang.String str44 = option39.getSince();
        option39.setLongOpt("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String str47 = option39.getSince();
        java.lang.String str48 = option39.getValue();
        java.lang.String str50 = option39.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        // The following exception was thrown during execution in test generation
        try {
            option8.setType((java.lang.Object) option39);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option cannot be cast to class java.lang.Class (org.apache.commons.cli.Option is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(option39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNull(str44);
        org.junit.Assert.assertNull(str47);
        org.junit.Assert.assertNull(str48);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str50, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0345");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder6 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder7 = builder6.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0346");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder0.setDescription("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = builder4.get();
        boolean boolean6 = deprecatedAttributes5.isForRemoval();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(deprecatedAttributes5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0347");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder8.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder11 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("");
        org.apache.commons.cli.Option option14 = builder11.get();
        boolean boolean15 = option14.isDeprecated();
        option14.setArgName("Deprecated");
        char char18 = option14.getValueSeparator();
        java.lang.String str19 = option14.getLongOpt();
        java.lang.String str20 = option14.toDeprecatedString();
        org.apache.commons.cli.Option.Builder builder21 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder22 = builder21.hasArgs();
        org.apache.commons.cli.Option.Builder builder23 = builder22.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter24 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder25 = builder23.converter(fileConverter24);
        option14.setConverter(fileConverter24);
        java.io.File file28 = fileConverter24.apply("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder29 = builder5.converter(fileConverter24);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '\000' + "'", char18 == '\000');
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "Option 'null''': Deprecated" + "'", str20, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(fileConverter24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(file28);
        org.junit.Assert.assertNull("file28.getParent() == null", file28.getParent());
        org.junit.Assert.assertEquals(file28.toString(), "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder29);
    }

    @Test
    public void test0348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0348");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.String str11 = option8.getLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option8.getDeprecated();
        java.lang.String[] strArray13 = option8.getValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertNull(strArray13);
    }

    @Test
    public void test0349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0349");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setOptionalArg(true);
        boolean boolean11 = option8.acceptsArg();
        option8.setValueSeparator('4');
        option8.setValueSeparator('a');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test0350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0350");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder12 = builder10.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder14 = builder12.setForRemoval(false);
        boolean boolean15 = option8.equals((java.lang.Object) builder14);
        java.lang.String str16 = option8.getValue();
        java.lang.String str17 = option8.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test0351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0351");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("hi!", "Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0352");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        java.lang.String str15 = option8.getValue("Option 'null''Deprecated': Deprecated");
        boolean boolean16 = option8.acceptsArg();
        java.util.List<java.lang.String> strList17 = option8.getValuesList();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str15, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(strList17);
    }

    @Test
    public void test0353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0353");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        option8.clearValues();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes15 = option8.getDeprecated();
        java.lang.String str16 = deprecatedAttributes15.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertNotNull(deprecatedAttributes15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test0354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0354");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0355");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        java.lang.String str30 = option20.getArgName();
        char char31 = option20.getValueSeparator();
        java.lang.String str32 = option20.getArgName();
        java.lang.String str33 = option20.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertTrue("'" + char31 + "' != '" + '\000' + "'", char31 == '\000');
        org.junit.Assert.assertNull(str32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Option 'null''': Deprecated" + "'", str33, "Option 'null''': Deprecated");
    }

    @Test
    public void test0356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0356");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Option.Builder builder7 = builder4.longOpt("Deprecated");
        org.apache.commons.cli.Option.Builder builder9 = builder4.since("Option 'null''': Deprecated");
        org.apache.commons.cli.Option.Builder builder11 = builder4.since("hi!");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test0357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0357");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        boolean boolean30 = option8.isDeprecated();
        boolean boolean31 = option8.hasLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes32 = option8.getDeprecated();
        boolean boolean33 = option8.hasArgName();
        java.lang.Object obj34 = option8.clone();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(obj34);
        org.junit.Assert.assertEquals(obj34.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj34), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj34), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0358");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        boolean boolean13 = option8.requiresArg();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean15 = option8.addValue("Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test0359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0359");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        option8.processValue("");
        boolean boolean15 = option8.hasArg();
        boolean boolean16 = option8.isRequired();
        java.lang.String str17 = option8.toString();
        int int18 = option8.getArgs();
        option8.setRequired(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str17, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 10 + "'", int18 == 10);
    }

    @Test
    public void test0360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0360");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder2.numberOfArgs((int) '\000');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0361");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        char char30 = option8.getValueSeparator();
        boolean boolean31 = option8.hasArg();
        option8.setValueSeparator('\000');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '\000' + "'", char30 == '\000');
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
    }

    @Test
    public void test0362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0362");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "", false, "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0363");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        java.lang.String str13 = option8.toString();
        option8.processValue("hi!");
        boolean boolean16 = option8.acceptsArg();
        boolean boolean17 = option8.isValuesEmpty();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test0364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0364");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("Option 'null''': Deprecated", "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0365");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.acceptsArg();
        java.lang.String str11 = option8.getDescription();
        java.lang.String str12 = option8.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test0366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0366");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        boolean boolean15 = option8.hasArgName();
        java.lang.Object obj16 = option8.clone();
        java.lang.Object obj17 = option8.getType();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option8.getConverter();
        java.lang.String str20 = option8.getValue((int) (short) 0);
        option8.processValue("Option 'null''Deprecated': Deprecated");
        java.lang.String str23 = option8.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
    }

    @Test
    public void test0367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0367");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        java.lang.String str13 = option8.getDescription();
        option8.setValueSeparator('a');
        java.lang.String str17 = option8.getValue(100);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test0368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0368");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        java.lang.String str13 = option8.toString();
        option8.processValue("hi!");
        boolean boolean16 = option8.acceptsArg();
        org.apache.commons.cli.Option.Builder builder17 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder18 = builder17.valueSeparator();
        org.apache.commons.cli.Option.Builder builder19 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder19.hasArgs();
        org.apache.commons.cli.Option.Builder builder21 = builder20.valueSeparator();
        org.apache.commons.cli.Option.Builder builder22 = builder21.hasArgs();
        org.apache.commons.cli.Option.Builder builder24 = builder21.required(true);
        org.apache.commons.cli.Option.Builder builder25 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder26 = builder25.hasArgs();
        org.apache.commons.cli.Option.Builder builder27 = builder26.valueSeparator();
        org.apache.commons.cli.Option.Builder builder28 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder29 = builder28.hasArgs();
        org.apache.commons.cli.Option.Builder builder30 = builder29.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter31 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder32 = builder29.converter(fileConverter31);
        org.apache.commons.cli.Option.Builder builder33 = builder27.converter(fileConverter31);
        org.apache.commons.cli.Option.Builder builder34 = builder21.converter(fileConverter31);
        org.apache.commons.cli.Option.Builder builder35 = builder17.converter(fileConverter31);
        option8.setConverter(fileConverter31);
        boolean boolean37 = option8.isValuesEmpty();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(fileConverter31);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
    }

    @Test
    public void test0369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0369");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder2 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder3 = builder0.required();
        org.apache.commons.cli.Option.Builder builder5 = builder3.optionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0370");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        boolean boolean6 = deprecatedAttributes5.isForRemoval();
        org.apache.commons.cli.Option.Builder builder7 = builder2.deprecated(deprecatedAttributes5);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder9 = builder7.option("Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(deprecatedAttributes5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0371");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        int int15 = option8.getArgs();
        boolean boolean16 = option8.acceptsArg();
        java.lang.String str17 = option8.getLongOpt();
        option8.setDescription("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        option8.setDescription("Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
    }

    @Test
    public void test0372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0372");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        option8.processValue("");
        boolean boolean15 = option8.hasArg();
        option8.setValueSeparator('a');
        java.lang.String str18 = option8.getValue();
        java.lang.String str19 = option8.getValue();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
    }

    @Test
    public void test0373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0373");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str14 = option8.getKey();
        boolean boolean15 = option8.requiresArg();
        boolean boolean16 = option8.hasValueSeparator();
        java.lang.String str18 = option8.getValue("[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]" + "'", str18, "[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]");
    }

    @Test
    public void test0374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0374");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.toDeprecatedString();
        java.lang.String str15 = option8.toDeprecatedString();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option8.getConverter();
        java.lang.Object obj17 = option8.getType();
        boolean boolean18 = option8.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(wildcardConverter16);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test0375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0375");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        java.lang.String str14 = deprecatedAttributes13.getDescription();
        java.lang.String str15 = deprecatedAttributes13.toString();
        boolean boolean16 = deprecatedAttributes13.isForRemoval();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Deprecated" + "'", str15, "Deprecated");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test0376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0376");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.since("hi!");
        org.apache.commons.cli.Option.Builder builder6 = builder4.desc("Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test0377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0377");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        int int15 = option8.getArgs();
        boolean boolean16 = option8.acceptsArg();
        option8.setLongOpt("");
        java.lang.Object obj19 = option8.getType();
        java.lang.Object obj20 = option8.getType();
        java.lang.Object obj21 = option8.clone();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "class java.lang.String");
        org.junit.Assert.assertNotNull(obj20);
        org.junit.Assert.assertEquals(obj20.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj20), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj20), "class java.lang.String");
        org.junit.Assert.assertNotNull(obj21);
        org.junit.Assert.assertEquals(obj21.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj21), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj21), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0378");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        option8.processValue("");
        boolean boolean15 = option8.hasArg();
        boolean boolean16 = option8.isRequired();
        java.lang.String str17 = option8.toString();
        int int18 = option8.getArgs();
        java.lang.Object obj19 = option8.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str17, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 10 + "'", int18 == 10);
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "class java.lang.String");
    }

    @Test
    public void test0379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0379");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Option 'null''Deprecated': Deprecated", "Deprecated", false, "Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''Deprecated': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0380");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        java.lang.String str6 = option4.getSince();
        java.lang.Object obj7 = option4.getType();
        boolean boolean8 = option4.hasValueSeparator();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(obj7);
        org.junit.Assert.assertEquals(obj7.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj7), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj7), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0381");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        int int5 = option4.getArgs();
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder8.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder11 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("");
        org.apache.commons.cli.Option option14 = builder11.get();
        boolean boolean15 = option14.isDeprecated();
        option14.setArgName("Deprecated");
        boolean boolean18 = option4.equals((java.lang.Object) option14);
        int int19 = option4.getId();
        boolean boolean20 = option4.hasArgs();
        java.lang.String str21 = option4.getOpt();
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 68 + "'", int19 == 68);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Deprecated" + "'", str21, "Deprecated");
    }

    @Test
    public void test0382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0382");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(false);
        org.apache.commons.cli.Option.Builder builder10 = builder5.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test0383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0383");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("hi!", "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0384");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        boolean boolean14 = option8.requiresArg();
        java.lang.String str15 = option8.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test0385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0385");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        java.lang.String[] strArray30 = option8.getValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNull(strArray30);
    }

    @Test
    public void test0386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0386");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        option20.setArgName("Deprecated");
        boolean boolean24 = option20.hasLongOpt();
        java.lang.String str25 = option20.getSince();
        java.lang.String str27 = option20.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder28 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder29 = builder28.hasArgs();
        org.apache.commons.cli.Option.Builder builder30 = builder29.hasArg();
        org.apache.commons.cli.Option.Builder builder32 = builder30.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder33 = builder30.deprecated();
        org.apache.commons.cli.Option.Builder builder35 = builder33.longOpt("");
        org.apache.commons.cli.Option option36 = builder33.get();
        boolean boolean37 = option36.isDeprecated();
        boolean boolean38 = option36.isRequired();
        java.lang.Object obj39 = option36.clone();
        org.apache.commons.cli.Option.Builder builder40 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder41 = builder40.hasArgs();
        org.apache.commons.cli.Option.Builder builder42 = builder41.hasArg();
        org.apache.commons.cli.Option.Builder builder44 = builder42.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder45 = builder42.deprecated();
        org.apache.commons.cli.Option.Builder builder47 = builder45.longOpt("");
        org.apache.commons.cli.Option option48 = builder45.get();
        boolean boolean49 = option48.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder50 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder52 = builder50.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder54 = builder52.setForRemoval(false);
        boolean boolean55 = option48.equals((java.lang.Object) builder54);
        boolean boolean56 = option48.hasLongOpt();
        boolean boolean57 = option36.equals((java.lang.Object) option48);
        boolean boolean58 = option36.isDeprecated();
        boolean boolean59 = option20.equals((java.lang.Object) boolean58);
        boolean boolean60 = option8.equals((java.lang.Object) boolean59);
        boolean boolean61 = option8.requiresArg();
        boolean boolean62 = option8.hasLongOpt();
        option8.processValue("Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str27, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(option36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(obj39);
        org.junit.Assert.assertEquals(obj39.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj39), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj39), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(option48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + true + "'", boolean62 == true);
    }

    @Test
    public void test0387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0387");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str11 = option8.toDeprecatedString();
        char char12 = option8.getValueSeparator();
        option8.processValue("Deprecated");
        int int15 = option8.getArgs();
        char char16 = option8.getValueSeparator();
        org.apache.commons.cli.Option.Builder builder17 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder19 = builder18.hasArg();
        org.apache.commons.cli.Option.Builder builder21 = builder19.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder22 = builder19.deprecated();
        org.apache.commons.cli.Option.Builder builder24 = builder22.longOpt("");
        org.apache.commons.cli.Option option25 = builder22.get();
        boolean boolean26 = option25.isDeprecated();
        option25.setArgs((int) '4');
        boolean boolean29 = option25.requiresArg();
        boolean boolean30 = option25.hasLongOpt();
        option25.setValueSeparator('\000');
        boolean boolean33 = option25.acceptsArg();
        java.lang.String str34 = option25.toDeprecatedString();
        boolean boolean35 = option25.hasOptionalArg();
        // The following exception was thrown during execution in test generation
        try {
            option8.setType((java.lang.Object) boolean35);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class java.lang.Class (java.lang.Boolean and java.lang.Class are in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str11, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10 + "'", int15 == 10);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '\000' + "'", char16 == '\000');
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(option25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "Option 'null''': Deprecated" + "'", str34, "Option 'null''': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test0388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0388");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        option8.setRequired(false);
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = builder17.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder20 = builder17.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("");
        org.apache.commons.cli.Option option23 = builder20.get();
        boolean boolean24 = option23.isDeprecated();
        option23.setArgName("Deprecated");
        boolean boolean27 = option23.hasLongOpt();
        java.lang.String str28 = option23.getSince();
        java.lang.String str29 = option23.getKey();
        boolean boolean30 = option23.requiresArg();
        boolean boolean31 = option23.hasValueSeparator();
        java.util.List<java.lang.String> strList32 = option23.getValuesList();
        boolean boolean33 = option8.equals((java.lang.Object) option23);
        option8.setRequired(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(strList32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test0389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0389");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str15 = option8.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        option8.clearValues();
        java.lang.String str17 = option8.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str15, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Deprecated" + "'", str17, "Deprecated");
    }

    @Test
    public void test0390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0390");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setSince("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder6.setSince("Option 'null''Deprecated': Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder8.setForRemoval(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0391");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        option8.processValue("");
        boolean boolean15 = option8.hasArg();
        boolean boolean16 = option8.isRequired();
        java.lang.String str17 = option8.toString();
        option8.setRequired(true);
        boolean boolean20 = option8.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str17, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test0392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0392");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        java.lang.String str6 = option4.getOpt();
        option4.setArgs(0);
        java.lang.String str9 = option4.getArgName();
        boolean boolean10 = option4.isRequired();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Deprecated" + "'", str6, "Deprecated");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test0393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0393");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        option8.clearValues();
        option8.setValueSeparator(' ');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
    }

    @Test
    public void test0394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0394");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = builder6.get();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder9 = builder6.setForRemoval(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(deprecatedAttributes7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0395");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", "[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]", true, "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0396");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder2 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(true);
        org.apache.commons.cli.Option.Builder builder8 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder9.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder13 = builder12.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter14 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder15 = builder12.converter(fileConverter14);
        org.apache.commons.cli.Option.Builder builder16 = builder10.converter(fileConverter14);
        org.apache.commons.cli.Option.Builder builder17 = builder4.converter(fileConverter14);
        org.apache.commons.cli.Option.Builder builder18 = builder0.converter(fileConverter14);
        org.apache.commons.cli.Option.Builder builder19 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder21 = builder0.numberOfArgs((int) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder23 = builder21.option("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(fileConverter14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
    }

    @Test
    public void test0397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0397");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        boolean boolean13 = option8.hasLongOpt();
        boolean boolean14 = option8.hasLongOpt();
        boolean boolean15 = option8.isRequired();
        option8.processValue("Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0398");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.toDeprecatedString();
        option8.setLongOpt("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes17 = option8.getDeprecated();
        java.lang.String str18 = deprecatedAttributes17.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(deprecatedAttributes17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test0399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0399");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        boolean boolean13 = option8.hasArgName();
        boolean boolean14 = option8.requiresArg();
        boolean boolean15 = option8.isRequired();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0400");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        java.lang.String str13 = option8.toString();
        option8.processValue("hi!");
        boolean boolean16 = option8.acceptsArg();
        org.apache.commons.cli.Option.Builder builder17 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder18 = builder17.valueSeparator();
        org.apache.commons.cli.Option.Builder builder19 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder19.hasArgs();
        org.apache.commons.cli.Option.Builder builder21 = builder20.valueSeparator();
        org.apache.commons.cli.Option.Builder builder22 = builder21.hasArgs();
        org.apache.commons.cli.Option.Builder builder24 = builder21.required(true);
        org.apache.commons.cli.Option.Builder builder25 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder26 = builder25.hasArgs();
        org.apache.commons.cli.Option.Builder builder27 = builder26.valueSeparator();
        org.apache.commons.cli.Option.Builder builder28 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder29 = builder28.hasArgs();
        org.apache.commons.cli.Option.Builder builder30 = builder29.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter31 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder32 = builder29.converter(fileConverter31);
        org.apache.commons.cli.Option.Builder builder33 = builder27.converter(fileConverter31);
        org.apache.commons.cli.Option.Builder builder34 = builder21.converter(fileConverter31);
        org.apache.commons.cli.Option.Builder builder35 = builder17.converter(fileConverter31);
        option8.setConverter(fileConverter31);
        boolean boolean37 = option8.isRequired();
        java.lang.String str38 = option8.getOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(fileConverter31);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNull(str38);
    }

    @Test
    public void test0401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0401");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        boolean boolean13 = option8.hasArgName();
        boolean boolean14 = option8.requiresArg();
        java.lang.String str15 = option8.getOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test0402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0402");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        option8.processValue("");
        boolean boolean15 = option8.hasArg();
        option8.setValueSeparator('a');
        java.lang.String str18 = option8.getValue();
        java.lang.String str19 = option8.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test0403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0403");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        option8.clearValues();
        java.lang.Object obj15 = option8.clone();
        java.lang.Object obj16 = option8.getType();
        java.lang.String str17 = option8.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "class java.lang.String");
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test0404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0404");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]", "[ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0405");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.String str11 = option8.getLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option8.getDeprecated();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        java.lang.String str14 = option8.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test0406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0406");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str12 = option8.getValue("Option 'null''Deprecated': Deprecated");
        java.lang.String str13 = option8.getValue();
        option8.processValue("hi!");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str12, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test0407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0407");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        option8.setOptionalArg(false);
        boolean boolean16 = option8.hasArgName();
        option8.processValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String str19 = option8.getOpt();
        java.lang.String str20 = option8.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str20, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0408");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.toString();
        option8.setRequired(true);
        java.lang.String str17 = option8.getValue((int) 'a');
        java.lang.String str18 = option8.getValue();
        java.lang.String str19 = option8.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
    }

    @Test
    public void test0409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0409");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        boolean boolean6 = option4.hasLongOpt();
        boolean boolean7 = option4.isValuesEmpty();
        java.lang.String str8 = option4.toDeprecatedString();
        org.apache.commons.cli.Option option13 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        int int14 = option13.getArgs();
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = builder17.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder20 = builder17.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("");
        org.apache.commons.cli.Option option23 = builder20.get();
        boolean boolean24 = option23.isDeprecated();
        option23.setArgName("Deprecated");
        boolean boolean27 = option13.equals((java.lang.Object) option23);
        boolean boolean28 = option4.equals((java.lang.Object) option23);
        org.apache.commons.cli.Option.Builder builder29 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder30 = builder29.hasArgs();
        org.apache.commons.cli.Option.Builder builder31 = builder30.hasArg();
        org.apache.commons.cli.Option.Builder builder33 = builder31.numberOfArgs((int) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            option23.setType((java.lang.Object) builder31);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option$Builder cannot be cast to class java.lang.Class (org.apache.commons.cli.Option$Builder is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
    }

    @Test
    public void test0410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0410");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = new org.apache.commons.cli.DeprecatedAttributes.Builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = builder4.get();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder7 = builder4.setSince("Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(deprecatedAttributes5);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0411");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder5.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder10 = builder8.desc("Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0412");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        int int5 = option4.getArgs();
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder8.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder11 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("");
        org.apache.commons.cli.Option option14 = builder11.get();
        boolean boolean15 = option14.isDeprecated();
        option14.setArgName("Deprecated");
        boolean boolean18 = option4.equals((java.lang.Object) option14);
        boolean boolean19 = option14.hasLongOpt();
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test0413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0413");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        boolean boolean13 = option8.requiresArg();
        java.lang.String str14 = option8.getLongOpt();
        char char15 = option8.getValueSeparator();
        boolean boolean16 = option8.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '\000' + "'", char15 == '\000');
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test0414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0414");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        option8.processValue("");
        boolean boolean15 = option8.hasArg();
        boolean boolean16 = option8.isRequired();
        java.lang.String str17 = option8.toString();
        option8.setRequired(true);
        org.apache.commons.cli.Converter<?, ?> wildcardConverter20 = option8.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str17, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(wildcardConverter20);
    }

    @Test
    public void test0415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0415");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        java.lang.String str15 = option8.getSince();
        java.lang.String str17 = option8.getValue(79);
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option8.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNotNull(wildcardConverter18);
    }

    @Test
    public void test0416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0416");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str15 = option8.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        option8.clearValues();
        java.lang.String str18 = option8.getValue("[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str15, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]" + "'", str18, "[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]");
    }

    @Test
    public void test0417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0417");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.since("");
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArg(true);
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("Option 'null''Deprecated': Deprecated");
        org.apache.commons.cli.Option.Builder builder9 = builder8.required();
        org.apache.commons.cli.Option.Builder builder10 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder8.longOpt("Option 'null''': Deprecated");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder14 = builder12.option("[ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0418");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str11 = option8.toDeprecatedString();
        option8.processValue("Option 'null''': Deprecated");
        option8.setDescription("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes16 = option8.getDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str11, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNotNull(deprecatedAttributes16);
    }

    @Test
    public void test0419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0419");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        option8.setLongOpt("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String str16 = option8.getSince();
        java.lang.String str17 = option8.getValue();
        boolean boolean18 = option8.isDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test0420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0420");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        boolean boolean13 = option8.hasArgName();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter14 = option8.getConverter();
        java.lang.Object obj15 = option8.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(wildcardConverter14);
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "class java.lang.String");
    }

    @Test
    public void test0421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0421");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test0422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0422");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        java.lang.String str14 = deprecatedAttributes13.getDescription();
        java.lang.String str15 = deprecatedAttributes13.toString();
        java.lang.String str16 = deprecatedAttributes13.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Deprecated" + "'", str15, "Deprecated");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test0423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0423");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder8.setForRemoval(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0424");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        java.lang.String str6 = option4.getValue();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test0425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0425");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        java.lang.String str13 = option8.toString();
        option8.processValue("hi!");
        // The following exception was thrown during execution in test generation
        try {
            int int16 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0426");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        boolean boolean1 = deprecatedAttributes0.isForRemoval();
        boolean boolean2 = deprecatedAttributes0.isForRemoval();
        boolean boolean3 = deprecatedAttributes0.isForRemoval();
        java.lang.String str4 = deprecatedAttributes0.toString();
        java.lang.String str5 = deprecatedAttributes0.getDescription();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "Deprecated" + "'", str4, "Deprecated");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test0427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0427");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str15 = option8.getValue("Option 'null''': Deprecated");
        option8.clearValues();
        boolean boolean17 = option8.hasLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test0428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0428");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder4 = builder2.required();
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.since("Option 'null''Deprecated': Deprecated");
        org.apache.commons.cli.Option.Builder builder8 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder9.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter11 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder12 = builder9.converter(fileConverter11);
        org.apache.commons.cli.Option.Builder builder13 = builder7.converter(fileConverter11);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(fileConverter11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test0429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0429");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        boolean boolean6 = option4.hasLongOpt();
        boolean boolean7 = option4.isValuesEmpty();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes8 = option4.getDeprecated();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(deprecatedAttributes8);
    }

    @Test
    public void test0430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0430");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        boolean boolean6 = option4.hasLongOpt();
        boolean boolean7 = option4.isValuesEmpty();
        boolean boolean8 = option4.requiresArg();
        java.lang.Object obj9 = option4.clone();
        option4.setArgName("");
        int int12 = option4.getId();
        java.lang.Object obj13 = option4.getType();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(obj9);
        org.junit.Assert.assertEquals(obj9.toString(), "[ Option Deprecated  ::  :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj9), "[ Option Deprecated  ::  :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj9), "[ Option Deprecated  ::  :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 68 + "'", int12 == 68);
        org.junit.Assert.assertNotNull(obj13);
        org.junit.Assert.assertEquals(obj13.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj13), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj13), "class java.lang.String");
    }

    @Test
    public void test0431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0431");
        org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("Deprecated", "");
    }

    @Test
    public void test0432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0432");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        option8.setRequired(false);
        boolean boolean15 = option8.requiresArg();
        option8.setDescription("Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test0433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0433");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Option.Builder builder7 = builder4.longOpt("Deprecated");
        org.apache.commons.cli.Option.Builder builder8 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder8.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0434");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder0.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = builder0.get();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder7 = builder0.setSince("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(deprecatedAttributes5);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0435");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        boolean boolean13 = option8.hasLongOpt();
        option8.setValueSeparator('\000');
        boolean boolean16 = option8.acceptsArg();
        boolean boolean17 = option8.hasLongOpt();
        option8.setDescription("hi!");
        boolean boolean20 = option8.requiresArg();
        boolean boolean21 = option8.acceptsArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test0436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0436");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        boolean boolean13 = option8.requiresArg();
        java.lang.String str14 = option8.getLongOpt();
        option8.setArgs((int) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            int int17 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test0437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0437");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        option4.setOptionalArg(true);
        boolean boolean7 = option4.requiresArg();
        boolean boolean8 = option4.isRequired();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0438");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder5.optionalArg(true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option9 = builder5.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0439");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        option4.setOptionalArg(true);
        option4.setDescription("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        option4.setValueSeparator('a');
        org.apache.commons.cli.Converter<?, ?> wildcardConverter11 = option4.getConverter();
        // The following exception was thrown during execution in test generation
        try {
            option4.processValue("Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(wildcardConverter11);
    }

    @Test
    public void test0440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0440");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        option8.setOptionalArg(false);
        boolean boolean16 = option8.acceptsArg();
        boolean boolean17 = option8.hasLongOpt();
        boolean boolean18 = option8.hasOptionalArg();
        java.lang.String str20 = option8.getValue("Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str20, "Option 'null''Deprecated': Deprecated");
    }

    @Test
    public void test0441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0441");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.getSince();
        java.lang.String str15 = option8.getValue("Option 'null''': Deprecated");
        boolean boolean16 = option8.requiresArg();
        boolean boolean17 = option8.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test0442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0442");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.since("");
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArg(true);
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter6 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder7 = builder5.converter(fileConverter6);
        java.io.File file9 = fileConverter6.apply("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.io.File file11 = fileConverter6.apply("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(fileConverter6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(file9);
        org.junit.Assert.assertNull("file9.getParent() == null", file9.getParent());
        org.junit.Assert.assertEquals(file9.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(file11);
        org.junit.Assert.assertNull("file11.getParent() == null", file11.getParent());
        org.junit.Assert.assertEquals(file11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0443");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.toDeprecatedString();
        java.lang.String str15 = option8.toDeprecatedString();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option8.getConverter();
        java.lang.String[] strArray17 = option8.getValues();
        java.lang.Object obj18 = option8.clone();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(wildcardConverter16);
        org.junit.Assert.assertNull(strArray17);
        org.junit.Assert.assertNotNull(obj18);
        org.junit.Assert.assertEquals(obj18.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj18), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj18), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0444");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        char char30 = option8.getValueSeparator();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean32 = option8.addValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '\000' + "'", char30 == '\000');
    }

    @Test
    public void test0445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0445");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        java.lang.String str15 = option8.toString();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder16 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder18 = builder16.setForRemoval(true);
        boolean boolean19 = option8.equals((java.lang.Object) builder18);
        org.apache.commons.cli.Option.Builder builder20 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder21 = builder20.hasArgs();
        org.apache.commons.cli.Option.Builder builder22 = builder21.hasArg();
        org.apache.commons.cli.Option.Builder builder24 = builder22.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder25 = builder22.deprecated();
        org.apache.commons.cli.Option.Builder builder27 = builder25.longOpt("");
        org.apache.commons.cli.Option option28 = builder25.get();
        boolean boolean29 = option28.isDeprecated();
        option28.setArgName("Deprecated");
        char char32 = option28.getValueSeparator();
        java.lang.String str33 = option28.getLongOpt();
        java.lang.String str34 = option28.toDeprecatedString();
        option28.setDescription("hi!");
        java.lang.String str37 = option28.getLongOpt();
        java.lang.String str38 = option28.getLongOpt();
        boolean boolean39 = option28.isRequired();
        // The following exception was thrown during execution in test generation
        try {
            option8.setType((java.lang.Object) option28);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option cannot be cast to class java.lang.Class (org.apache.commons.cli.Option is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str15, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(option28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + '\000' + "'", char32 == '\000');
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "" + "'", str33, "");
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "Option 'null''': Deprecated" + "'", str34, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "" + "'", str37, "");
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
    }

    @Test
    public void test0446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0446");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str1 = deprecatedAttributes0.getDescription();
        java.lang.String str2 = deprecatedAttributes0.toString();
        java.lang.String str3 = deprecatedAttributes0.getDescription();
        java.lang.String str4 = deprecatedAttributes0.toString();
        boolean boolean5 = deprecatedAttributes0.isForRemoval();
        java.lang.String str6 = deprecatedAttributes0.getDescription();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "Deprecated" + "'", str2, "Deprecated");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "Deprecated" + "'", str4, "Deprecated");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test0447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0447");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        boolean boolean15 = option8.hasArgName();
        java.lang.Object obj16 = option8.clone();
        java.lang.Object obj17 = option8.getType();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option8.getConverter();
        java.lang.String str20 = option8.getValue((int) (short) 0);
        java.lang.String str21 = option8.getLongOpt();
        char char22 = option8.getValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '\000' + "'", char22 == '\000');
    }

    @Test
    public void test0448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0448");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        option8.clearValues();
        option8.setArgs(0);
        boolean boolean18 = option8.isValuesEmpty();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test0449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0449");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder1.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder4 = builder3.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0450");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        java.lang.String str13 = option8.getDescription();
        option8.setValueSeparator('a');
        java.lang.String str16 = option8.getLongOpt();
        java.lang.String str18 = option8.getValue(68);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test0451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0451");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        boolean boolean30 = option8.isDeprecated();
        boolean boolean31 = option8.hasOptionalArg();
        java.lang.String str32 = option8.toString();
        char char33 = option8.getValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str32, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '\000' + "'", char33 == '\000');
    }

    @Test
    public void test0452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0452");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder4.setDescription("Option 'null''': Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder12 = builder10.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder14 = builder12.setDescription("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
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
    public void test0453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0453");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder4 = builder2.required();
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.since("Option 'null''': Deprecated");
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0454");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder4 = builder3.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter6 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder7 = builder4.converter(fileConverter6);
        org.apache.commons.cli.Option.Builder builder8 = builder2.converter(fileConverter6);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str10 = deprecatedAttributes9.getDescription();
        boolean boolean11 = deprecatedAttributes9.isForRemoval();
        java.lang.String str12 = deprecatedAttributes9.getDescription();
        java.lang.String str13 = deprecatedAttributes9.getDescription();
        java.lang.String str14 = deprecatedAttributes9.getDescription();
        java.lang.String str15 = deprecatedAttributes9.getSince();
        org.apache.commons.cli.Option.Builder builder16 = builder2.deprecated(deprecatedAttributes9);
        java.lang.String str17 = deprecatedAttributes9.toString();
        java.lang.String str18 = deprecatedAttributes9.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(fileConverter6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(deprecatedAttributes9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Deprecated" + "'", str17, "Deprecated");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Deprecated" + "'", str18, "Deprecated");
    }

    @Test
    public void test0455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0455");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder2 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(true);
        org.apache.commons.cli.Option.Builder builder8 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder9.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder13 = builder12.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter14 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder15 = builder12.converter(fileConverter14);
        org.apache.commons.cli.Option.Builder builder16 = builder10.converter(fileConverter14);
        org.apache.commons.cli.Option.Builder builder17 = builder4.converter(fileConverter14);
        org.apache.commons.cli.Option.Builder builder18 = builder0.converter(fileConverter14);
        org.apache.commons.cli.Option.Builder builder19 = builder18.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(fileConverter14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
    }

    @Test
    public void test0456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0456");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        boolean boolean13 = option8.hasLongOpt();
        boolean boolean14 = option8.hasLongOpt();
        boolean boolean15 = option8.isRequired();
        java.lang.String str16 = option8.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str16, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0457");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter3 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder4 = builder1.converter(fileConverter3);
        org.apache.commons.cli.Option.Builder builder6 = builder1.argName("hi!");
        org.apache.commons.cli.Option.Builder builder7 = builder1.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(fileConverter3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0458");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.toDeprecatedString();
        java.lang.String str15 = option8.toDeprecatedString();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option8.getConverter();
        boolean boolean17 = option8.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(wildcardConverter16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test0459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0459");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setSince("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = builder2.get();
        boolean boolean6 = deprecatedAttributes5.isForRemoval();
        java.lang.String str7 = deprecatedAttributes5.getSince();
        java.lang.String str8 = deprecatedAttributes5.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(deprecatedAttributes5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test0460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0460");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        boolean boolean30 = option8.isDeprecated();
        boolean boolean31 = option8.hasOptionalArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter32 = option8.getConverter();
        java.lang.String str33 = option8.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(wildcardConverter32);
        org.junit.Assert.assertNull(str33);
    }

    @Test
    public void test0461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0461");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        boolean boolean30 = option20.hasArgs();
        java.lang.String[] strArray31 = option20.getValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNull(strArray31);
    }

    @Test
    public void test0462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0462");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        boolean boolean13 = option8.hasLongOpt();
        option8.setValueSeparator('\000');
        boolean boolean16 = option8.acceptsArg();
        boolean boolean17 = option8.hasLongOpt();
        java.lang.String str18 = option8.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Option 'null''': Deprecated" + "'", str18, "Option 'null''': Deprecated");
    }

    @Test
    public void test0463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0463");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        org.apache.commons.cli.Converter<java.nio.file.Path, java.nio.file.InvalidPathException> pathConverter10 = org.apache.commons.cli.Converter.PATH;
        java.lang.Class<?> wildcardClass11 = pathConverter10.getClass();
        boolean boolean12 = option8.equals((java.lang.Object) pathConverter10);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = option8.getDeprecated();
        option8.clearValues();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes15 = option8.getDeprecated();
        java.lang.String str16 = option8.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertNotNull(deprecatedAttributes15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Option 'null''': Deprecated" + "'", str16, "Option 'null''': Deprecated");
    }

    @Test
    public void test0464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0464");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0465");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        boolean boolean6 = option4.hasLongOpt();
        boolean boolean7 = option4.isValuesEmpty();
        java.lang.String str8 = option4.toDeprecatedString();
        org.apache.commons.cli.Option option13 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        int int14 = option13.getArgs();
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = builder17.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder20 = builder17.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("");
        org.apache.commons.cli.Option option23 = builder20.get();
        boolean boolean24 = option23.isDeprecated();
        option23.setArgName("Deprecated");
        boolean boolean27 = option13.equals((java.lang.Object) option23);
        boolean boolean28 = option4.equals((java.lang.Object) option23);
        java.lang.String str30 = option23.getValue("hi!");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "hi!" + "'", str30, "hi!");
    }

    @Test
    public void test0466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0466");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        boolean boolean13 = option8.hasLongOpt();
        option8.processValue("");
        boolean boolean16 = option8.hasValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test0467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0467");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.toString();
        option8.setRequired(true);
        java.lang.String str17 = option8.getValue(100);
        option8.setRequired(false);
        java.lang.String str20 = option8.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
    }

    @Test
    public void test0468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0468");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.toDeprecatedString();
        option8.setDescription("hi!");
        java.lang.Object obj17 = option8.getType();
        option8.setRequired(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
    }

    @Test
    public void test0469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0469");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setSince("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test0470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0470");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        option8.clearValues();
        option8.setArgs(0);
        int int18 = option8.getArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test0471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0471");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        boolean boolean14 = option8.hasArgName();
        java.lang.String str15 = option8.getLongOpt();
        java.lang.String str16 = option8.toDeprecatedString();
        java.lang.Class<?> wildcardClass17 = option8.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Option 'null''': Deprecated" + "'", str16, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test0472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0472");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]", "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0473");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.toString();
        java.lang.String str14 = option8.getValue();
        java.lang.String str15 = option8.getArgName();
        option8.setRequired(false);
        option8.setRequired(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Deprecated" + "'", str15, "Deprecated");
    }

    @Test
    public void test0474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0474");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder3 = builder1.valueSeparator('\000');
        org.apache.commons.cli.Option.Builder builder5 = builder3.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder5.since("");
        org.apache.commons.cli.Option.Builder builder8 = builder5.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0475");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        boolean boolean12 = option8.hasLongOpt();
        java.lang.String str13 = option8.toString();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option8.getDeprecated();
        java.lang.String str15 = deprecatedAttributes14.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Deprecated" + "'", str15, "Deprecated");
    }

    @Test
    public void test0476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0476");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        boolean boolean30 = option8.isDeprecated();
        boolean boolean31 = option8.isRequired();
        option8.setDescription("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test0477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0477");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        option8.setOptionalArg(false);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes16 = option8.getDeprecated();
        java.lang.String str17 = deprecatedAttributes16.toString();
        boolean boolean18 = deprecatedAttributes16.isForRemoval();
        java.lang.String str19 = deprecatedAttributes16.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertNotNull(deprecatedAttributes16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Deprecated" + "'", str17, "Deprecated");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
    }

    @Test
    public void test0478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0478");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        option8.setRequired(false);
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = builder17.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder20 = builder17.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("");
        org.apache.commons.cli.Option option23 = builder20.get();
        boolean boolean24 = option23.isDeprecated();
        option23.setArgName("Deprecated");
        boolean boolean27 = option23.hasLongOpt();
        java.lang.String str28 = option23.getSince();
        java.lang.String str29 = option23.getKey();
        boolean boolean30 = option23.requiresArg();
        boolean boolean31 = option23.hasValueSeparator();
        java.util.List<java.lang.String> strList32 = option23.getValuesList();
        boolean boolean33 = option8.equals((java.lang.Object) option23);
        boolean boolean34 = option23.hasArgName();
        option23.setArgs((int) (short) 1);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(strList32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
    }

    @Test
    public void test0479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0479");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setSince("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setSince("Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder8.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes11 = builder10.get();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder13 = builder10.setForRemoval(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(deprecatedAttributes11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test0480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0480");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        boolean boolean15 = option8.hasArgName();
        java.lang.Object obj16 = option8.clone();
        java.lang.Object obj17 = option8.getType();
        boolean boolean18 = option8.hasLongOpt();
        org.apache.commons.cli.Option.Builder builder19 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder19.hasArgs();
        org.apache.commons.cli.Option.Builder builder21 = builder20.hasArg();
        org.apache.commons.cli.Option.Builder builder23 = builder21.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder24 = builder21.deprecated();
        org.apache.commons.cli.Option.Builder builder26 = builder24.longOpt("");
        org.apache.commons.cli.Option option27 = builder24.get();
        boolean boolean28 = option27.isDeprecated();
        option27.setArgs((int) '4');
        boolean boolean31 = option27.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter32 = option27.getConverter();
        boolean boolean33 = option27.hasArgName();
        option27.setDescription("");
        org.apache.commons.cli.Option.Builder builder36 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder37 = builder36.hasArgs();
        org.apache.commons.cli.Option.Builder builder38 = builder37.hasArg();
        org.apache.commons.cli.Option.Builder builder40 = builder38.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder41 = builder38.deprecated();
        org.apache.commons.cli.Option.Builder builder43 = builder41.longOpt("");
        org.apache.commons.cli.Option option44 = builder41.get();
        boolean boolean45 = option44.isDeprecated();
        option44.setArgName("Deprecated");
        boolean boolean48 = option44.hasLongOpt();
        option44.setLongOpt("hi!");
        org.apache.commons.cli.Option.Builder builder51 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder52 = builder51.hasArgs();
        org.apache.commons.cli.Option.Builder builder53 = builder52.valueSeparator();
        org.apache.commons.cli.Option.Builder builder54 = builder53.hasArgs();
        org.apache.commons.cli.Option.Builder builder56 = builder53.required(true);
        org.apache.commons.cli.Option.Builder builder57 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder58 = builder57.hasArgs();
        org.apache.commons.cli.Option.Builder builder59 = builder58.valueSeparator();
        org.apache.commons.cli.Option.Builder builder60 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder61 = builder60.hasArgs();
        org.apache.commons.cli.Option.Builder builder62 = builder61.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter63 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder64 = builder61.converter(fileConverter63);
        org.apache.commons.cli.Option.Builder builder65 = builder59.converter(fileConverter63);
        org.apache.commons.cli.Option.Builder builder66 = builder53.converter(fileConverter63);
        option44.setConverter(fileConverter63);
        java.io.File file69 = fileConverter63.apply("Option 'null''': Deprecated");
        option27.setConverter(fileConverter63);
        java.io.File file72 = fileConverter63.apply("");
        option8.setConverter(fileConverter63);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(option27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(wildcardConverter32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(option44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(builder53);
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(builder56);
        org.junit.Assert.assertNotNull(builder57);
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertNotNull(builder59);
        org.junit.Assert.assertNotNull(builder60);
        org.junit.Assert.assertNotNull(builder61);
        org.junit.Assert.assertNotNull(builder62);
        org.junit.Assert.assertNotNull(fileConverter63);
        org.junit.Assert.assertNotNull(builder64);
        org.junit.Assert.assertNotNull(builder65);
        org.junit.Assert.assertNotNull(builder66);
        org.junit.Assert.assertNotNull(file69);
        org.junit.Assert.assertNull("file69.getParent() == null", file69.getParent());
        org.junit.Assert.assertEquals(file69.toString(), "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(file72);
        org.junit.Assert.assertNull("file72.getParent() == null", file72.getParent());
        org.junit.Assert.assertEquals(file72.toString(), "");
    }

    @Test
    public void test0481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0481");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.hasOptionalArg();
        int int13 = option8.getArgs();
        option8.setOptionalArg(false);
        boolean boolean16 = option8.acceptsArg();
        boolean boolean17 = option8.hasLongOpt();
        boolean boolean18 = option8.hasArgName();
        option8.setOptionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test0482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0482");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option8.getDeprecated();
        java.lang.String str15 = deprecatedAttributes14.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Deprecated" + "'", str15, "Deprecated");
    }

    @Test
    public void test0483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0483");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder4 = builder0.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0484");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.acceptsArg();
        java.lang.String str11 = option8.getDescription();
        option8.setDescription("");
        boolean boolean14 = option8.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test0485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0485");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.since("");
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArg(true);
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("Option 'null''Deprecated': Deprecated");
        org.apache.commons.cli.Option.Builder builder9 = builder8.required();
        org.apache.commons.cli.Option.Builder builder10 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder8.longOpt("Option 'null''': Deprecated");
        org.apache.commons.cli.Option.Builder builder14 = builder8.desc("Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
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
    public void test0486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0486");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        option8.setRequired(true);
        boolean boolean14 = option8.isDeprecated();
        java.lang.String str15 = option8.toDeprecatedString();
        option8.setDescription("hi!");
        java.lang.String str18 = option8.getLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes19 = option8.getDeprecated();
        boolean boolean20 = deprecatedAttributes19.isForRemoval();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertNotNull(deprecatedAttributes19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test0487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0487");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        boolean boolean6 = option4.hasLongOpt();
        boolean boolean7 = option4.isValuesEmpty();
        boolean boolean8 = option4.requiresArg();
        java.lang.Object obj9 = option4.clone();
        option4.setArgName("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option4.getDeprecated();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(obj9);
        org.junit.Assert.assertEquals(obj9.toString(), "[ Option Deprecated  ::  :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj9), "[ Option Deprecated  ::  :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj9), "[ Option Deprecated  ::  :: class java.lang.String ]");
        org.junit.Assert.assertNull(deprecatedAttributes12);
    }

    @Test
    public void test0488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0488");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.since("hi!");
        org.apache.commons.cli.Option.Builder builder6 = builder4.argName("Option 'null''': Deprecated");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option7 = builder6.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test0489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0489");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder4 = builder0.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder4.argName("[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0490");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        boolean boolean1 = deprecatedAttributes0.isForRemoval();
        boolean boolean2 = deprecatedAttributes0.isForRemoval();
        java.lang.String str3 = deprecatedAttributes0.getSince();
        java.lang.String str4 = deprecatedAttributes0.getSince();
        java.lang.String str5 = deprecatedAttributes0.getDescription();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test0491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0491");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str1 = deprecatedAttributes0.getDescription();
        boolean boolean2 = deprecatedAttributes0.isForRemoval();
        java.lang.String str3 = deprecatedAttributes0.getDescription();
        java.lang.String str4 = deprecatedAttributes0.getDescription();
        java.lang.String str5 = deprecatedAttributes0.toString();
        java.lang.String str6 = deprecatedAttributes0.getDescription();
        java.lang.String str7 = deprecatedAttributes0.toString();
        java.lang.String str8 = deprecatedAttributes0.getDescription();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Deprecated" + "'", str5, "Deprecated");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Deprecated" + "'", str7, "Deprecated");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test0492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0492");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder0.desc("Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder5 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder7 = builder5.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder9 = builder5.setDescription("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes10 = builder5.get();
        java.lang.String str11 = deprecatedAttributes10.toString();
        boolean boolean12 = deprecatedAttributes10.isForRemoval();
        org.apache.commons.cli.Option.Builder builder13 = builder0.deprecated(deprecatedAttributes10);
        java.lang.String str14 = deprecatedAttributes10.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(deprecatedAttributes10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str11, "Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str14, "Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0493");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder6 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder8 = builder6.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder6.required();
        org.apache.commons.cli.Option.Builder builder10 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArg();
        org.apache.commons.cli.Option.Builder builder14 = builder12.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder15 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder17 = builder15.longOpt("");
        org.apache.commons.cli.Option option18 = builder15.get();
        boolean boolean19 = option18.isDeprecated();
        option18.setArgName("Deprecated");
        boolean boolean22 = option18.hasLongOpt();
        boolean boolean23 = option18.requiresArg();
        java.lang.String str24 = option18.getLongOpt();
        java.lang.String str25 = option18.getSince();
        org.apache.commons.cli.Option.Builder builder26 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder27 = builder26.hasArgs();
        org.apache.commons.cli.Option.Builder builder28 = builder27.valueSeparator();
        org.apache.commons.cli.Option.Builder builder29 = builder28.hasArgs();
        org.apache.commons.cli.Option.Builder builder31 = builder28.required(true);
        org.apache.commons.cli.Option.Builder builder32 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder33 = builder32.hasArgs();
        org.apache.commons.cli.Option.Builder builder34 = builder33.valueSeparator();
        org.apache.commons.cli.Option.Builder builder35 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder36 = builder35.hasArgs();
        org.apache.commons.cli.Option.Builder builder37 = builder36.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter38 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder39 = builder36.converter(fileConverter38);
        org.apache.commons.cli.Option.Builder builder40 = builder34.converter(fileConverter38);
        org.apache.commons.cli.Option.Builder builder41 = builder28.converter(fileConverter38);
        option18.setConverter(fileConverter38);
        org.apache.commons.cli.Option.Builder builder43 = builder6.converter(fileConverter38);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(option18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(fileConverter38);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder43);
    }

    @Test
    public void test0494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0494");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setSince("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = builder6.get();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder9 = builder6.setDescription("Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder11 = builder6.setSince("Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(deprecatedAttributes7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test0495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0495");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        java.lang.Object obj12 = option8.clone();
        option8.setRequired(false);
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = builder17.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder20 = builder17.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("");
        org.apache.commons.cli.Option option23 = builder20.get();
        boolean boolean24 = option23.isDeprecated();
        option23.setArgName("Deprecated");
        boolean boolean27 = option23.hasLongOpt();
        java.lang.String str28 = option23.getSince();
        java.lang.String str29 = option23.getKey();
        boolean boolean30 = option23.requiresArg();
        boolean boolean31 = option23.hasValueSeparator();
        java.util.List<java.lang.String> strList32 = option23.getValuesList();
        boolean boolean33 = option8.equals((java.lang.Object) option23);
        option23.setDescription("[ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(strList32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test0496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0496");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgName("Deprecated");
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getLongOpt();
        java.lang.String str14 = option8.toDeprecatedString();
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder16.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter18 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder19 = builder17.converter(fileConverter18);
        option8.setConverter(fileConverter18);
        java.lang.String str21 = option8.toDeprecatedString();
        option8.setLongOpt("hi!");
        char char24 = option8.getValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + '\000' + "'", char12 == '\000');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(fileConverter18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Option 'null''': Deprecated" + "'", str21, "Option 'null''': Deprecated");
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '\000' + "'", char24 == '\000');
    }

    @Test
    public void test0497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0497");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        option8.setArgs((int) '4');
        boolean boolean12 = option8.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter13 = option8.getConverter();
        java.lang.String str14 = option8.getSince();
        boolean boolean15 = option8.hasArg();
        option8.setDescription("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        option8.clearValues();
        java.lang.String[] strArray19 = option8.getValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNull(strArray19);
    }

    @Test
    public void test0498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0498");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder4 = builder2.optionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0499");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.isRequired();
        java.lang.Object obj11 = option8.clone();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder17 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("");
        org.apache.commons.cli.Option option20 = builder17.get();
        boolean boolean21 = option20.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder22 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder24 = builder22.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder26 = builder24.setForRemoval(false);
        boolean boolean27 = option20.equals((java.lang.Object) builder26);
        boolean boolean28 = option20.hasLongOpt();
        boolean boolean29 = option8.equals((java.lang.Object) option20);
        boolean boolean30 = option8.isDeprecated();
        boolean boolean31 = option8.hasOptionalArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter32 = option8.getConverter();
        java.lang.String str34 = option8.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean36 = option8.addValue("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(obj11);
        org.junit.Assert.assertEquals(obj11.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj11), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(wildcardConverter32);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str34, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test0500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest0.test0500");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        boolean boolean9 = option8.isDeprecated();
        boolean boolean10 = option8.acceptsArg();
        java.lang.String str11 = option8.getDescription();
        boolean boolean12 = option8.isValuesEmpty();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }
}

