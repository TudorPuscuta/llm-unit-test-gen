package org.apache.commons.cli;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class OptionRandoopTest12 {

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
    public void test6001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6001");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(false);
        org.apache.commons.cli.Option.Builder builder10 = builder5.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder10.valueSeparator();
        org.apache.commons.cli.Option.Builder builder14 = builder10.since("Deprecated since [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]: hi!");
        org.apache.commons.cli.Option.Builder builder16 = builder14.since("Deprecated since [ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test6002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6002");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder0.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder6.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder8.setSince("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes11 = builder10.get();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder13 = builder10.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = builder10.get();
        java.lang.String str15 = deprecatedAttributes14.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(deprecatedAttributes11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test6003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6003");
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
        boolean boolean18 = option8.hasArgs();
        option8.setArgs((int) (short) 1);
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test6004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6004");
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
        option8.processValue("Deprecated for removal since Option 'null''Deprecated': Deprecated");
        java.util.List<java.lang.String> strList20 = option8.getValuesList();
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
        org.junit.Assert.assertNotNull(strList20);
    }

    @Test
    public void test6005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6005");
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
        java.lang.String str16 = option8.getDescription();
        java.lang.String str17 = option8.getOpt();
        boolean boolean18 = option8.hasLongOpt();
        boolean boolean19 = option8.hasArgs();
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
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test6006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6006");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null [ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ] Deprecated[ARG...] :: null :: class java.lang.String ]", "[ Option null  Deprecated[ARG...] :: [ Option null Option 'null''Deprecated': Deprecated Deprecated[ARG...] :: null :: class java.lang.String ] :: class java.lang.String ]", false, "Option 'null''[ Option Deprecated :: Deprecated :: class java.lang.String ]': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test6007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6007");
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
        java.lang.Object obj19 = option8.getType();
        java.lang.Object obj20 = option8.getType();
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
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "class java.lang.String");
        org.junit.Assert.assertNotNull(obj20);
        org.junit.Assert.assertEquals(obj20.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj20), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj20), "class java.lang.String");
    }

    @Test
    public void test6008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6008");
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
        java.lang.String str16 = option8.getValue();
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
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test6009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6009");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes15 = option8.getDeprecated();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes15);
    }

    @Test
    public void test6010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6010");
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
        java.lang.String[] strArray15 = option8.getValues();
        option8.clearValues();
        java.lang.String str17 = option8.getLongOpt();
        boolean boolean18 = option8.hasOptionalArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes19 = option8.getDeprecated();
        option8.setLongOpt("[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]");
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
        org.junit.Assert.assertNull(strArray15);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes19);
    }

    @Test
    public void test6011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6011");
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
        option20.setValueSeparator('a');
        option20.setOptionalArg(false);
        boolean boolean34 = option20.hasArg();
        option20.setRequired(false);
        boolean boolean37 = option20.hasArgName();
        boolean boolean38 = option20.isValuesEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
    }

    @Test
    public void test6012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6012");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder1.valueSeparator('\000');
        org.apache.commons.cli.Option.Builder builder5 = builder4.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required(false);
        org.apache.commons.cli.Option.Builder builder8 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder8.hasArg(true);
        org.apache.commons.cli.Option.Builder builder12 = builder10.longOpt("Deprecated for removal");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder14 = builder10.option("Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''hi!': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test6013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6013");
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
        boolean boolean20 = option8.hasValueSeparator();
        option8.setRequired(false);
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test6014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6014");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null  Deprecated[ARG...] :: Deprecated since Deprecated :: class java.lang.String ]", "Deprecated for removal since hi!: [ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test6015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6015");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.since("");
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArg(true);
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("Option 'null''Deprecated': Deprecated");
        org.apache.commons.cli.Option.Builder builder10 = builder8.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder12 = builder8.longOpt("[ Option Deprecated  ::  :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder12.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test6016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6016");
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
        java.lang.String str14 = option8.toDeprecatedString();
        java.lang.Object obj15 = option8.getType();
        java.lang.String str16 = option8.toString();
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
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "class java.lang.String");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str16, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test6017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6017");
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
        org.apache.commons.cli.Option.Builder builder17 = builder16.valueSeparator();
        org.apache.commons.cli.Option.Builder builder19 = builder16.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder21 = builder16.required(false);
        org.apache.commons.cli.Option.Builder builder22 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder23 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder24 = builder23.hasArgs();
        org.apache.commons.cli.Option.Builder builder25 = builder24.hasArg();
        org.apache.commons.cli.Option.Builder builder27 = builder25.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder28 = builder25.deprecated();
        org.apache.commons.cli.Option.Builder builder30 = builder28.longOpt("");
        org.apache.commons.cli.Option option31 = builder28.get();
        boolean boolean32 = option31.isDeprecated();
        option31.setArgs((int) '4');
        boolean boolean35 = option31.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter36 = option31.getConverter();
        boolean boolean37 = option31.hasArgName();
        option31.setDescription("");
        org.apache.commons.cli.Option.Builder builder40 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder41 = builder40.hasArgs();
        org.apache.commons.cli.Option.Builder builder42 = builder41.hasArg();
        org.apache.commons.cli.Option.Builder builder44 = builder42.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder45 = builder42.deprecated();
        org.apache.commons.cli.Option.Builder builder47 = builder45.longOpt("");
        org.apache.commons.cli.Option option48 = builder45.get();
        boolean boolean49 = option48.isDeprecated();
        option48.setArgName("Deprecated");
        boolean boolean52 = option48.hasLongOpt();
        option48.setLongOpt("hi!");
        org.apache.commons.cli.Option.Builder builder55 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder56 = builder55.hasArgs();
        org.apache.commons.cli.Option.Builder builder57 = builder56.valueSeparator();
        org.apache.commons.cli.Option.Builder builder58 = builder57.hasArgs();
        org.apache.commons.cli.Option.Builder builder60 = builder57.required(true);
        org.apache.commons.cli.Option.Builder builder61 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder62 = builder61.hasArgs();
        org.apache.commons.cli.Option.Builder builder63 = builder62.valueSeparator();
        org.apache.commons.cli.Option.Builder builder64 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder65 = builder64.hasArgs();
        org.apache.commons.cli.Option.Builder builder66 = builder65.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter67 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder68 = builder65.converter(fileConverter67);
        org.apache.commons.cli.Option.Builder builder69 = builder63.converter(fileConverter67);
        org.apache.commons.cli.Option.Builder builder70 = builder57.converter(fileConverter67);
        option48.setConverter(fileConverter67);
        java.io.File file73 = fileConverter67.apply("Option 'null''': Deprecated");
        option31.setConverter(fileConverter67);
        org.apache.commons.cli.Option.Builder builder75 = builder22.converter(fileConverter67);
        option8.setConverter(fileConverter67);
        option8.setArgs((int) (byte) 1);
        java.lang.String str79 = option8.getKey();
        boolean boolean80 = option8.hasOptionalArg();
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
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(option31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(wildcardConverter36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(option48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(builder56);
        org.junit.Assert.assertNotNull(builder57);
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertNotNull(builder60);
        org.junit.Assert.assertNotNull(builder61);
        org.junit.Assert.assertNotNull(builder62);
        org.junit.Assert.assertNotNull(builder63);
        org.junit.Assert.assertNotNull(builder64);
        org.junit.Assert.assertNotNull(builder65);
        org.junit.Assert.assertNotNull(builder66);
        org.junit.Assert.assertNotNull(fileConverter67);
        org.junit.Assert.assertNotNull(builder68);
        org.junit.Assert.assertNotNull(builder69);
        org.junit.Assert.assertNotNull(builder70);
        org.junit.Assert.assertNotNull(file73);
        org.junit.Assert.assertNull("file73.getParent() == null", file73.getParent());
        org.junit.Assert.assertEquals(file73.toString(), "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder75);
        org.junit.Assert.assertEquals("'" + str79 + "' != '" + "" + "'", str79, "");
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
    }

    @Test
    public void test6018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6018");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null [ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ] Deprecated[ARG...] :: null :: class java.lang.String ]", "[ Option null [ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ] Deprecated[ARG...] :: [ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ] :: class org.apache.commons.cli.Option$Builder ]", true, "[ Option null  Deprecated[ARG...] :: null :: class org.apache.commons.cli.DeprecatedAttributes ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test6019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6019");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        boolean boolean6 = option4.hasLongOpt();
        option4.setRequired(true);
        option4.setLongOpt("[ Option null  Deprecated[ARG...] :: Deprecated since Deprecated :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test6020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6020");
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
        java.lang.Object obj16 = option8.clone();
        java.lang.Object obj17 = option8.getType();
        java.lang.Object obj18 = option8.getType();
        option8.setDescription("Option 'null''': Deprecated");
        boolean boolean21 = option8.requiresArg();
        boolean boolean22 = option8.hasArgs();
        boolean boolean23 = option8.hasLongOpt();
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
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ] Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ] Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ] Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertNotNull(obj18);
        org.junit.Assert.assertEquals(obj18.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj18), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj18), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test6021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6021");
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
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArgs();
        org.apache.commons.cli.Option.Builder builder15 = builder14.hasArg();
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder18 = builder15.deprecated();
        org.apache.commons.cli.Option.Builder builder20 = builder18.longOpt("");
        org.apache.commons.cli.Option option21 = builder18.get();
        boolean boolean22 = option21.isDeprecated();
        option21.setArgs((int) '4');
        option21.setRequired(true);
        boolean boolean27 = option21.isDeprecated();
        int int28 = option21.getArgs();
        boolean boolean29 = option21.acceptsArg();
        option21.setLongOpt("");
        java.lang.Object obj32 = option21.getType();
        boolean boolean33 = option8.equals((java.lang.Object) option21);
        java.lang.String str34 = option21.getDescription();
        java.lang.Object obj35 = option21.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(option21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 52 + "'", int28 == 52);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(obj32);
        org.junit.Assert.assertEquals(obj32.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj32), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj32), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNotNull(obj35);
        org.junit.Assert.assertEquals(obj35.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj35), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj35), "class java.lang.String");
    }

    @Test
    public void test6022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6022");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option Deprecated [ARG...] ::  :: class org.apache.commons.cli.Option ]", "Deprecated: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test6023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6023");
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
        boolean boolean22 = option8.hasArgs();
        java.lang.String str23 = option8.getKey();
        boolean boolean24 = option8.isValuesEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test6024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6024");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder6 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder7 = builder4.required();
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[ Option Deprecated :: Deprecated :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder10 = builder4.valueSeparator();
        org.apache.commons.cli.Option.Builder builder12 = builder10.numberOfArgs(91);
        org.apache.commons.cli.Option.Builder builder14 = builder10.argName("[ Option Deprecated  :: hi! :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test6025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6025");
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
        java.lang.String str16 = deprecatedAttributes14.toString();
        java.lang.String str17 = deprecatedAttributes14.getDescription();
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Deprecated" + "'", str16, "Deprecated");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
    }

    @Test
    public void test6026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6026");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.since("");
        org.apache.commons.cli.Option.Builder builder5 = builder3.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder7 = builder5.hasArg(false);
        org.apache.commons.cli.Option.Builder builder9 = builder5.required(false);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes10 = null;
        org.apache.commons.cli.Option.Builder builder11 = builder5.deprecated(deprecatedAttributes10);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test6027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6027");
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
        option8.setArgName("Option 'null''': Deprecated");
        java.util.List<java.lang.String> strList16 = option8.getValuesList();
        java.lang.String str17 = option8.getOpt();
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
        org.junit.Assert.assertNotNull(strList16);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test6028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6028");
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
        option8.setArgName("Deprecated since Deprecated");
        java.lang.String str21 = option8.getSince();
        java.lang.String str22 = option8.getLongOpt();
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
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
    }

    @Test
    public void test6029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6029");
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
        option8.setDescription("Option 'null''': Deprecated");
        java.lang.String str21 = option8.getKey();
        option8.setLongOpt("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
    }

    @Test
    public void test6030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6030");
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
        java.lang.String str20 = option8.getLongOpt();
        boolean boolean21 = option8.hasArgName();
        boolean boolean22 = option8.isValuesEmpty();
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
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test6031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6031");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("[ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setDescription("[ Option Deprecated :: Deprecated :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = builder2.get();
        boolean boolean6 = deprecatedAttributes5.isForRemoval();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(deprecatedAttributes5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test6032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6032");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder3 = builder1.valueSeparator('\000');
        org.apache.commons.cli.Option.Builder builder4 = builder3.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.desc("[ Option Deprecated  ::  :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder8 = builder6.valueSeparator('a');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test6033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6033");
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
        java.lang.String str17 = option8.getValue((int) 'a');
        java.util.List<java.lang.String> strList18 = option8.getValuesList();
        boolean boolean19 = option8.hasValueSeparator();
        boolean boolean20 = option8.requiresArg();
        char char21 = option8.getValueSeparator();
        option8.setOptionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNotNull(strList18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '\000' + "'", char21 == '\000');
    }

    @Test
    public void test6034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6034");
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
        boolean boolean16 = option8.acceptsArg();
        boolean boolean17 = option8.isRequired();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test6035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6035");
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
        java.lang.String str32 = option20.getOpt();
        java.lang.String str33 = option20.getOpt();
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
        org.junit.Assert.assertNull(str32);
        org.junit.Assert.assertNull(str33);
    }

    @Test
    public void test6036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6036");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes15 = option8.getDeprecated();
        java.lang.String str16 = option8.toString();
        boolean boolean17 = option8.hasValueSeparator();
        option8.setOptionalArg(false);
        boolean boolean20 = option8.acceptsArg();
        boolean boolean21 = option8.hasArgs();
        char char22 = option8.getValueSeparator();
        option8.setLongOpt("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String str26 = option8.getValue("[ Option null  Deprecated[ARG...] ::  :: class java.lang.String ]");
        boolean boolean27 = option8.hasArgName();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str16, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '\000' + "'", char22 == '\000');
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "[ Option null  Deprecated[ARG...] ::  :: class java.lang.String ]" + "'", str26, "[ Option null  Deprecated[ARG...] ::  :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
    }

    @Test
    public void test6037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6037");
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
        java.lang.String str16 = option8.toString();
        java.lang.String[] strArray17 = option8.getValues();
        java.lang.String str18 = option8.getDescription();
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str16, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(strArray17);
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test6038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6038");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Option.Builder builder7 = builder4.longOpt("Deprecated");
        org.apache.commons.cli.Option.Builder builder9 = builder4.since("Option 'null''': Deprecated");
        org.apache.commons.cli.Option.Builder builder10 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder11.valueSeparator();
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArgs();
        org.apache.commons.cli.Option.Builder builder15 = builder14.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter16 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder17 = builder14.converter(fileConverter16);
        org.apache.commons.cli.Option.Builder builder18 = builder12.converter(fileConverter16);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes19 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str20 = deprecatedAttributes19.getDescription();
        boolean boolean21 = deprecatedAttributes19.isForRemoval();
        java.lang.String str22 = deprecatedAttributes19.getDescription();
        java.lang.String str23 = deprecatedAttributes19.getDescription();
        java.lang.String str24 = deprecatedAttributes19.getDescription();
        java.lang.String str25 = deprecatedAttributes19.getSince();
        org.apache.commons.cli.Option.Builder builder26 = builder12.deprecated(deprecatedAttributes19);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes27 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str28 = deprecatedAttributes27.getDescription();
        boolean boolean29 = deprecatedAttributes27.isForRemoval();
        java.lang.String str30 = deprecatedAttributes27.getDescription();
        java.lang.String str31 = deprecatedAttributes27.getDescription();
        java.lang.String str32 = deprecatedAttributes27.getDescription();
        org.apache.commons.cli.Option.Builder builder33 = builder12.deprecated(deprecatedAttributes27);
        java.lang.String str34 = deprecatedAttributes27.toString();
        org.apache.commons.cli.Option.Builder builder35 = builder9.deprecated(deprecatedAttributes27);
        java.lang.String str36 = deprecatedAttributes27.getSince();
        java.lang.String str37 = deprecatedAttributes27.getSince();
        boolean boolean38 = deprecatedAttributes27.isForRemoval();
        java.lang.String str39 = deprecatedAttributes27.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(fileConverter16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(deprecatedAttributes19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(deprecatedAttributes27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "" + "'", str30, "");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "" + "'", str31, "");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "" + "'", str32, "");
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "Deprecated" + "'", str34, "Deprecated");
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "" + "'", str36, "");
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "" + "'", str37, "");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "Deprecated" + "'", str39, "Deprecated");
    }

    @Test
    public void test6039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6039");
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
        java.util.List<java.lang.String> strList18 = option8.getValuesList();
        option8.processValue("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        option8.clearValues();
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
        org.junit.Assert.assertNotNull(strList18);
    }

    @Test
    public void test6040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6040");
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
        boolean boolean20 = option8.hasArgs();
        java.lang.String str21 = option8.getArgName();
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Deprecated" + "'", str21, "Deprecated");
    }

    @Test
    public void test6041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6041");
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
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder19 = builder18.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder19.hasArg();
        org.apache.commons.cli.Option.Builder builder22 = builder20.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder23 = builder20.deprecated();
        org.apache.commons.cli.Option.Builder builder25 = builder23.longOpt("");
        org.apache.commons.cli.Option option26 = builder23.get();
        boolean boolean27 = option26.isDeprecated();
        option26.setArgName("Deprecated");
        boolean boolean30 = option26.hasLongOpt();
        java.lang.String str31 = option26.getSince();
        java.lang.String str32 = option26.getKey();
        boolean boolean33 = option26.requiresArg();
        org.apache.commons.cli.Option.Builder builder34 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder35 = builder34.hasArgs();
        org.apache.commons.cli.Option.Builder builder36 = builder35.hasArg();
        org.apache.commons.cli.Option.Builder builder38 = builder36.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder39 = builder36.deprecated();
        org.apache.commons.cli.Option.Builder builder41 = builder39.longOpt("");
        org.apache.commons.cli.Option option42 = builder39.get();
        boolean boolean43 = option42.isDeprecated();
        option42.setArgs((int) '4');
        boolean boolean46 = option42.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter47 = option42.getConverter();
        boolean boolean48 = option42.hasArgName();
        option42.setDescription("");
        org.apache.commons.cli.Option.Builder builder51 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder52 = builder51.hasArgs();
        org.apache.commons.cli.Option.Builder builder53 = builder52.hasArg();
        org.apache.commons.cli.Option.Builder builder55 = builder53.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder56 = builder53.deprecated();
        org.apache.commons.cli.Option.Builder builder58 = builder56.longOpt("");
        org.apache.commons.cli.Option option59 = builder56.get();
        boolean boolean60 = option59.isDeprecated();
        option59.setArgName("Deprecated");
        boolean boolean63 = option59.hasLongOpt();
        option59.setLongOpt("hi!");
        org.apache.commons.cli.Option.Builder builder66 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder67 = builder66.hasArgs();
        org.apache.commons.cli.Option.Builder builder68 = builder67.valueSeparator();
        org.apache.commons.cli.Option.Builder builder69 = builder68.hasArgs();
        org.apache.commons.cli.Option.Builder builder71 = builder68.required(true);
        org.apache.commons.cli.Option.Builder builder72 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder73 = builder72.hasArgs();
        org.apache.commons.cli.Option.Builder builder74 = builder73.valueSeparator();
        org.apache.commons.cli.Option.Builder builder75 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder76 = builder75.hasArgs();
        org.apache.commons.cli.Option.Builder builder77 = builder76.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter78 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder79 = builder76.converter(fileConverter78);
        org.apache.commons.cli.Option.Builder builder80 = builder74.converter(fileConverter78);
        org.apache.commons.cli.Option.Builder builder81 = builder68.converter(fileConverter78);
        option59.setConverter(fileConverter78);
        java.io.File file84 = fileConverter78.apply("Option 'null''': Deprecated");
        option42.setConverter(fileConverter78);
        option26.setConverter(fileConverter78);
        option8.setConverter(fileConverter78);
        java.io.File file89 = fileConverter78.apply("[ Option Deprecated ::  :: class java.lang.String ]");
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
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(option26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "" + "'", str32, "");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(option42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(wildcardConverter47);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(builder53);
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(builder56);
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertNotNull(option59);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertNotNull(builder66);
        org.junit.Assert.assertNotNull(builder67);
        org.junit.Assert.assertNotNull(builder68);
        org.junit.Assert.assertNotNull(builder69);
        org.junit.Assert.assertNotNull(builder71);
        org.junit.Assert.assertNotNull(builder72);
        org.junit.Assert.assertNotNull(builder73);
        org.junit.Assert.assertNotNull(builder74);
        org.junit.Assert.assertNotNull(builder75);
        org.junit.Assert.assertNotNull(builder76);
        org.junit.Assert.assertNotNull(builder77);
        org.junit.Assert.assertNotNull(fileConverter78);
        org.junit.Assert.assertNotNull(builder79);
        org.junit.Assert.assertNotNull(builder80);
        org.junit.Assert.assertNotNull(builder81);
        org.junit.Assert.assertNotNull(file84);
        org.junit.Assert.assertNull("file84.getParent() == null", file84.getParent());
        org.junit.Assert.assertEquals(file84.toString(), "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(file89);
        org.junit.Assert.assertNull("file89.getParent() == null", file89.getParent());
        org.junit.Assert.assertEquals(file89.toString(), "[ Option Deprecated ::  :: class java.lang.String ]");
    }

    @Test
    public void test6042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6042");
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
        option8.setDescription("[ Option Deprecated  ::  :: class java.lang.String ]");
        java.lang.String str18 = option8.toDeprecatedString();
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
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''': Deprecated" + "'", str14, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Option 'null''': Deprecated" + "'", str18, "Option 'null''': Deprecated");
        org.junit.Assert.assertNull(strArray19);
    }

    @Test
    public void test6043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6043");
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
        option8.setValueSeparator('#');
        int int18 = option8.getArgs();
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
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
    }

    @Test
    public void test6044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6044");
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
        char char18 = option8.getValueSeparator();
        boolean boolean19 = option8.hasArgName();
        boolean boolean20 = option8.isDeprecated();
        option8.setRequired(true);
        java.lang.String[] strArray23 = option8.getValues();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter24 = option8.getConverter();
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
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '\000' + "'", char18 == '\000');
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNull(strArray23);
        org.junit.Assert.assertNotNull(wildcardConverter24);
    }

    @Test
    public void test6045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6045");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder4 = builder3.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter6 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder7 = builder4.converter(fileConverter6);
        org.apache.commons.cli.Option.Builder builder8 = builder2.converter(fileConverter6);
        org.apache.commons.cli.Option.Builder builder9 = builder2.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = builder2.required(false);
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder12.argName("[ Option null Option 'null''Deprecated': Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder15 = builder14.hasArgs();
        org.apache.commons.cli.Option.Builder builder16 = builder15.valueSeparator();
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
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test6046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6046");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder3 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder5 = builder3.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder7 = builder5.setSince("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder9 = builder7.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder11 = builder9.setSince("Option 'null''Deprecated': Deprecated");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = builder11.get();
        org.apache.commons.cli.Option.Builder builder13 = builder0.deprecated(deprecatedAttributes12);
        org.apache.commons.cli.Option.Builder builder14 = builder13.required();
        org.apache.commons.cli.Option.Builder builder16 = builder14.hasArg(true);
        org.apache.commons.cli.Option.Builder builder18 = builder14.optionalArg(false);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes19 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str20 = deprecatedAttributes19.getDescription();
        boolean boolean21 = deprecatedAttributes19.isForRemoval();
        java.lang.String str22 = deprecatedAttributes19.getDescription();
        java.lang.String str23 = deprecatedAttributes19.getDescription();
        java.lang.String str24 = deprecatedAttributes19.getDescription();
        java.lang.String str25 = deprecatedAttributes19.getSince();
        java.lang.String str26 = deprecatedAttributes19.getDescription();
        boolean boolean27 = deprecatedAttributes19.isForRemoval();
        boolean boolean28 = deprecatedAttributes19.isForRemoval();
        org.apache.commons.cli.Option.Builder builder29 = builder14.deprecated(deprecatedAttributes19);
        org.apache.commons.cli.Option.Builder builder31 = builder29.numberOfArgs((int) '=');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(deprecatedAttributes19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
    }

    @Test
    public void test6047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6047");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder2.longOpt("");
        org.apache.commons.cli.Option.Builder builder6 = builder4.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder7 = builder6.valueSeparator();
        org.apache.commons.cli.Option option8 = builder6.get();
        org.apache.commons.cli.Option.Builder builder10 = builder6.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder12 = builder6.numberOfArgs(10);
        org.apache.commons.cli.Option.Builder builder13 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder15 = builder6.numberOfArgs(68);
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs(0);
        org.apache.commons.cli.Option option18 = builder15.get();
        java.lang.String str19 = option18.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(option18);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test6048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6048");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option Deprecated :: Deprecated :: class java.lang.String ]", true, "[ Option null  Deprecated[ARG...] :: Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ] :: class org.apache.commons.cli.DeprecatedAttributes ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test6049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6049");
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
        option8.processValue("");
        boolean boolean15 = option8.hasArgs();
        boolean boolean16 = option8.requiresArg();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = option8.getValue(79);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index 79 out of bounds for length 1");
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
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Option 'null''': Deprecated" + "'", str12, "Option 'null''': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test6050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6050");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes20 = option8.getDeprecated();
        java.lang.String str21 = option8.getKey();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
    }

    @Test
    public void test6051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6051");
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
        java.lang.String str17 = option8.toString();
        java.lang.Object obj18 = option8.clone();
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
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str17, "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj18);
        org.junit.Assert.assertEquals(obj18.toString(), "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj18), "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj18), "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test6052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6052");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null  Deprecated[ARG...] :: null :: class org.apache.commons.cli.Converter$$Lambda/0x00000000340d5d38 ]", "[ Option null hi! [ARG] :: null :: class java.lang.String ]", true, "Deprecated for removal");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test6053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6053");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder6 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder7 = builder4.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder7.since("");
        org.apache.commons.cli.Option.Builder builder11 = builder7.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option12 = builder7.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test6054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6054");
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
        java.lang.String str18 = option8.getValue("[ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
        boolean boolean19 = option8.acceptsArg();
        int int20 = option8.getArgs();
        option8.processValue("[ Option null  Deprecated :: null :: class org.apache.commons.cli.Option ]");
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
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]" + "'", str18, "[ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 10 + "'", int20 == 10);
    }

    @Test
    public void test6055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6055");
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
        char char14 = option8.getValueSeparator();
        option8.clearValues();
        java.lang.String str16 = option8.getSince();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter17 = option8.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '\000' + "'", char14 == '\000');
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(wildcardConverter17);
    }

    @Test
    public void test6056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6056");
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
        boolean boolean16 = option8.isRequired();
        java.lang.String str17 = option8.toDeprecatedString();
        option8.setArgs((int) '4');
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Option 'null''': Deprecated" + "'", str17, "Option 'null''': Deprecated");
    }

    @Test
    public void test6057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6057");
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
        // The following exception was thrown during execution in test generation
        try {
            int int18 = option8.getId();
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
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test6058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6058");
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
        java.lang.String str19 = option8.getValue((int) (byte) 0);
        option8.clearValues();
        boolean boolean21 = option8.isDeprecated();
        option8.setValueSeparator('=');
        java.lang.String str24 = option8.getSince();
        java.lang.String str25 = option8.getValue();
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
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertNull(str25);
    }

    @Test
    public void test6059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6059");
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
        java.lang.String str18 = option8.toDeprecatedString();
        java.lang.Object obj19 = option8.getType();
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
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Option 'null''': Deprecated" + "'", str18, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "class java.lang.String");
    }

    @Test
    public void test6060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6060");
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
        org.apache.commons.cli.Option.Builder builder25 = builder23.argName("Option 'null''hi!': Deprecated");
        org.apache.commons.cli.Option.Builder builder26 = builder23.hasArgs();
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
        org.junit.Assert.assertNotNull(builder26);
    }

    @Test
    public void test6061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6061");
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
        boolean boolean15 = option8.requiresArg();
        java.lang.String str16 = option8.getValue();
        option8.processValue("[ Option null hi! Deprecated[ARG...] :: null :: class java.lang.String ]");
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
        org.junit.Assert.assertNotNull(pathConverter10);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(wildcardConverter14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(deprecatedAttributes19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "Deprecated" + "'", str20, "Deprecated");
    }

    @Test
    public void test6062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6062");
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
        java.lang.String str19 = option8.getLongOpt();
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
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
    }

    @Test
    public void test6063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6063");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes0 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        boolean boolean1 = deprecatedAttributes0.isForRemoval();
        java.lang.String str2 = deprecatedAttributes0.getSince();
        boolean boolean3 = deprecatedAttributes0.isForRemoval();
        java.lang.String str4 = deprecatedAttributes0.getDescription();
        boolean boolean5 = deprecatedAttributes0.isForRemoval();
        boolean boolean6 = deprecatedAttributes0.isForRemoval();
        boolean boolean7 = deprecatedAttributes0.isForRemoval();
        boolean boolean8 = deprecatedAttributes0.isForRemoval();
        org.junit.Assert.assertNotNull(deprecatedAttributes0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test6064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6064");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder0.required(false);
        org.apache.commons.cli.Option.Builder builder6 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArg();
        org.apache.commons.cli.Option.Builder builder11 = builder9.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder12 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder12.longOpt("");
        org.apache.commons.cli.Option option15 = builder12.get();
        boolean boolean16 = option15.isDeprecated();
        option15.setArgs((int) '4');
        boolean boolean19 = option15.requiresArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter20 = option15.getConverter();
        boolean boolean21 = option15.hasArgName();
        option15.setDescription("");
        org.apache.commons.cli.Option.Builder builder24 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder25 = builder24.hasArgs();
        org.apache.commons.cli.Option.Builder builder26 = builder25.hasArg();
        org.apache.commons.cli.Option.Builder builder28 = builder26.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder29 = builder26.deprecated();
        org.apache.commons.cli.Option.Builder builder31 = builder29.longOpt("");
        org.apache.commons.cli.Option option32 = builder29.get();
        boolean boolean33 = option32.isDeprecated();
        option32.setArgName("Deprecated");
        boolean boolean36 = option32.hasLongOpt();
        option32.setLongOpt("hi!");
        org.apache.commons.cli.Option.Builder builder39 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder40 = builder39.hasArgs();
        org.apache.commons.cli.Option.Builder builder41 = builder40.valueSeparator();
        org.apache.commons.cli.Option.Builder builder42 = builder41.hasArgs();
        org.apache.commons.cli.Option.Builder builder44 = builder41.required(true);
        org.apache.commons.cli.Option.Builder builder45 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder46 = builder45.hasArgs();
        org.apache.commons.cli.Option.Builder builder47 = builder46.valueSeparator();
        org.apache.commons.cli.Option.Builder builder48 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder49 = builder48.hasArgs();
        org.apache.commons.cli.Option.Builder builder50 = builder49.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter51 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder52 = builder49.converter(fileConverter51);
        org.apache.commons.cli.Option.Builder builder53 = builder47.converter(fileConverter51);
        org.apache.commons.cli.Option.Builder builder54 = builder41.converter(fileConverter51);
        option32.setConverter(fileConverter51);
        java.io.File file57 = fileConverter51.apply("Option 'null''': Deprecated");
        option15.setConverter(fileConverter51);
        java.io.File file60 = fileConverter51.apply("");
        org.apache.commons.cli.Option.Builder builder61 = builder6.converter(fileConverter51);
        org.apache.commons.cli.Option.Builder builder63 = builder6.hasArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(wildcardConverter20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(option32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(fileConverter51);
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(builder53);
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(file57);
        org.junit.Assert.assertNull("file57.getParent() == null", file57.getParent());
        org.junit.Assert.assertEquals(file57.toString(), "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(file60);
        org.junit.Assert.assertNull("file60.getParent() == null", file60.getParent());
        org.junit.Assert.assertEquals(file60.toString(), "");
        org.junit.Assert.assertNotNull(builder61);
        org.junit.Assert.assertNotNull(builder63);
    }

    @Test
    public void test6065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6065");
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
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArgs();
        org.apache.commons.cli.Option.Builder builder15 = builder14.hasArg();
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder18 = builder15.deprecated();
        org.apache.commons.cli.Option.Builder builder20 = builder18.longOpt("");
        org.apache.commons.cli.Option option21 = builder18.get();
        boolean boolean22 = option21.isDeprecated();
        option21.setArgs((int) '4');
        option21.setRequired(true);
        boolean boolean27 = option21.isDeprecated();
        int int28 = option21.getArgs();
        boolean boolean29 = option21.acceptsArg();
        option21.setLongOpt("");
        java.lang.Object obj32 = option21.getType();
        boolean boolean33 = option8.equals((java.lang.Object) option21);
        java.lang.String str34 = option21.getOpt();
        java.util.List<java.lang.String> strList35 = option21.getValuesList();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(option21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 52 + "'", int28 == 52);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(obj32);
        org.junit.Assert.assertEquals(obj32.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj32), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj32), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNotNull(strList35);
    }

    @Test
    public void test6066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6066");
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
        boolean boolean16 = option8.hasValueSeparator();
        option8.setValueSeparator('a');
        java.lang.String str20 = option8.getValue(0);
        java.lang.String str21 = option8.getArgName();
        option8.setRequired(false);
        java.lang.String str24 = option8.getLongOpt();
        java.lang.String str25 = option8.getOpt();
        boolean boolean26 = option8.requiresArg();
        java.lang.String str27 = option8.getOpt();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNull(str27);
    }

    @Test
    public void test6067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6067");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(true);
        org.apache.commons.cli.Option.Builder builder6 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder5.longOpt("[ Option Deprecated  ::  :: class org.apache.commons.cli.Option$Builder ]");
        org.apache.commons.cli.Option.Builder builder10 = builder8.required(false);
        org.apache.commons.cli.Option.Builder builder11 = builder10.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder11.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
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
    public void test6068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6068");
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
        option8.setLongOpt("Option 'null''Deprecated': Deprecated");
        option8.setOptionalArg(true);
        option8.setRequired(false);
        boolean boolean20 = option8.hasArg();
        java.lang.String str21 = option8.getKey();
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str21, "Option 'null''Deprecated': Deprecated");
    }

    @Test
    public void test6069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6069");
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
        java.lang.String[] strArray17 = option8.getValues();
        boolean boolean18 = option8.hasArgs();
        java.lang.String[] strArray19 = option8.getValues();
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
        org.junit.Assert.assertNull(strArray17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNull(strArray19);
    }

    @Test
    public void test6070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6070");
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
        option8.processValue("Option 'null''Deprecated': Deprecated");
        java.util.List<java.lang.String> strList18 = option8.getValuesList();
        option8.processValue("[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]");
        java.util.List<java.lang.String> strList21 = option8.getValuesList();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(strList18);
        org.junit.Assert.assertNotNull(strList21);
    }

    @Test
    public void test6071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6071");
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
        boolean boolean13 = option8.requiresArg();
        option8.setLongOpt("[ Option null [ Option Deprecated  ::  :: class java.lang.String ] Deprecated[ARG...] :: null :: class java.lang.String ]");
        option8.clearValues();
        java.lang.String str17 = option8.getValue();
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
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test6072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6072");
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
        java.lang.String str35 = option8.getArgName();
        java.lang.String[] strArray36 = option8.getValues();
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
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "Deprecated" + "'", str35, "Deprecated");
        org.junit.Assert.assertNull(strArray36);
    }

    @Test
    public void test6073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6073");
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
        boolean boolean13 = option8.isRequired();
        option8.setLongOpt("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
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
        java.lang.String str31 = option24.getValue("Option 'null''Deprecated': Deprecated");
        boolean boolean32 = option24.acceptsArg();
        option24.setArgs((int) ' ');
        boolean boolean35 = option24.hasArg();
        org.apache.commons.cli.Option.Builder builder36 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder37 = builder36.hasArgs();
        org.apache.commons.cli.Option.Builder builder38 = builder37.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter39 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder40 = builder38.converter(fileConverter39);
        java.io.File file42 = fileConverter39.apply("Option 'null''Deprecated': Deprecated");
        option24.setConverter(fileConverter39);
        option8.setConverter(fileConverter39);
        boolean boolean45 = option8.hasValueSeparator();
        boolean boolean46 = option8.isRequired();
        boolean boolean47 = option8.hasArgName();
        boolean boolean48 = option8.isDeprecated();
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
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str31, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(fileConverter39);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(file42);
        org.junit.Assert.assertNull("file42.getParent() == null", file42.getParent());
        org.junit.Assert.assertEquals(file42.toString(), "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
    }

    @Test
    public void test6074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6074");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setDescription("[ Option null hi! Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setForRemoval(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test6075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6075");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder4.setDescription("Option 'null''': Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder12 = builder10.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = builder10.get();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder15 = builder10.setSince("[ Option null hi![ARG...] :: null :: class org.apache.commons.cli.Converter$$Lambda/0x00000000340d5d38 ]");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder17 = builder15.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder19 = builder15.setDescription("[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
    }

    @Test
    public void test6076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6076");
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
        boolean boolean22 = option8.acceptsArg();
        java.lang.String str24 = option8.getValue((int) (byte) -1);
        java.lang.String str25 = option8.getKey();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter26 = option8.getConverter();
        java.lang.String str28 = option8.getValue((int) '=');
        java.lang.String str29 = option8.getOpt();
        option8.setRequired(false);
        boolean boolean32 = option8.isRequired();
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
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertNotNull(wildcardConverter26);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test6077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6077");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes16 = option8.getDeprecated();
        java.lang.String str17 = option8.getDescription();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes16);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test6078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6078");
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
        java.util.List<java.lang.String> strList17 = option8.getValuesList();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes18 = option8.getDeprecated();
        java.lang.Object obj19 = option8.clone();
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
        org.junit.Assert.assertNotNull(strList17);
        org.junit.Assert.assertNotNull(deprecatedAttributes18);
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test6079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6079");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = new org.apache.commons.cli.DeprecatedAttributes.Builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder2.setDescription("[ Option null  Deprecated[ARG...] :: hi! :: class org.apache.commons.cli.Converter$$Lambda/0x00000000340d5d38 ]");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder2.setSince("[ Option null  Deprecated[ARG...] :: Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ] :: class org.apache.commons.cli.DeprecatedAttributes ]");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder8.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder12 = builder10.setForRemoval(false);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test6080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6080");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder4 = builder3.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter6 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder7 = builder4.converter(fileConverter6);
        org.apache.commons.cli.Option.Builder builder8 = builder2.converter(fileConverter6);
        org.apache.commons.cli.Option.Builder builder9 = builder2.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = builder2.required(false);
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder12.argName("[ Option null Option 'null''Deprecated': Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder16 = builder14.optionalArg(false);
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
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test6081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6081");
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
        java.lang.Object obj12 = option8.clone();
        option8.clearValues();
        boolean boolean14 = option8.hasArgName();
        int int15 = option8.getArgs();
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
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10 + "'", int15 == 10);
    }

    @Test
    public void test6082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6082");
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
        boolean boolean19 = option8.hasOptionalArg();
        boolean boolean20 = option8.requiresArg();
        java.lang.String str22 = option8.getValue("[ Option null hi! [ARG] :: null :: class java.lang.String ]");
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
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[ Option null hi! [ARG] :: null :: class java.lang.String ]" + "'", str22, "[ Option null hi! [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test6083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6083");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("Deprecated for removal since hi!: [ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", true, "Deprecated since [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]: hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Deprecated for removal since hi!: [ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test6084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6084");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.required(false);
        org.apache.commons.cli.Option.Builder builder5 = builder3.desc("Option 'null''Deprecated': Deprecated");
        org.apache.commons.cli.Option.Builder builder7 = builder5.hasArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test6085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6085");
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
        java.lang.String[] strArray15 = option8.getValues();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option8.getConverter();
        java.lang.String str17 = option8.getLongOpt();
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
        org.junit.Assert.assertNull(strArray15);
        org.junit.Assert.assertNotNull(wildcardConverter16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Deprecated" + "'", str17, "Deprecated");
    }

    @Test
    public void test6086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6086");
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
        boolean boolean17 = option8.hasLongOpt();
        boolean boolean18 = option8.requiresArg();
        option8.clearValues();
        boolean boolean20 = option8.isValuesEmpty();
        java.lang.String str21 = option8.getDescription();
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNull(str21);
    }

    @Test
    public void test6087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6087");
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
        java.lang.String str14 = option8.getLongOpt();
        boolean boolean15 = option8.hasValueSeparator();
        option8.setDescription("[ Option Deprecated  ::  :: class org.apache.commons.cli.Converter$$Lambda/0x00000000340d5d38 ]");
        option8.setValueSeparator('\000');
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
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test6088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6088");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setSince("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setSince("Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder8.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder12 = builder10.setDescription("Deprecated: [ Option null hi! Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder14 = builder10.setDescription("[ Option null  Deprecated :: null :: class org.apache.commons.cli.Option ]");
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
    public void test6089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6089");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("Deprecated for removal since hi!: [ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Deprecated for removal since hi!: [ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test6090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6090");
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
        boolean boolean17 = option8.hasLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes18 = option8.getDeprecated();
        boolean boolean19 = option8.hasArg();
        int int20 = option8.getArgs();
        boolean boolean21 = option8.isRequired();
        boolean boolean22 = option8.isDeprecated();
        java.lang.String str23 = option8.getSince();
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 10 + "'", int20 == 10);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNull(str23);
    }

    @Test
    public void test6091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6091");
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
        boolean boolean18 = option8.isDeprecated();
        boolean boolean19 = option8.acceptsArg();
        boolean boolean20 = option8.hasLongOpt();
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test6092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6092");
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
        option8.processValue("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String str20 = option8.getValue();
        boolean boolean21 = option8.hasArgName();
        java.lang.String str22 = option8.getKey();
        java.lang.String str23 = option8.getLongOpt();
        char char24 = option8.getValueSeparator();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter25 = option8.getConverter();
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
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str20, "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '\000' + "'", char24 == '\000');
        org.junit.Assert.assertNotNull(wildcardConverter25);
    }

    @Test
    public void test6093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6093");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.since("");
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArg(true);
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("Option 'null''Deprecated': Deprecated");
        org.apache.commons.cli.Option.Builder builder10 = builder6.longOpt("");
        org.apache.commons.cli.Option.Builder builder12 = builder10.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder13 = builder12.valueSeparator();
        org.apache.commons.cli.Option.Builder builder15 = builder12.valueSeparator('4');
        org.apache.commons.cli.Option option16 = builder12.build();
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
        org.junit.Assert.assertNotNull(option16);
    }

    @Test
    public void test6094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6094");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option.Builder builder9 = builder5.numberOfArgs((int) (byte) -1);
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = null;
        org.apache.commons.cli.Option.Builder builder13 = builder9.deprecated(deprecatedAttributes12);
        org.apache.commons.cli.Option.Builder builder15 = builder9.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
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
    public void test6095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6095");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Option.Builder builder7 = builder4.longOpt("Deprecated");
        org.apache.commons.cli.Option option8 = builder4.get();
        org.apache.commons.cli.Option.Builder builder10 = builder4.required(true);
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test6096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6096");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder4 = builder0.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder6.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder6.since("hi!");
        org.apache.commons.cli.Option.Builder builder12 = builder10.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder13.required();
        org.apache.commons.cli.Option.Builder builder16 = builder14.valueSeparator(' ');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test6097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6097");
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
        option8.setDescription("");
        boolean boolean22 = option8.hasValueSeparator();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes23 = option8.getDeprecated();
        java.lang.String[] strArray24 = option8.getValues();
        org.apache.commons.cli.Option.Builder builder25 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder26 = builder25.hasArgs();
        org.apache.commons.cli.Option.Builder builder27 = builder26.hasArg();
        org.apache.commons.cli.Option.Builder builder29 = builder27.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder30 = builder27.deprecated();
        org.apache.commons.cli.Option.Builder builder32 = builder30.longOpt("");
        org.apache.commons.cli.Option option33 = builder30.get();
        boolean boolean34 = option33.isDeprecated();
        option33.setArgName("Deprecated");
        boolean boolean37 = option33.hasLongOpt();
        boolean boolean38 = option33.requiresArg();
        java.lang.String str39 = option33.getValue();
        boolean boolean40 = option33.hasLongOpt();
        java.lang.String str42 = option33.getValue(68);
        boolean boolean43 = option8.equals((java.lang.Object) str42);
        option8.setOptionalArg(true);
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes23);
        org.junit.Assert.assertNull(strArray24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(option33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNull(str39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertNull(str42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
    }

    @Test
    public void test6098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6098");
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
        option8.processValue("");
        boolean boolean15 = option8.hasArgs();
        java.lang.String str16 = option8.toString();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter17 = option8.getConverter();
        boolean boolean18 = option8.isDeprecated();
        char char19 = option8.getValueSeparator();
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str16, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(wildcardConverter17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '\000' + "'", char19 == '\000');
    }

    @Test
    public void test6099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6099");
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
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = builder17.hasArg(false);
        org.apache.commons.cli.Option.Builder builder21 = builder19.since("[ Option Deprecated :: Deprecated :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder23 = builder21.hasArg(false);
        org.apache.commons.cli.Option.Builder builder24 = builder21.hasArgs();
        org.apache.commons.cli.Option.Builder builder26 = builder21.valueSeparator('#');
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
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
    }

    @Test
    public void test6100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6100");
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
        option8.setOptionalArg(true);
        boolean boolean20 = option8.hasArgName();
        boolean boolean21 = option8.isRequired();
        boolean boolean22 = option8.requiresArg();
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
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test6101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6101");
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
        java.lang.String str17 = option8.getSince();
        boolean boolean18 = option8.isDeprecated();
        java.lang.String str19 = option8.getArgName();
        java.lang.String str20 = option8.getKey();
        java.lang.String str22 = option8.getValue("[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]");
        java.lang.String str23 = option8.toDeprecatedString();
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
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]" + "'", str22, "[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "Option 'null''': Deprecated" + "'", str23, "Option 'null''': Deprecated");
    }

    @Test
    public void test6102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6102");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(true);
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder7.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder11 = builder7.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test6103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6103");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        boolean boolean6 = option4.hasLongOpt();
        boolean boolean7 = option4.isValuesEmpty();
        boolean boolean8 = option4.requiresArg();
        boolean boolean9 = option4.isRequired();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test6104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6104");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "hi!", true, "[ Option null  Deprecated[ARG...] :: hi! :: class org.apache.commons.cli.Converter$$Lambda/0x00000000340d5d38 ]");
        option4.setOptionalArg(false);
        option4.setArgs((int) (byte) 10);
        option4.setArgs((int) ' ');
    }

    @Test
    public void test6105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6105");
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
        option8.setArgs((int) (short) 100);
        java.lang.String str22 = option8.getValue();
        option8.setLongOpt("[ Option null  Deprecated[ARG...] :: [ Option null Option 'null''Deprecated': Deprecated Deprecated[ARG...] :: null :: class java.lang.String ] :: class java.lang.String ]");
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
        org.junit.Assert.assertNull(str22);
    }

    @Test
    public void test6106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6106");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder2.longOpt("");
        org.apache.commons.cli.Option.Builder builder6 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder7 = builder2.required();
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder11 = builder9.longOpt("hi!");
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder12.argName("");
        org.apache.commons.cli.Option.Builder builder16 = builder14.argName("Deprecated");
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArgs();
        org.apache.commons.cli.Option.Builder builder18 = builder16.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
    }

    @Test
    public void test6107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6107");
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
        java.lang.String str18 = option8.getOpt();
        boolean boolean19 = option8.acceptsArg();
        java.lang.String str21 = option8.getValue("[ Option null  Deprecated[ARG...] :: Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ] :: class org.apache.commons.cli.DeprecatedAttributes ]");
        int int22 = option8.getArgs();
        org.apache.commons.cli.Option.Builder builder23 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder24 = builder23.hasArgs();
        org.apache.commons.cli.Option.Builder builder25 = builder23.valueSeparator();
        org.apache.commons.cli.Option.Builder builder27 = builder25.longOpt("");
        org.apache.commons.cli.Option.Builder builder29 = builder25.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder30 = builder25.required();
        org.apache.commons.cli.Option.Builder builder32 = builder30.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder34 = builder32.longOpt("hi!");
        org.apache.commons.cli.Option.Builder builder35 = builder34.hasArgs();
        org.apache.commons.cli.Option.Builder builder37 = builder34.since("Option 'null''Deprecated': Deprecated");
        org.apache.commons.cli.Option option38 = builder34.get();
        org.apache.commons.cli.Option.Builder builder39 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder40 = builder39.hasArgs();
        org.apache.commons.cli.Option.Builder builder41 = builder40.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter42 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder43 = builder41.converter(fileConverter42);
        java.io.File file45 = fileConverter42.apply("");
        org.apache.commons.cli.Option.Builder builder46 = builder34.converter(fileConverter42);
        option8.setConverter(fileConverter42);
        java.lang.String str48 = option8.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str12, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[ Option null  Deprecated[ARG...] :: Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ] :: class org.apache.commons.cli.DeprecatedAttributes ]" + "'", str21, "[ Option null  Deprecated[ARG...] :: Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ] :: class org.apache.commons.cli.DeprecatedAttributes ]");
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 10 + "'", int22 == 10);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(option38);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(fileConverter42);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(file45);
        org.junit.Assert.assertNull("file45.getParent() == null", file45.getParent());
        org.junit.Assert.assertEquals(file45.toString(), "");
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "Option 'null''Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]': Deprecated" + "'", str48, "Option 'null''Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]': Deprecated");
    }

    @Test
    public void test6108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6108");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setOptionalArg(true);
        java.lang.Object obj11 = option8.clone();
        boolean boolean12 = option8.hasArgName();
        option8.setValueSeparator('=');
        java.lang.String str15 = option8.toDeprecatedString();
        java.lang.String str16 = option8.getArgName();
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''': Deprecated" + "'", str15, "Option 'null''': Deprecated");
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test6109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6109");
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
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test6110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6110");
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
        java.lang.String str19 = option8.getValue("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String[] strArray20 = option8.getValues();
        int int21 = option8.getArgs();
        char char22 = option8.getValueSeparator();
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
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str19, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(strArray20);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 10 + "'", int21 == 10);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '\000' + "'", char22 == '\000');
    }

    @Test
    public void test6111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6111");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setDescription("Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder0.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setDescription("[ Option Deprecated  ::  :: class org.apache.commons.cli.Option$Builder ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = builder6.get();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(deprecatedAttributes7);
    }

    @Test
    public void test6112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6112");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder2.longOpt("");
        org.apache.commons.cli.Option.Builder builder6 = builder4.argName("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder7 = builder6.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder6.longOpt("");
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
    public void test6113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6113");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes1 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str2 = deprecatedAttributes1.getDescription();
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated(deprecatedAttributes1);
        org.apache.commons.cli.Option.Builder builder5 = builder0.required(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(deprecatedAttributes1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test6114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6114");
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
        boolean boolean16 = option8.hasValueSeparator();
        option8.setDescription("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        java.lang.String str19 = option8.getDescription();
        java.lang.String str20 = option8.getDescription();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes21 = option8.getDeprecated();
        boolean boolean22 = option8.hasArgs();
        java.lang.String str23 = option8.getOpt();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str19, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str20, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(deprecatedAttributes21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNull(str23);
    }

    @Test
    public void test6115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6115");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setLongOpt("Deprecated");
        java.lang.String str11 = option8.toString();
        boolean boolean12 = option8.isValuesEmpty();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str11, "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test6116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6116");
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
        boolean boolean18 = option8.hasValueSeparator();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean20 = option8.addValue("[ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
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
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str12, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test6117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6117");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder4 = builder0.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder6.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder6.desc("Option 'null''': Deprecated");
        org.apache.commons.cli.Option.Builder builder11 = builder6.required();
        org.apache.commons.cli.Option.Builder builder13 = builder11.since("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test6118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6118");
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
        option8.clearValues();
        boolean boolean22 = option8.hasArg();
        option8.setOptionalArg(true);
        boolean boolean25 = option8.hasArgs();
        java.lang.String str26 = option8.getValue();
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNull(str26);
    }

    @Test
    public void test6119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6119");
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
        java.util.List<java.lang.String> strList18 = option8.getValuesList();
        boolean boolean19 = option8.hasArg();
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
        org.junit.Assert.assertNotNull(strList18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test6120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6120");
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
        java.lang.String str63 = option8.toString();
        option8.setDescription("Deprecated for removal since Deprecated");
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
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str63, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test6121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6121");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes1 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str2 = deprecatedAttributes1.getDescription();
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated(deprecatedAttributes1);
        java.lang.String str4 = deprecatedAttributes1.toString();
        java.lang.String str5 = deprecatedAttributes1.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(deprecatedAttributes1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "Deprecated" + "'", str4, "Deprecated");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test6122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6122");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder6 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder8 = builder6.argName("Deprecated");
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
    public void test6123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6123");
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
        option20.setValueSeparator('a');
        option20.setOptionalArg(false);
        boolean boolean34 = option20.hasArg();
        option20.setRequired(false);
        boolean boolean37 = option20.hasArg();
        option20.setArgName("Option 'null''[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]': Deprecated");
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
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
    }

    @Test
    public void test6124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6124");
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
        option20.setLongOpt("hi!");
        java.lang.String str35 = option20.getValue("Option 'null''': Deprecated");
        option20.setRequired(true);
        java.lang.String str38 = option20.getLongOpt();
        option20.clearValues();
        boolean boolean40 = option20.hasArgs();
        boolean boolean41 = option20.hasArgName();
        java.lang.String str42 = option20.getDescription();
        java.lang.String str43 = option20.getArgName();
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
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "Option 'null''': Deprecated" + "'", str35, "Option 'null''': Deprecated");
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "hi!" + "'", str38, "hi!");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNull(str42);
        org.junit.Assert.assertNull(str43);
    }

    @Test
    public void test6125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6125");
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
        boolean boolean36 = option8.isDeprecated();
        boolean boolean37 = option8.hasArgs();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes38 = option8.getDeprecated();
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
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes38);
    }

    @Test
    public void test6126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6126");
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
        boolean boolean14 = option8.hasArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter15 = option8.getConverter();
        option8.setOptionalArg(true);
        option8.setValueSeparator('=');
        option8.clearValues();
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(wildcardConverter15);
    }

    @Test
    public void test6127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6127");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder4 = builder3.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter6 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder7 = builder4.converter(fileConverter6);
        org.apache.commons.cli.Option.Builder builder8 = builder2.converter(fileConverter6);
        org.apache.commons.cli.Option.Builder builder9 = builder2.required();
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder10.since("[ Option null  Deprecated[ARG...] :: hi! :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder13 = builder12.valueSeparator();
        org.apache.commons.cli.Option.Builder builder15 = builder12.valueSeparator('\000');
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
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test6128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6128");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder1.valueSeparator('\000');
        org.apache.commons.cli.Option.Builder builder5 = builder1.valueSeparator();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder6.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder6.setDescription("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes11 = builder10.get();
        boolean boolean12 = deprecatedAttributes11.isForRemoval();
        boolean boolean13 = deprecatedAttributes11.isForRemoval();
        java.lang.String str14 = deprecatedAttributes11.getDescription();
        org.apache.commons.cli.Option.Builder builder15 = builder1.deprecated(deprecatedAttributes11);
        java.lang.String str16 = deprecatedAttributes11.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(deprecatedAttributes11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str14, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test6129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6129");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder2.longOpt("");
        org.apache.commons.cli.Option.Builder builder6 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder7 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder8.desc("Option 'null''hi!': Deprecated");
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
    public void test6130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6130");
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
        java.lang.String str17 = option8.getValue((int) '\000');
        java.lang.String str18 = option8.getSince();
        int int19 = option8.getArgs();
        java.lang.String str21 = option8.getValue("[ Option null  Deprecated[ARG...] :: [ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ] :: class java.lang.String ]");
        boolean boolean22 = option8.requiresArg();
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
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 10 + "'", int19 == 10);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[ Option null  Deprecated[ARG...] :: [ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ] :: class java.lang.String ]" + "'", str21, "[ Option null  Deprecated[ARG...] :: [ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test6131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6131");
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
        option8.setArgs((int) '\000');
        boolean boolean16 = option8.hasArgs();
        option8.clearValues();
        boolean boolean18 = option8.hasArgName();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test6132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6132");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder4.setDescription("Option 'null''': Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder12 = builder4.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = builder4.get();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder15 = builder4.setSince("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder17 = builder4.setDescription("[ Option null hi![ARG...] :: null :: class org.apache.commons.cli.Converter$$Lambda/0x00000000340d5d38 ]");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder19 = builder4.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder21 = builder19.setDescription("Deprecated for removal: Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
    }

    @Test
    public void test6133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6133");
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
        java.lang.String str23 = option8.getDescription();
        char char24 = option8.getValueSeparator();
        char char25 = option8.getValueSeparator();
        java.lang.Object obj26 = option8.getType();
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
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '\000' + "'", char24 == '\000');
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '\000' + "'", char25 == '\000');
        org.junit.Assert.assertNotNull(obj26);
        org.junit.Assert.assertEquals(obj26.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj26), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj26), "class java.lang.String");
    }

    @Test
    public void test6134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6134");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.longOpt("");
        org.apache.commons.cli.Option option8 = builder5.get();
        option8.setOptionalArg(true);
        option8.setRequired(true);
        java.lang.String[] strArray13 = option8.getValues();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option8.getDeprecated();
        option8.setArgs((int) (short) 0);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertNull(strArray13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
    }

    @Test
    public void test6135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6135");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter3 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder4 = builder1.converter(fileConverter3);
        org.apache.commons.cli.Option.Builder builder6 = builder4.desc("[ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.apache.commons.cli.Option.Builder builder7 = builder6.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder7.required(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(fileConverter3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test6136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6136");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes15 = option8.getDeprecated();
        option8.setArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder19 = builder18.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder19.hasArg();
        org.apache.commons.cli.Option.Builder builder22 = builder20.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder23 = builder20.deprecated();
        org.apache.commons.cli.Option.Builder builder25 = builder23.longOpt("");
        org.apache.commons.cli.Option option26 = builder23.get();
        boolean boolean27 = option26.isDeprecated();
        option26.setArgName("Deprecated");
        boolean boolean30 = option26.hasLongOpt();
        java.lang.String str31 = option26.getSince();
        java.lang.String str33 = option26.getValue("Option 'null''': Deprecated");
        option26.clearValues();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter35 = option26.getConverter();
        java.lang.String str36 = option26.getSince();
        option8.setType((java.lang.Object) str36);
        org.apache.commons.cli.Option.Builder builder38 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder39 = builder38.hasArgs();
        org.apache.commons.cli.Option.Builder builder40 = builder39.valueSeparator();
        org.apache.commons.cli.Option.Builder builder41 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder42 = builder41.hasArgs();
        org.apache.commons.cli.Option.Builder builder43 = builder42.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter44 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder45 = builder42.converter(fileConverter44);
        org.apache.commons.cli.Option.Builder builder46 = builder40.converter(fileConverter44);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes47 = org.apache.commons.cli.DeprecatedAttributes.DEFAULT;
        java.lang.String str48 = deprecatedAttributes47.getDescription();
        boolean boolean49 = deprecatedAttributes47.isForRemoval();
        java.lang.String str50 = deprecatedAttributes47.getDescription();
        java.lang.String str51 = deprecatedAttributes47.getDescription();
        java.lang.String str52 = deprecatedAttributes47.getDescription();
        java.lang.String str53 = deprecatedAttributes47.getSince();
        org.apache.commons.cli.Option.Builder builder54 = builder40.deprecated(deprecatedAttributes47);
        org.apache.commons.cli.Option.Builder builder55 = builder54.hasArg();
        org.apache.commons.cli.Option.Builder builder57 = builder55.hasArg(false);
        org.apache.commons.cli.Option.Builder builder59 = builder57.since("[ Option Deprecated :: Deprecated :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder61 = builder59.hasArg(false);
        org.apache.commons.cli.Option.Builder builder63 = builder61.hasArg(true);
        boolean boolean64 = option8.equals((java.lang.Object) true);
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
        org.junit.Assert.assertNotNull(deprecatedAttributes15);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(option26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Option 'null''': Deprecated" + "'", str33, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(wildcardConverter35);
        org.junit.Assert.assertNull(str36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(fileConverter44);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(deprecatedAttributes47);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "" + "'", str48, "");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "" + "'", str50, "");
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "" + "'", str51, "");
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "" + "'", str52, "");
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "" + "'", str53, "");
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(builder57);
        org.junit.Assert.assertNotNull(builder59);
        org.junit.Assert.assertNotNull(builder61);
        org.junit.Assert.assertNotNull(builder63);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
    }

    @Test
    public void test6137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6137");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder2.longOpt("");
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test6138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6138");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setDescription("[ Option null hi! Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setDescription("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test6139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6139");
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
        java.io.File file70 = fileConverter60.apply("[ Option Deprecated  ::  :: class org.apache.commons.cli.Converter$$Lambda/0x00000000340d5d38 ]");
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
        org.junit.Assert.assertNotNull(file70);
        org.junit.Assert.assertEquals(file70.getParent(), "[ Option Deprecated  ::  :: class org.apache.commons.cli.Converter$$Lambda");
        org.junit.Assert.assertEquals(file70.toString(), "[ Option Deprecated  ::  :: class org.apache.commons.cli.Converter$$Lambda\\0x00000000340d5d38 ]");
    }

    @Test
    public void test6140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6140");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.since("");
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArg(true);
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("Option 'null''Deprecated': Deprecated");
        org.apache.commons.cli.Option.Builder builder9 = builder8.required();
        org.apache.commons.cli.Option.Builder builder11 = builder8.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder13 = builder11.valueSeparator('#');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test6141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6141");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null [ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ] Deprecated[ARG...] :: null :: class java.lang.String ]", "Option 'null''Deprecated for removal: [ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test6142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6142");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setSince("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = builder6.get();
        boolean boolean8 = deprecatedAttributes7.isForRemoval();
        java.lang.String str9 = deprecatedAttributes7.toString();
        java.lang.String str10 = deprecatedAttributes7.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(deprecatedAttributes7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Deprecated" + "'", str9, "Deprecated");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test6143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6143");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated[ARG...] :: null :: class java.lang.String ]", true, "[ Option null  Deprecated[ARG...] :: [ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test6144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6144");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.since("hi!");
        org.apache.commons.cli.Option.Builder builder5 = builder2.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder2.valueSeparator();
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArg();
        org.apache.commons.cli.Option.Builder builder11 = builder9.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder12 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder12.longOpt("");
        org.apache.commons.cli.Option option15 = builder12.get();
        boolean boolean16 = option15.isDeprecated();
        option15.setArgs((int) '4');
        boolean boolean19 = option15.requiresArg();
        boolean boolean20 = option15.hasLongOpt();
        option15.setValueSeparator('\000');
        boolean boolean23 = option15.acceptsArg();
        org.apache.commons.cli.Option.Builder builder24 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder25 = builder24.hasArgs();
        org.apache.commons.cli.Option.Builder builder26 = builder25.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter27 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder28 = builder26.converter(fileConverter27);
        option15.setConverter(fileConverter27);
        org.apache.commons.cli.Option.Builder builder30 = builder6.converter(fileConverter27);
        org.apache.commons.cli.Option.Builder builder31 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder32 = builder31.hasArg();
        org.apache.commons.cli.Option.Builder builder34 = builder31.longOpt("Deprecated for removal");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder35 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder37 = builder35.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder39 = builder37.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder41 = builder39.setSince("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes42 = builder41.get();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder44 = builder41.setSince("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder46 = builder44.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes47 = builder44.get();
        boolean boolean48 = deprecatedAttributes47.isForRemoval();
        org.apache.commons.cli.Option.Builder builder49 = builder31.deprecated(deprecatedAttributes47);
        org.apache.commons.cli.Option.Builder builder51 = builder49.required(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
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
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(fileConverter27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(deprecatedAttributes42);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(deprecatedAttributes47);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(builder51);
    }

    @Test
    public void test6145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6145");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        option4.setOptionalArg(true);
        boolean boolean7 = option4.requiresArg();
        boolean boolean8 = option4.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter9 = option4.getConverter();
        option4.setValueSeparator('#');
        java.lang.String str12 = option4.getOpt();
        boolean boolean13 = option4.isDeprecated();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardConverter9);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Deprecated" + "'", str12, "Deprecated");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test6146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6146");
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
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option8.getConverter();
        java.lang.Object obj17 = option8.clone();
        java.lang.String str18 = option8.getKey();
        java.lang.String str19 = option8.getKey();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter20 = option8.getConverter();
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
        org.junit.Assert.assertNotNull(wildcardConverter16);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertNotNull(wildcardConverter20);
    }

    @Test
    public void test6147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6147");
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
        boolean boolean19 = option8.hasArgName();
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
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test6148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6148");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null Option 'null''Deprecated': Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", "Deprecated for removal since Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test6149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6149");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder2.longOpt("");
        org.apache.commons.cli.Option.Builder builder6 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder7 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option option9 = builder7.get();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
    }

    @Test
    public void test6150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6150");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder6.setSince("Deprecated since hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder8.setSince("Deprecated since [ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder12 = builder8.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = builder8.get();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
    }

    @Test
    public void test6151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6151");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated since hi!", "[ Option Deprecated ::  :: class java.lang.String ]", false, "[ Option Deprecated [ARG...] ::  :: class org.apache.commons.cli.Option ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Deprecated since hi!' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test6152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6152");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setDescription("Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder0.setDescription("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder0.setSince("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder6.setSince("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = builder8.get();
        java.lang.String str10 = deprecatedAttributes9.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(deprecatedAttributes9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str10, "[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test6153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6153");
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
        boolean boolean34 = option8.acceptsArg();
        boolean boolean35 = option8.hasArgName();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes36 = option8.getDeprecated();
        java.lang.String str37 = deprecatedAttributes36.toString();
        java.lang.String str38 = deprecatedAttributes36.getDescription();
        java.lang.String str39 = deprecatedAttributes36.getSince();
        boolean boolean40 = deprecatedAttributes36.isForRemoval();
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
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "Deprecated" + "'", str37, "Deprecated");
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "" + "'", str39, "");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test6154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6154");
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
        java.lang.String str22 = option8.getDescription();
        boolean boolean23 = option8.isRequired();
        boolean boolean24 = option8.isRequired();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes25 = option8.getDeprecated();
        java.lang.String str26 = deprecatedAttributes25.getSince();
        boolean boolean27 = deprecatedAttributes25.isForRemoval();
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
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test6155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6155");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setDescription("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = builder2.get();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder7 = builder2.setDescription("[ Option Deprecated  ::  :: class org.apache.commons.cli.Converter$$Lambda/0x00000000340d5d38 ]");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder9 = builder2.setSince("[ Option null  Deprecated[ARG...] :: [ Option null  Deprecated :: null :: class java.lang.String ] :: class org.apache.commons.cli.Option ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(deprecatedAttributes5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test6156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6156");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter3 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder4 = builder1.converter(fileConverter3);
        org.apache.commons.cli.Option.Builder builder6 = builder4.longOpt("Option 'null''': Deprecated");
        org.apache.commons.cli.Option.Builder builder8 = builder6.desc("[ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.apache.commons.cli.Option.Builder builder10 = builder6.hasArg(true);
        org.apache.commons.cli.Option.Builder builder12 = builder10.desc("[ Option null Option 'null''': Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(fileConverter3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test6157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6157");
        org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("Deprecated", true, "[ Option null Option 'null''Deprecated': Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Converter<?, ?> wildcardConverter4 = option3.getConverter();
        java.lang.String str5 = option3.getKey();
        boolean boolean6 = option3.hasValueSeparator();
        java.lang.String str7 = option3.getSince();
        java.util.List<java.lang.String> strList8 = option3.getValuesList();
        org.junit.Assert.assertNotNull(wildcardConverter4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Deprecated" + "'", str5, "Deprecated");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(strList8);
    }

    @Test
    public void test6158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6158");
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
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test6159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6159");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes15 = option8.getDeprecated();
        java.lang.String str16 = option8.toString();
        boolean boolean17 = option8.hasValueSeparator();
        option8.setOptionalArg(false);
        boolean boolean20 = option8.acceptsArg();
        boolean boolean21 = option8.hasArgs();
        java.lang.String str23 = option8.getValue("Deprecated for removal since [ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
        java.util.List<java.lang.String> strList24 = option8.getValuesList();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]" + "'", str16, "[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "Deprecated for removal since [ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]" + "'", str23, "Deprecated for removal since [ Option null hi! Deprecated[ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertNotNull(strList24);
    }

    @Test
    public void test6160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6160");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setSince("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setSince("");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder4.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder8 = builder4.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder10 = builder8.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder12 = builder8.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = builder8.get();
        boolean boolean14 = deprecatedAttributes13.isForRemoval();
        java.lang.String str15 = deprecatedAttributes13.getDescription();
        java.lang.String str16 = deprecatedAttributes13.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(deprecatedAttributes13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test6161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6161");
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
        option8.setDescription("");
        boolean boolean16 = option8.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes17 = option8.getDeprecated();
        java.lang.String[] strArray18 = option8.getValues();
        char char19 = option8.getValueSeparator();
        java.lang.String str21 = option8.getValue("Deprecated");
        org.apache.commons.cli.Option.Builder builder22 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder23 = builder22.hasArgs();
        org.apache.commons.cli.Option.Builder builder24 = builder23.hasArg();
        org.apache.commons.cli.Option.Builder builder26 = builder24.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder27 = builder24.deprecated();
        org.apache.commons.cli.Option.Builder builder29 = builder27.longOpt("");
        org.apache.commons.cli.Option option30 = builder27.get();
        option30.setLongOpt("Deprecated");
        java.lang.String str33 = option30.toDeprecatedString();
        option30.processValue("Option 'null''': Deprecated");
        option30.setValueSeparator('#');
        boolean boolean38 = option30.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            option8.setType((java.lang.Object) option30);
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
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str11, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes17);
        org.junit.Assert.assertNotNull(strArray18);
        org.junit.Assert.assertArrayEquals(strArray18, new java.lang.String[] { "Option 'null''': Deprecated" });
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '\000' + "'", char19 == '\000');
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Option 'null''': Deprecated" + "'", str21, "Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(option30);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Option 'null''Deprecated': Deprecated" + "'", str33, "Option 'null''Deprecated': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
    }

    @Test
    public void test6162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6162");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.isRequired();
        boolean boolean6 = option4.isDeprecated();
        int int7 = option4.getId();
        java.lang.String str8 = option4.toDeprecatedString();
        boolean boolean9 = option4.isRequired();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter10 = option4.getConverter();
        boolean boolean11 = option4.hasLongOpt();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 68 + "'", int7 == 68);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(wildcardConverter10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test6163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6163");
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
        option8.setValueSeparator('\000');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option8.getDeprecated();
        boolean boolean15 = option8.hasArgName();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test6164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6164");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder4 = builder2.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Option null hi![ARG...] :: null :: class org.apache.commons.cli.Converter$$Lambda/0x00000000340d5d38 ]");
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs((-2));
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test6165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6165");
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
        boolean boolean16 = option8.hasArgName();
        boolean boolean17 = option8.hasOptionalArg();
        option8.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder20 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder21 = builder20.hasArgs();
        org.apache.commons.cli.Option.Builder builder22 = builder21.hasArg();
        org.apache.commons.cli.Option.Builder builder24 = builder22.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder25 = builder22.deprecated();
        org.apache.commons.cli.Option.Builder builder27 = builder25.longOpt("");
        org.apache.commons.cli.Option option28 = builder25.get();
        boolean boolean29 = option28.isDeprecated();
        option28.setArgName("Deprecated");
        boolean boolean32 = option28.hasLongOpt();
        boolean boolean33 = option28.requiresArg();
        java.lang.String str34 = option28.getLongOpt();
        boolean boolean35 = option28.isRequired();
        java.lang.Object obj36 = option28.getType();
        option8.setType(obj36);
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(option28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "" + "'", str34, "");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(obj36);
        org.junit.Assert.assertEquals(obj36.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj36), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj36), "class java.lang.String");
    }

    @Test
    public void test6166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest12.test6166");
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
        option8.setRequired(true);
        boolean boolean15 = option8.hasLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(strArray12);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }
}

