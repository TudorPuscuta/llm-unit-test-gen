package org.apache.commons.cli;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class OptionRandoopTest2 {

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
    public void test1001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1001");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        option4.setOptionalArg(true);
        option4.setOptionalArg(true);
        char char9 = option4.getValueSeparator();
        boolean boolean10 = option4.acceptsArg();
        option4.setOptionalArg(true);
        boolean boolean13 = option4.hasValueSeparator();
        org.junit.Assert.assertTrue("'" + char9 + "' != '" + '\000' + "'", char9 == '\000');
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test1002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1002");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder5 = builder4.valueSeparator();
        org.apache.commons.cli.Option.Builder builder7 = builder4.longOpt("Deprecated");
        org.apache.commons.cli.Option.Builder builder9 = builder4.since("Option 'null''': Deprecated");
        org.apache.commons.cli.Option.Builder builder11 = builder4.longOpt("hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder13 = builder4.option("Option 'null''Deprecated': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''Deprecated': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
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
    public void test1003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1003");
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
    }

    @Test
    public void test1004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1004");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder1.valueSeparator();
        org.apache.commons.cli.Converter<java.io.File, java.lang.NullPointerException> fileConverter3 = org.apache.commons.cli.Converter.FILE;
        org.apache.commons.cli.Option.Builder builder4 = builder1.converter(fileConverter3);
        org.apache.commons.cli.Option.Builder builder6 = builder1.numberOfArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder8 = builder6.required(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(fileConverter3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test1005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1005");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        boolean boolean5 = option4.hasArg();
        boolean boolean6 = option4.hasLongOpt();
        boolean boolean7 = option4.isValuesEmpty();
        boolean boolean8 = option4.requiresArg();
        boolean boolean9 = option4.hasValueSeparator();
        option4.clearValues();
        java.lang.String str11 = option4.getDescription();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test1006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1006");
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
        option8.setValueSeparator('a');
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
    public void test1007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1007");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder5 = builder0.required(false);
        org.apache.commons.cli.Option.Builder builder6 = builder5.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test1008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1008");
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
        boolean boolean16 = option8.hasOptionalArg();
        java.lang.String str17 = option8.getOpt();
        java.lang.String str18 = option8.toDeprecatedString();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Option 'null''': Deprecated" + "'", str18, "Option 'null''': Deprecated");
    }

    @Test
    public void test1009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1009");
        org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Deprecated", "", false, "");
        option4.setOptionalArg(true);
        option4.setDescription("[ Option null Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]");
        boolean boolean9 = option4.requiresArg();
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test1010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1010");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null Option 'null''Deprecated': Deprecated Deprecated[ARG...] :: null :: class java.lang.String ]", true, "Deprecated for removal since Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1011");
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
    }

    @Test
    public void test1012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1012");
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
        java.lang.String str24 = deprecatedAttributes22.getSince();
        boolean boolean25 = deprecatedAttributes22.isForRemoval();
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
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "hi!" + "'", str24, "hi!");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test1013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1013");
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
        java.lang.String str20 = deprecatedAttributes19.getDescription();
        boolean boolean21 = deprecatedAttributes19.isForRemoval();
        java.lang.Class<?> wildcardClass22 = deprecatedAttributes19.getClass();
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
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1014");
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
        option8.setOptionalArg(false);
        option8.clearValues();
        option8.clearValues();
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
    public void test1015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1015");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setForRemoval(true);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder2.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder2.setForRemoval(false);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = builder6.get();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(deprecatedAttributes7);
    }

    @Test
    public void test1016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1016");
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
        java.lang.String str18 = option8.getValue((int) (short) 100);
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
        option8.setConverter(fileConverter31);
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
        org.junit.Assert.assertNull(str18);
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
    }

    @Test
    public void test1017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1017");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder0 = org.apache.commons.cli.DeprecatedAttributes.builder();
        org.apache.commons.cli.DeprecatedAttributes.Builder builder2 = builder0.setDescription("Deprecated");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder4 = builder0.setDescription("hi!");
        org.apache.commons.cli.DeprecatedAttributes.Builder builder6 = builder0.setSince("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test1018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1018");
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
        option8.setArgName("[ Option null  Deprecated[ARG...] :: null :: class java.lang.String ]");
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
    public void test1019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1019");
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
        java.lang.String str15 = option8.getSince();
        boolean boolean16 = option8.acceptsArg();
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
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test1020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1020");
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
        java.lang.String str17 = option8.getValue(52);
        char char18 = option8.getValueSeparator();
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
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '\000' + "'", char18 == '\000');
    }

    @Test
    public void test1021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1021");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder2 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder2.longOpt("");
        org.apache.commons.cli.Option.Builder builder6 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder7 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.valueSeparator();
        org.apache.commons.cli.Option option9 = builder7.get();
        option9.processValue("[ Option Deprecated  ::  :: class java.lang.String ]");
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
    public void test1022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1022");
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
        option8.clearValues();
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
    }

    @Test
    public void test1023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1023");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.since("");
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArg(true);
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("Option 'null''Deprecated': Deprecated");
        org.apache.commons.cli.Option.Builder builder10 = builder6.longOpt("");
        org.apache.commons.cli.Option.Builder builder12 = builder10.desc("");
        org.apache.commons.cli.Option.Builder builder14 = builder10.hasArg(true);
        org.apache.commons.cli.Option.Builder builder15 = builder10.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test1024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionRandoopTest2.test1024");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes17 = option8.getDeprecated();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes17);
    }
}

