package org.apache.commons.cli;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class OptionsRandoopTest1 {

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
            System.out.format("%n%s%n", "OptionsRandoopTest1.test501");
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
        java.util.Collection<org.apache.commons.cli.Option> optionCollection38 = optionGroup32.getOptions();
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
        org.junit.Assert.assertNotNull(optionCollection38);
    }

    @Test
    public void test502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test502");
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
        int int15 = option10.getId();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 91 + "'", int15 == 91);
    }

    @Test
    public void test503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test503");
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
        java.lang.String str16 = option10.getValue("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        char char17 = option10.getValueSeparator();
        boolean boolean18 = option10.hasLongOpt();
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]" + "'", str16, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '\000' + "'", char17 == '\000');
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test504");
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
        java.lang.Object obj16 = option10.getType();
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
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "class java.lang.String");
    }

    @Test
    public void test505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test505");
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
        optionGroup11.setRequired(false);
        org.apache.commons.cli.OptionGroup optionGroup21 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str22 = optionGroup21.getSelected();
        java.lang.String str23 = optionGroup21.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection24 = optionGroup21.getOptions();
        org.apache.commons.cli.Option.Builder builder25 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder27 = builder25.argName("");
        org.apache.commons.cli.Option.Builder builder29 = builder27.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder30 = builder29.hasArgs();
        org.apache.commons.cli.Option.Builder builder32 = builder29.hasArg(true);
        org.apache.commons.cli.Option.Builder builder34 = builder29.longOpt("[]");
        org.apache.commons.cli.Option option35 = builder29.build();
        boolean boolean36 = option35.isRequired();
        optionGroup21.setSelected(option35);
        java.lang.String str38 = option35.getDescription();
        org.apache.commons.cli.OptionGroup optionGroup39 = optionGroup11.addOption(option35);
        java.lang.String str40 = option35.getOpt();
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
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
        org.junit.Assert.assertNotNull(optionCollection24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(option35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertNotNull(optionGroup39);
        org.junit.Assert.assertNull(str40);
    }

    @Test
    public void test506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test506");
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
        option10.processValue("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        char char16 = option10.getValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '\000' + "'", char16 == '\000');
    }

    @Test
    public void test507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test507");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test508");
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
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test509");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("");
        org.apache.commons.cli.Option option10 = builder7.build();
        org.apache.commons.cli.Option.Builder builder12 = builder7.valueSeparator('4');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test510");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.requiresArg();
        java.lang.String str12 = option10.getSince();
        boolean boolean13 = option10.hasArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test511");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test512");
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
        boolean boolean16 = option10.isDeprecated();
        java.lang.String str17 = option10.getArgName();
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
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test513");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("hi!", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test514");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder8.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder12 = builder8.numberOfArgs(91);
        org.apache.commons.cli.Option.Builder builder13 = builder8.deprecated();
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
    public void test515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test515");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(strCollection3);
    }

    @Test
    public void test516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test516");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[--hi!]", "[--[]]", true, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test517");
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
        org.apache.commons.cli.Converter<?, ?> wildcardConverter40 = option15.getConverter();
        java.lang.Object obj41 = option15.getType();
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
        org.junit.Assert.assertNotNull(wildcardConverter40);
        org.junit.Assert.assertNotNull(obj41);
        org.junit.Assert.assertEquals(obj41.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj41), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj41), "class java.lang.String");
    }

    @Test
    public void test518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test518");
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
        org.apache.commons.cli.Option option19 = options17.getOption("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options24 = options17.addOption("[--hi!]", "[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]", false, "[]");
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
        org.junit.Assert.assertNull(option19);
    }

    @Test
    public void test519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test519");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null [][ARG...] :: null :: class java.lang.String ]", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test520");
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
        java.lang.String[] strArray15 = option10.getValues();
        boolean boolean16 = option10.hasLongOpt();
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(strArray15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test521");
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
        boolean boolean22 = options0.hasOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options25 = options0.addOption("[]", "");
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test522");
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
        boolean boolean17 = option10.hasOptionalArg();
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
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(strList15);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(wildcardConverter18);
    }

    @Test
    public void test523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test523");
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
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test524");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs(1);
        org.apache.commons.cli.Option.Builder builder12 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder13 = builder7.deprecated();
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
    public void test525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test525");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder9 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder11 = builder9.longOpt("[--[]]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test526");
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
        boolean boolean20 = options0.hasShortOption("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection21 = options0.getOptionGroups();
        boolean boolean23 = options0.hasShortOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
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
        org.junit.Assert.assertNotNull(optionGroupCollection21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test527");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.lang.String str3 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection8 = optionGroup0.getOptions();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[]" + "'", str3, "[]");
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertNotNull(optionCollection8);
    }

    @Test
    public void test528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test528");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        boolean boolean2 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        java.lang.String str4 = optionGroup0.getSelected();
        boolean boolean5 = optionGroup0.isRequired();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(strCollection3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test529");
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
        java.lang.String str15 = option10.getSince();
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
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test530");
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
        java.lang.String str36 = options35.toString();
        java.util.List<java.lang.String> strList38 = options35.getMatchingOptions("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        boolean boolean40 = options35.hasShortOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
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
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]" + "'", str36, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(strList38);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test531");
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
        option10.clearValues();
        boolean boolean17 = option10.hasOptionalArg();
        boolean boolean18 = option10.hasArgName();
        java.lang.String str19 = option10.toString();
        org.apache.commons.cli.OptionGroup optionGroup20 = new org.apache.commons.cli.OptionGroup();
        boolean boolean21 = optionGroup20.isRequired();
        boolean boolean22 = optionGroup20.isRequired();
        java.util.Collection<java.lang.String> strCollection23 = optionGroup20.getNames();
        boolean boolean24 = optionGroup20.isSelected();
        boolean boolean25 = option10.equals((java.lang.Object) optionGroup20);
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str19, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(strCollection23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test532");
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
        option10.processValue("[]");
        option10.setArgs(91);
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
    public void test533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test533");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.List<?> wildcardList2 = options0.getRequiredOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection3 = options0.getOptionGroups();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(wildcardList2);
        org.junit.Assert.assertNotNull(optionGroupCollection3);
    }

    @Test
    public void test534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test534");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArg();
        org.apache.commons.cli.Option.Builder builder5 = builder2.hasArg(false);
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator('4');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test535");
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
        boolean boolean15 = options8.hasLongOption("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection16 = options8.getOptionGroups();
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
        org.junit.Assert.assertNotNull(optionGroupCollection16);
    }

    @Test
    public void test536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test536");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.lang.String str3 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        boolean boolean6 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str9 = optionGroup0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[]" + "'", str3, "[]");
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "[]" + "'", str9, "[]");
    }

    @Test
    public void test537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test537");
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
        java.lang.String str20 = option10.toDeprecatedString();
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
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
    }

    @Test
    public void test538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test538");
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
        option23.setArgName("hi!");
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
    public void test539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test539");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        java.lang.Object obj12 = option10.clone();
        java.lang.String str13 = option10.getLongOpt();
        boolean boolean14 = option10.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test540");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test541");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        org.apache.commons.cli.Option option3 = options0.getOption("hi!");
        boolean boolean5 = options0.hasLongOption("[--[]]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options10 = options0.addRequiredOption("", "[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]", false, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNull(option3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test542");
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
        boolean boolean15 = options8.hasLongOption("hi!");
        java.util.List<org.apache.commons.cli.Option> optionList16 = options8.helpOptions();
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
        org.junit.Assert.assertNotNull(optionList16);
    }

    @Test
    public void test543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test543");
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
        java.lang.String str15 = option10.getOpt();
        boolean boolean16 = option10.hasArgs();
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
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test544");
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
        boolean boolean29 = option28.isRequired();
        boolean boolean30 = option28.isValuesEmpty();
        boolean boolean31 = option28.acceptsArg();
        java.lang.String str32 = option28.getOpt();
        org.apache.commons.cli.OptionGroup optionGroup33 = options17.getOptionGroup(option28);
        option28.setDescription("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        java.util.List<java.lang.String> strList36 = option28.getValuesList();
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
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNull(str32);
        org.junit.Assert.assertNull(optionGroup33);
        org.junit.Assert.assertNotNull(strList36);
    }

    @Test
    public void test545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test545");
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
        java.lang.String str12 = options4.toString();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options17 = options4.addOption("[ Option null [][ARG...] :: null :: class java.lang.String ]", "[--[]]", false, "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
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
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test546");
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
        java.lang.String str38 = option34.getLongOpt();
        java.lang.String str40 = option34.getValue("[]");
        org.apache.commons.cli.OptionGroup optionGroup41 = optionGroup18.addOption(option34);
        java.lang.String str42 = optionGroup18.toString();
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
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "[]" + "'", str38, "[]");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "[]" + "'", str40, "[]");
        org.junit.Assert.assertNotNull(optionGroup41);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "[--[]]" + "'", str42, "[--[]]");
    }

    @Test
    public void test547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test547");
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
        boolean boolean21 = option10.hasOptionalArg();
        java.lang.String[] strArray22 = option10.getValues();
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
        org.junit.Assert.assertNull(strArray22);
    }

    @Test
    public void test548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test548");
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
            org.apache.commons.cli.Option.Builder builder14 = builder12.option("[ Option null [] [ARG] :: null :: class java.lang.String ]");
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
    }

    @Test
    public void test549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test549");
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
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options15 = options4.addOption("[ Options: [ short {} ] [ long {} ]", false, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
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
        org.junit.Assert.assertNotNull(wildcardList9);
        org.junit.Assert.assertNull(option11);
    }

    @Test
    public void test550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test550");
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
        java.lang.String str23 = option10.toDeprecatedString();
        java.lang.String str24 = option10.getLongOpt();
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
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[]" + "'", str24, "[]");
    }

    @Test
    public void test551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test551");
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
            org.apache.commons.cli.Option option14 = builder13.build();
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
    public void test552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test552");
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
        java.util.List<java.lang.String> strList17 = option10.getValuesList();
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
    public void test553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test553");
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
        java.util.Collection<org.apache.commons.cli.Option> optionCollection13 = options8.getOptions();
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
        org.junit.Assert.assertNotNull(optionCollection13);
    }

    @Test
    public void test554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test554");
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
        int int22 = option15.getArgs();
        boolean boolean23 = option15.isValuesEmpty();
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
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 1 + "'", int22 == 1);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test555");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[--hi!]", "[--[]]", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test556");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(strCollection3);
    }

    @Test
    public void test557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test557");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = null;
        org.apache.commons.cli.Option.Builder builder8 = builder2.deprecated(deprecatedAttributes7);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder2.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder11 = builder2.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test558");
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
        java.lang.String str16 = option10.getValue("[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]");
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
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]" + "'", str16, "[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test559");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.lang.String str4 = optionGroup0.toString();
        boolean boolean5 = optionGroup0.isSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test560");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        org.apache.commons.cli.Option option3 = options0.getOption("hi!");
        boolean boolean5 = options0.hasOption("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNull(option3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test561");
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
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option16 = builder10.get();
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
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test562");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", "[--hi!]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test563");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        boolean boolean2 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        java.lang.String str4 = optionGroup0.getSelected();
        optionGroup0.setRequired(true);
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("");
        org.apache.commons.cli.Option.Builder builder11 = builder9.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder11.hasArg(true);
        org.apache.commons.cli.Option.Builder builder16 = builder11.longOpt("[]");
        org.apache.commons.cli.Option option17 = builder11.build();
        option17.setArgs((int) ' ');
        optionGroup0.setSelected(option17);
        optionGroup0.setRequired(true);
        boolean boolean23 = optionGroup0.isSelected();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(strCollection3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test564");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.hasArgs();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter14 = option10.getConverter();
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
        org.junit.Assert.assertNotNull(wildcardConverter14);
    }

    @Test
    public void test565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test565");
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
            org.apache.commons.cli.Options options39 = options4.addOption("", "hi!");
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
    public void test566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test566");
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
        boolean boolean16 = option10.acceptsArg();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test567");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        java.lang.String str16 = option15.getValue();
        option15.clearValues();
        boolean boolean18 = option15.hasArgName();
        org.apache.commons.cli.OptionGroup optionGroup19 = optionGroup0.addOption(option15);
        java.lang.Class<?> wildcardClass20 = optionGroup0.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(optionGroup19);
        org.junit.Assert.assertNotNull(wildcardClass20);
    }

    @Test
    public void test568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test568");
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
        boolean boolean23 = options15.hasLongOption("[ Options: [ short {} ] [ long {} ]");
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
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test569");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        boolean boolean13 = option10.hasLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option10.getDeprecated();
        java.lang.String[] strArray15 = option10.getValues();
        option10.processValue("[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(deprecatedAttributes14);
        org.junit.Assert.assertNull(strArray15);
    }

    @Test
    public void test570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test570");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        boolean boolean2 = options0.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection3 = options0.getOptionGroups();
        boolean boolean5 = options0.hasLongOption("[--[]]");
        boolean boolean7 = options0.hasOption("[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test571");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.desc("");
        org.apache.commons.cli.Option.Builder builder6 = builder3.valueSeparator();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option7 = builder3.get();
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
    public void test572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test572");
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
        java.lang.String str21 = option10.getLongOpt();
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
    }

    @Test
    public void test573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test573");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        java.lang.String str12 = option10.getOpt();
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder17.hasArg(true);
        org.apache.commons.cli.Option.Builder builder22 = builder17.longOpt("[]");
        org.apache.commons.cli.Option option23 = builder17.build();
        option23.setArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder26 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder28 = builder26.argName("");
        org.apache.commons.cli.Option.Builder builder29 = builder26.deprecated();
        org.apache.commons.cli.Option.Builder builder30 = builder29.deprecated();
        org.apache.commons.cli.Option.Builder builder31 = builder29.required();
        boolean boolean32 = option23.equals((java.lang.Object) builder29);
        char char33 = option23.getValueSeparator();
        java.lang.String str34 = option23.getArgName();
        java.lang.String str36 = option23.getValue("[ Options: [ short {} ] [ long {} ]");
        option23.setArgName("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        // The following exception was thrown during execution in test generation
        try {
            option10.setType((java.lang.Object) option23);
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
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '\000' + "'", char33 == '\000');
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "" + "'", str34, "");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str36, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test574");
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
        java.util.Collection<org.apache.commons.cli.Option> optionCollection29 = options8.getOptions();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options32 = options8.addOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", "[--hi!]");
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
        org.junit.Assert.assertNotNull(optionCollection29);
    }

    @Test
    public void test575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test575");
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
        org.apache.commons.cli.Options options22 = new org.apache.commons.cli.Options();
        java.lang.String str23 = options22.toString();
        java.util.List<org.apache.commons.cli.Option> optionList24 = options22.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList25 = options22.helpOptions();
        org.apache.commons.cli.Options options26 = new org.apache.commons.cli.Options();
        java.lang.String str27 = options26.toString();
        java.util.List<org.apache.commons.cli.Option> optionList28 = options26.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList29 = options26.helpOptions();
        org.apache.commons.cli.Options options30 = options22.addOptions(options26);
        java.util.List<?> wildcardList31 = options26.getRequiredOptions();
        boolean boolean33 = options26.hasShortOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Options options34 = options4.addOptions(options26);
        boolean boolean36 = options34.hasShortOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        java.util.List<org.apache.commons.cli.Option> optionList37 = options34.helpOptions();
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
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str23, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList24);
        org.junit.Assert.assertNotNull(optionList25);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str27, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList28);
        org.junit.Assert.assertNotNull(optionList29);
        org.junit.Assert.assertNotNull(options30);
        org.junit.Assert.assertNotNull(wildcardList31);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(options34);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(optionList37);
    }

    @Test
    public void test576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test576");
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
        option21.setOptionalArg(true);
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
    public void test577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test577");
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
    }

    @Test
    public void test578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test578");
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
        boolean boolean17 = options8.hasLongOption("[]");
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
    }

    @Test
    public void test579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test579");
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
        boolean boolean16 = option10.hasOptionalArg();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test580");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder4.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder9 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test581");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", "[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test582");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        boolean boolean2 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        boolean boolean4 = optionGroup0.isSelected();
        java.lang.String str5 = optionGroup0.toString();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(strCollection3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[]" + "'", str5, "[]");
    }

    @Test
    public void test583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test583");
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
        boolean boolean28 = option21.hasArgs();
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
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test584");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.numberOfArgs(100);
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
    public void test585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test585");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.argName("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[]");
        org.apache.commons.cli.Option option15 = builder9.build();
        java.lang.String str16 = option15.getValue();
        option15.clearValues();
        boolean boolean18 = option15.hasArgName();
        org.apache.commons.cli.OptionGroup optionGroup19 = optionGroup0.addOption(option15);
        boolean boolean20 = optionGroup0.isRequired();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(optionGroup19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test586");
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
        org.apache.commons.cli.Option.Builder builder16 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder18 = builder16.argName("");
        org.apache.commons.cli.Option.Builder builder20 = builder18.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder21 = builder20.hasArgs();
        org.apache.commons.cli.Option.Builder builder23 = builder20.hasArg(true);
        org.apache.commons.cli.Option.Builder builder25 = builder20.longOpt("[]");
        org.apache.commons.cli.Option option26 = builder20.build();
        option26.setArgs((int) ' ');
        int int29 = option26.getId();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes30 = option26.getDeprecated();
        org.apache.commons.cli.OptionGroup optionGroup31 = options15.getOptionGroup(option26);
        boolean boolean33 = options15.hasLongOption("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        boolean boolean35 = options15.hasShortOption("hi!");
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
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(option26);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 91 + "'", int29 == 91);
        org.junit.Assert.assertNull(deprecatedAttributes30);
        org.junit.Assert.assertNull(optionGroup31);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test587");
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
        org.apache.commons.cli.Option option25 = options23.getOption("[]");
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
        org.junit.Assert.assertNull(option25);
    }

    @Test
    public void test588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test588");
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
        option10.setDescription("");
        option10.setValueSeparator(' ');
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
    }

    @Test
    public void test589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test589");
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
        boolean boolean56 = options54.hasLongOption("[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]");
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
    public void test590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test590");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        java.lang.String str13 = option10.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null [][ARG...] :: null :: class java.lang.String ]" + "'", str13, "[ Option null [][ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test591");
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
        java.lang.String str15 = option10.getValue();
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
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test592");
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
        java.lang.String str16 = option10.getValue("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        char char17 = option10.getValueSeparator();
        option10.clearValues();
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]" + "'", str16, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '\000' + "'", char17 == '\000');
    }

    @Test
    public void test593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test593");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder0.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(false);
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
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test594");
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
        java.lang.String str29 = options8.toString();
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
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str29, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test595");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.lang.String str2 = optionGroup0.getSelected();
        optionGroup0.setRequired(true);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        optionGroup0.setRequired(true);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNotNull(optionCollection5);
    }

    @Test
    public void test596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test596");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder4.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder10 = builder4.required(true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option11 = builder4.get();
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
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test597");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        org.apache.commons.cli.Option option4 = options0.getOption("");
        java.util.List<java.lang.String> strList6 = options0.getMatchingOptions("[ Options: [ short {} ] [ long {} ]");
        boolean boolean8 = options0.hasLongOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Options options9 = new org.apache.commons.cli.Options();
        java.lang.String str10 = options9.toString();
        java.util.List<org.apache.commons.cli.Option> optionList11 = options9.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList12 = options9.helpOptions();
        org.apache.commons.cli.Options options13 = new org.apache.commons.cli.Options();
        java.lang.String str14 = options13.toString();
        java.util.List<org.apache.commons.cli.Option> optionList15 = options13.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList16 = options13.helpOptions();
        org.apache.commons.cli.Options options17 = options9.addOptions(options13);
        boolean boolean19 = options17.hasShortOption("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection20 = options17.getOptionGroups();
        boolean boolean22 = options17.hasShortOption("[]");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection23 = options17.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection24 = options17.getOptions();
        org.apache.commons.cli.Options options25 = options0.addOptions(options17);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection26 = options17.getOptionGroups();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertNotNull(strList6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str10, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList11);
        org.junit.Assert.assertNotNull(optionList12);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str14, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList15);
        org.junit.Assert.assertNotNull(optionList16);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(optionCollection23);
        org.junit.Assert.assertNotNull(optionCollection24);
        org.junit.Assert.assertNotNull(options25);
        org.junit.Assert.assertNotNull(optionGroupCollection26);
    }

    @Test
    public void test598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test598");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[--hi!]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test599");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder6 = builder4.longOpt("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder7 = builder6.deprecated();
        org.apache.commons.cli.Option option8 = builder7.get();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
    }

    @Test
    public void test600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test600");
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
        boolean boolean33 = optionGroup0.isRequired();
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
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test601");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder12.argName("hi!");
        org.apache.commons.cli.Option.Builder builder16 = builder14.valueSeparator('\000');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder18 = builder14.option("[ Option null [] [ARG] :: null :: class java.lang.String ]");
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
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test602");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        boolean boolean13 = option10.hasLongOpt();
        java.lang.String[] strArray14 = option10.getValues();
        option10.processValue("hi!");
        java.lang.Object obj17 = option10.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(strArray14);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
    }

    @Test
    public void test603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test603");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.lang.String str3 = optionGroup0.toString();
        java.lang.String str4 = optionGroup0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[]" + "'", str3, "[]");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
    }

    @Test
    public void test604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test604");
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
        option10.setLongOpt("[--[]]");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean22 = option10.addValue("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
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
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test605");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isSelected();
        java.lang.String str2 = optionGroup0.toString();
        java.lang.String str3 = optionGroup0.toString();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[]" + "'", str2, "[]");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[]" + "'", str3, "[]");
    }

    @Test
    public void test606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test606");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test607");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        org.apache.commons.cli.Option option4 = options0.getOption("");
        java.lang.String str5 = options0.toString();
        boolean boolean7 = options0.hasLongOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        java.util.List<java.lang.String> strList9 = options0.getMatchingOptions("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strList9);
    }

    @Test
    public void test608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test608");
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
        option10.setRequired(true);
        java.lang.String[] strArray19 = option10.getValues();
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
        org.junit.Assert.assertNull(strArray19);
    }

    @Test
    public void test609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test609");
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
        option10.setLongOpt("");
        boolean boolean22 = option10.hasArgs();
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test610");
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
        option10.setDescription("hi!");
        option10.setOptionalArg(true);
        boolean boolean19 = option10.hasArgName();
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test611");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        org.apache.commons.cli.Option option4 = null;
        optionGroup0.setSelected(option4);
        java.lang.String str6 = optionGroup0.getSelected();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test612");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        boolean boolean2 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        java.lang.String str4 = optionGroup0.getSelected();
        optionGroup0.setRequired(true);
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("");
        org.apache.commons.cli.Option.Builder builder11 = builder9.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder11.hasArg(true);
        org.apache.commons.cli.Option.Builder builder16 = builder11.longOpt("[]");
        org.apache.commons.cli.Option option17 = builder11.build();
        option17.setArgs((int) ' ');
        optionGroup0.setSelected(option17);
        option17.setRequired(false);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(strCollection3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
    }

    @Test
    public void test613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test613");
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
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection41 = options36.getOptionGroups();
        java.util.List<org.apache.commons.cli.Option> optionList42 = options36.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup43 = new org.apache.commons.cli.OptionGroup();
        boolean boolean44 = optionGroup43.isRequired();
        java.util.Collection<java.lang.String> strCollection45 = optionGroup43.getNames();
        org.apache.commons.cli.Options options46 = options36.addOptionGroup(optionGroup43);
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
        org.junit.Assert.assertNotNull(optionGroupCollection41);
        org.junit.Assert.assertNotNull(optionList42);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(strCollection45);
        org.junit.Assert.assertNotNull(options46);
    }

    @Test
    public void test614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test614");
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
        boolean boolean15 = option10.hasLongOpt();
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test615");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]", "[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]", true, "[--[]]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test616");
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
        org.apache.commons.cli.Options options28 = new org.apache.commons.cli.Options();
        java.lang.String str29 = options28.toString();
        java.util.List<org.apache.commons.cli.Option> optionList30 = options28.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList31 = options28.helpOptions();
        org.apache.commons.cli.Options options32 = new org.apache.commons.cli.Options();
        java.lang.String str33 = options32.toString();
        java.util.List<org.apache.commons.cli.Option> optionList34 = options32.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList35 = options32.helpOptions();
        org.apache.commons.cli.Options options36 = options28.addOptions(options32);
        java.util.List<org.apache.commons.cli.Option> optionList37 = options36.helpOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection38 = options36.getOptions();
        java.util.List<java.lang.String> strList40 = options36.getMatchingOptions("[]");
        org.apache.commons.cli.Options options41 = options0.addOptions(options36);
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
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str29, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList30);
        org.junit.Assert.assertNotNull(optionList31);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str33, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList34);
        org.junit.Assert.assertNotNull(optionList35);
        org.junit.Assert.assertNotNull(options36);
        org.junit.Assert.assertNotNull(optionList37);
        org.junit.Assert.assertNotNull(optionCollection38);
        org.junit.Assert.assertNotNull(strList40);
        org.junit.Assert.assertNotNull(options41);
    }

    @Test
    public void test617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test617");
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test618");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test619");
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
        boolean boolean14 = options8.hasLongOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection15 = options8.getOptions();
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(optionCollection15);
    }

    @Test
    public void test620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test620");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        java.lang.String str6 = optionGroup0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
    }

    @Test
    public void test621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test621");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.desc("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder7 = builder3.desc("");
        org.apache.commons.cli.Option.Builder builder9 = builder3.optionalArg(false);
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
    public void test622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test622");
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
        option31.processValue("hi!");
        option31.setOptionalArg(true);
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
    }

    @Test
    public void test623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test623");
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
        java.lang.Object obj17 = option10.getType();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option10.getConverter();
        java.lang.String[] strArray19 = option10.getValues();
        java.lang.Object obj20 = option10.getType();
        option10.setArgs((int) '#');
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
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertNull(strArray19);
        org.junit.Assert.assertNotNull(obj20);
        org.junit.Assert.assertEquals(obj20.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj20), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj20), "class java.lang.String");
    }

    @Test
    public void test624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test624");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        boolean boolean2 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        boolean boolean4 = optionGroup0.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(strCollection3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(optionCollection5);
    }

    @Test
    public void test625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test625");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[]", "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test626");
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
        org.apache.commons.cli.Option option37 = options35.getOption("");
        boolean boolean39 = options35.hasLongOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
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
        org.junit.Assert.assertNull(option37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
    }

    @Test
    public void test627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test627");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder10.required(false);
        org.apache.commons.cli.Option.Builder builder13 = builder10.required();
        org.apache.commons.cli.Option.Builder builder15 = builder10.desc("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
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
    }

    @Test
    public void test628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test628");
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
        java.lang.String[] strArray38 = option15.getValues();
        boolean boolean39 = option15.isDeprecated();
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
        org.junit.Assert.assertNull(strArray38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
    }

    @Test
    public void test629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test629");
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
        char char15 = option10.getValueSeparator();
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
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '\000' + "'", char15 == '\000');
    }

    @Test
    public void test630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test630");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder10.required(false);
        org.apache.commons.cli.Option.Builder builder13 = builder12.valueSeparator();
        org.apache.commons.cli.Option.Builder builder14 = builder12.hasArg();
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
    public void test631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test631");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[--[]]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test632");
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
        option10.setLongOpt("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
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
    public void test633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test633");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.since("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder7.required();
        org.apache.commons.cli.Option.Builder builder13 = builder7.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test634");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("", false, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test635");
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
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test636");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("");
        org.apache.commons.cli.Option option10 = builder9.build();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
    }

    @Test
    public void test637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test637");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.deprecated();
        org.apache.commons.cli.Option.Builder builder6 = builder3.required(true);
        org.apache.commons.cli.Option.Builder builder8 = builder3.argName("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder10 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder12 = builder10.valueSeparator('a');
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
    public void test638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test638");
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
        boolean boolean32 = options29.hasOption("[--[]]");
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
    public void test639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test639");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        boolean boolean2 = options0.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option option4 = options0.getOption("hi!");
        java.lang.String str5 = options0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = options0.getOptions();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionCollection6);
    }

    @Test
    public void test640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test640");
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
        org.apache.commons.cli.OptionGroup optionGroup12 = new org.apache.commons.cli.OptionGroup();
        optionGroup12.setRequired(false);
        boolean boolean15 = optionGroup12.isRequired();
        java.util.Collection<java.lang.String> strCollection16 = optionGroup12.getNames();
        org.apache.commons.cli.Options options17 = options4.addOptionGroup(optionGroup12);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options21 = options4.addOption("[ Option null [][ARG...] :: null :: class java.lang.String ]", false, "[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]");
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
        org.junit.Assert.assertNotNull(wildcardList9);
        org.junit.Assert.assertNull(option11);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(strCollection16);
        org.junit.Assert.assertNotNull(options17);
    }

    @Test
    public void test641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test641");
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
        org.apache.commons.cli.OptionGroup optionGroup24 = new org.apache.commons.cli.OptionGroup();
        boolean boolean25 = optionGroup24.isRequired();
        java.lang.String str26 = optionGroup24.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection27 = optionGroup24.getOptions();
        org.apache.commons.cli.Options options28 = options0.addOptionGroup(optionGroup24);
        org.apache.commons.cli.Options options29 = new org.apache.commons.cli.Options();
        java.lang.String str30 = options29.toString();
        java.util.List<org.apache.commons.cli.Option> optionList31 = options29.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList32 = options29.helpOptions();
        org.apache.commons.cli.Options options33 = new org.apache.commons.cli.Options();
        java.lang.String str34 = options33.toString();
        java.util.List<org.apache.commons.cli.Option> optionList35 = options33.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList36 = options33.helpOptions();
        org.apache.commons.cli.Options options37 = options29.addOptions(options33);
        boolean boolean39 = options37.hasShortOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup40 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str41 = optionGroup40.getSelected();
        java.util.Collection<java.lang.String> strCollection42 = optionGroup40.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection43 = optionGroup40.getOptions();
        org.apache.commons.cli.Option option44 = null;
        optionGroup40.setSelected(option44);
        org.apache.commons.cli.Options options46 = options37.addOptionGroup(optionGroup40);
        boolean boolean47 = optionGroup40.isSelected();
        java.util.Collection<java.lang.String> strCollection48 = optionGroup40.getNames();
        boolean boolean49 = optionGroup40.isSelected();
        java.lang.String str50 = optionGroup40.toString();
        org.apache.commons.cli.Options options51 = options28.addOptionGroup(optionGroup40);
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
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "[]" + "'", str26, "[]");
        org.junit.Assert.assertNotNull(optionCollection27);
        org.junit.Assert.assertNotNull(options28);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str30, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList31);
        org.junit.Assert.assertNotNull(optionList32);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str34, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList35);
        org.junit.Assert.assertNotNull(optionList36);
        org.junit.Assert.assertNotNull(options37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNull(str41);
        org.junit.Assert.assertNotNull(strCollection42);
        org.junit.Assert.assertNotNull(optionCollection43);
        org.junit.Assert.assertNotNull(options46);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(strCollection48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "[]" + "'", str50, "[]");
        org.junit.Assert.assertNotNull(options51);
    }

    @Test
    public void test642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test642");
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
        option10.processValue("[]");
        boolean boolean20 = option10.isRequired();
        option10.setOptionalArg(true);
        // The following exception was thrown during execution in test generation
        try {
            option10.processValue("[ Option null [][ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot add value, list full.");
        } catch (java.lang.IllegalArgumentException e) {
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test643");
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
        java.util.List<org.apache.commons.cli.Option> optionList38 = options26.helpOptions();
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
        org.junit.Assert.assertNotNull(optionList38);
    }

    @Test
    public void test644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test644");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder8 = builder5.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder8.deprecated(deprecatedAttributes9);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test645");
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
        boolean boolean37 = options4.hasShortOption("");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection38 = options4.getOptionGroups();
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
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection38);
    }

    @Test
    public void test646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test646");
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
        boolean boolean38 = option31.requiresArg();
        java.lang.String str39 = option31.getDescription();
        boolean boolean40 = option31.isValuesEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNull(str39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
    }

    @Test
    public void test647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test647");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        optionGroup0.setRequired(false);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertNotNull(optionCollection4);
    }

    @Test
    public void test648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test648");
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
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(wildcardConverter15);
    }

    @Test
    public void test649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test649");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.required();
        org.apache.commons.cli.Option.Builder builder11 = builder9.hasArg();
        org.apache.commons.cli.Option.Builder builder13 = builder9.hasArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test650");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        boolean boolean3 = options0.hasShortOption("hi!");
        org.apache.commons.cli.Option option5 = options0.getOption("[]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options9 = options0.addOption("[ Option null [][ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]", true, "[ Option null [][ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(option5);
    }

    @Test
    public void test651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test651");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder6 = builder4.since("[--hi!]");
        org.apache.commons.cli.Option.Builder builder8 = builder4.numberOfArgs(0);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test652");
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
        boolean boolean17 = option10.isDeprecated();
        int int18 = option10.getArgs();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean20 = option10.addValue("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 1 + "'", int18 == 1);
    }

    @Test
    public void test653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test653");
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
        org.apache.commons.cli.Options options22 = new org.apache.commons.cli.Options();
        java.lang.String str23 = options22.toString();
        java.util.List<org.apache.commons.cli.Option> optionList24 = options22.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList25 = options22.helpOptions();
        org.apache.commons.cli.Options options26 = new org.apache.commons.cli.Options();
        java.lang.String str27 = options26.toString();
        java.util.List<org.apache.commons.cli.Option> optionList28 = options26.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList29 = options26.helpOptions();
        org.apache.commons.cli.Options options30 = options22.addOptions(options26);
        java.util.List<?> wildcardList31 = options26.getRequiredOptions();
        boolean boolean33 = options26.hasShortOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Options options34 = options4.addOptions(options26);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options39 = options4.addRequiredOption("[ Option null [] [ARG] :: null :: class java.lang.String ]", "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Options ]", true, "[--hi!]");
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
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str23, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList24);
        org.junit.Assert.assertNotNull(optionList25);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str27, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList28);
        org.junit.Assert.assertNotNull(optionList29);
        org.junit.Assert.assertNotNull(options30);
        org.junit.Assert.assertNotNull(wildcardList31);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(options34);
    }

    @Test
    public void test654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test654");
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
        org.apache.commons.cli.Option.Builder builder22 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder24 = builder22.argName("");
        org.apache.commons.cli.Option.Builder builder26 = builder24.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder27 = builder26.hasArgs();
        org.apache.commons.cli.Option.Builder builder29 = builder26.hasArg(true);
        org.apache.commons.cli.Option.Builder builder31 = builder26.longOpt("[]");
        org.apache.commons.cli.Option option32 = builder26.build();
        option32.setArgs((int) ' ');
        boolean boolean35 = option32.hasLongOpt();
        char char36 = option32.getValueSeparator();
        boolean boolean37 = option32.isValuesEmpty();
        org.apache.commons.cli.OptionGroup optionGroup38 = optionGroup11.addOption(option32);
        boolean boolean39 = optionGroup11.isSelected();
        java.lang.String str40 = optionGroup11.toString();
        java.lang.String str41 = optionGroup11.toString();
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
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(option32);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '\000' + "'", char36 == '\000');
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(optionGroup38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "[--[]]" + "'", str40, "[--[]]");
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "[--[]]" + "'", str41, "[--[]]");
    }

    @Test
    public void test655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test655");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        org.apache.commons.cli.Option option3 = options0.getOption("hi!");
        boolean boolean5 = options0.hasLongOption("[--[]]");
        org.apache.commons.cli.Options options6 = new org.apache.commons.cli.Options();
        java.lang.String str7 = options6.toString();
        java.util.List<org.apache.commons.cli.Option> optionList8 = options6.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList9 = options6.helpOptions();
        org.apache.commons.cli.Options options10 = new org.apache.commons.cli.Options();
        java.lang.String str11 = options10.toString();
        java.util.List<org.apache.commons.cli.Option> optionList12 = options10.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options10.helpOptions();
        org.apache.commons.cli.Options options14 = options6.addOptions(options10);
        boolean boolean16 = options14.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options17 = new org.apache.commons.cli.Options();
        java.lang.String str18 = options17.toString();
        java.util.List<org.apache.commons.cli.Option> optionList19 = options17.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList20 = options17.helpOptions();
        org.apache.commons.cli.Options options21 = options14.addOptions(options17);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection22 = options14.getOptions();
        org.apache.commons.cli.Options options23 = options0.addOptions(options14);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection24 = options0.getOptionGroups();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNull(option3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str7, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str11, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList12);
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(options14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str18, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList19);
        org.junit.Assert.assertNotNull(optionList20);
        org.junit.Assert.assertNotNull(options21);
        org.junit.Assert.assertNotNull(optionCollection22);
        org.junit.Assert.assertNotNull(options23);
        org.junit.Assert.assertNotNull(optionGroupCollection24);
    }

    @Test
    public void test656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test656");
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
        java.lang.String str17 = option10.getValue();
        boolean boolean18 = option10.hasLongOpt();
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
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test657");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        boolean boolean2 = options0.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option option4 = options0.getOption("hi!");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = options0.getOptions();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertNotNull(optionCollection5);
    }

    @Test
    public void test658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test658");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.required();
        org.apache.commons.cli.Option.Builder builder5 = builder3.valueSeparator('#');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option6 = builder5.build();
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
    public void test659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test659");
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
        java.lang.String str21 = option10.getArgName();
        java.lang.String str23 = option10.getValue("[ Options: [ short {} ] [ long {} ]");
        option10.processValue("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        boolean boolean26 = option10.hasLongOpt();
        java.lang.String str27 = option10.toString();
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str23, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Option null [][ARG...] :: null :: class java.lang.String ]" + "'", str27, "[ Option null [][ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test660");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        org.apache.commons.cli.Option option4 = null;
        optionGroup0.setSelected(option4);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection6);
    }

    @Test
    public void test661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test661");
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
        option31.setRequired(true);
        java.lang.String str41 = option31.getDescription();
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
        org.junit.Assert.assertNull(str41);
    }

    @Test
    public void test662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test662");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        boolean boolean13 = option10.hasLongOpt();
        java.lang.String[] strArray14 = option10.getValues();
        org.apache.commons.cli.OptionGroup optionGroup15 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str16 = optionGroup15.getSelected();
        java.lang.String str17 = optionGroup15.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection18 = optionGroup15.getOptions();
        org.apache.commons.cli.Option.Builder builder19 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder21 = builder19.argName("");
        org.apache.commons.cli.Option.Builder builder23 = builder21.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder24 = builder23.hasArgs();
        org.apache.commons.cli.Option.Builder builder26 = builder23.hasArg(true);
        org.apache.commons.cli.Option.Builder builder28 = builder23.longOpt("[]");
        org.apache.commons.cli.Option option29 = builder23.build();
        boolean boolean30 = option29.isRequired();
        optionGroup15.setSelected(option29);
        boolean boolean32 = option10.equals((java.lang.Object) optionGroup15);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(strArray14);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[]" + "'", str17, "[]");
        org.junit.Assert.assertNotNull(optionCollection18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(option29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test663");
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
        java.util.List<?> wildcardList36 = options28.getRequiredOptions();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options41 = options28.addOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]", "[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]", false, "[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]");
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
        org.junit.Assert.assertNotNull(wildcardList36);
    }

    @Test
    public void test664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test664");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.hasArgs();
        boolean boolean14 = option10.isDeprecated();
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
    public void test665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test665");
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
        boolean boolean12 = options4.hasShortOption("[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]");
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
    public void test666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test666");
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
        int int22 = option10.getArgs();
        boolean boolean23 = option10.hasLongOpt();
        option10.processValue("[ Option null [][ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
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
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 32 + "'", int22 == 32);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test667");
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
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options31 = options8.addOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", false, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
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
    public void test668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test668");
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
        option10.clearValues();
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
    public void test669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test669");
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
        java.lang.String str21 = option10.getArgName();
        java.lang.String str23 = option10.getValue("[ Options: [ short {} ] [ long {} ]");
        option10.processValue("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        boolean boolean26 = option10.hasLongOpt();
        java.lang.String str27 = option10.getLongOpt();
        java.lang.String[] strArray28 = option10.getValues();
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str23, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
        org.junit.Assert.assertNotNull(strArray28);
        org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] { "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]" });
    }

    @Test
    public void test670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test670");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArg();
        org.apache.commons.cli.Option.Builder builder14 = builder12.desc("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Option.Builder builder16 = builder14.numberOfArgs((int) (byte) 100);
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
    public void test671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test671");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        boolean boolean13 = option10.hasLongOpt();
        java.lang.String[] strArray14 = option10.getValues();
        boolean boolean15 = option10.hasLongOpt();
        char char16 = option10.getValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(strArray14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '\000' + "'", char16 == '\000');
    }

    @Test
    public void test672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test672");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.deprecated();
        org.apache.commons.cli.Option.Builder builder6 = builder3.required(true);
        org.apache.commons.cli.Option.Builder builder8 = builder3.argName("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder10 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder12 = builder10.numberOfArgs(104);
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
    public void test673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test673");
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
        boolean boolean15 = option14.isRequired();
        java.lang.String str16 = option14.getLongOpt();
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str16, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test674");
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
        option10.setLongOpt("[]");
        java.lang.String str17 = option10.getDescription();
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
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test675");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.toString();
        java.lang.String str2 = optionGroup0.getSelected();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[]" + "'", str1, "[]");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test676");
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
        option10.setLongOpt("[]");
        java.lang.String str18 = option10.getValue(32);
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
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test677");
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
        boolean boolean18 = options4.hasLongOption("[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]");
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test678");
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
        boolean boolean22 = option10.requiresArg();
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test679");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        org.apache.commons.cli.Option option4 = options0.getOption("");
        java.util.List<java.lang.String> strList6 = options0.getMatchingOptions("[ Options: [ short {} ] [ long {} ]");
        boolean boolean8 = options0.hasLongOption("[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertNotNull(strList6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test680");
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
        java.util.List<java.lang.String> strList15 = option10.getValuesList();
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
        org.junit.Assert.assertNotNull(strList15);
    }

    @Test
    public void test681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test681");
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
        java.util.Collection<java.lang.String> strCollection14 = optionGroup6.getNames();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(option5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNotNull(options13);
        org.junit.Assert.assertNotNull(strCollection14);
    }

    @Test
    public void test682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test682");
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
        boolean boolean18 = option10.hasValueSeparator();
        option10.setLongOpt("[ Options: [ short {} ] [ long {} ]");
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test683");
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
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test684");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test685");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder4.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder10 = builder8.required(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test686");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes23 = option10.getDeprecated();
        option10.setArgs((int) (short) 0);
        char char26 = option10.getValueSeparator();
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
        org.junit.Assert.assertNull(deprecatedAttributes23);
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '\000' + "'", char26 == '\000');
    }

    @Test
    public void test687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test687");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder10 = builder8.desc("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test688");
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
        boolean boolean17 = option10.hasValueSeparator();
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test689");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        optionGroup0.setRequired(false);
        java.lang.String str4 = optionGroup0.toString();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertNotNull(optionCollection6);
    }

    @Test
    public void test690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test690");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.lang.String str2 = optionGroup0.getSelected();
        java.lang.String str3 = optionGroup0.toString();
        java.lang.String str4 = optionGroup0.getSelected();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[]" + "'", str3, "[]");
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test691");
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
        java.lang.String str23 = option14.getSince();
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
        org.junit.Assert.assertNull(str23);
    }

    @Test
    public void test692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test692");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.lang.String str2 = optionGroup0.toString();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[]" + "'", str2, "[]");
        org.junit.Assert.assertNotNull(strCollection3);
    }

    @Test
    public void test693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test693");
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
        java.lang.String str38 = option34.getLongOpt();
        java.lang.String str40 = option34.getValue("[]");
        org.apache.commons.cli.OptionGroup optionGroup41 = optionGroup18.addOption(option34);
        boolean boolean42 = option34.hasValueSeparator();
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
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "[]" + "'", str38, "[]");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "[]" + "'", str40, "[]");
        org.junit.Assert.assertNotNull(optionGroup41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
    }

    @Test
    public void test694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test694");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        java.lang.String str12 = option10.getOpt();
        boolean boolean13 = option10.acceptsArg();
        option10.processValue("[--hi!]");
        java.lang.String str16 = option10.getDescription();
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
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test695");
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
        option10.setArgName("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        option10.setOptionalArg(true);
        option10.setArgs((int) (byte) 100);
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
    public void test696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test696");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("");
        org.apache.commons.cli.Option option10 = builder7.build();
        org.apache.commons.cli.Option.Builder builder12 = builder7.optionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test697");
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
        option10.setValueSeparator(' ');
        boolean boolean18 = option10.requiresArg();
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test698");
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
        option10.clearValues();
        boolean boolean17 = option10.hasOptionalArg();
        boolean boolean18 = option10.hasArgName();
        option10.setOptionalArg(false);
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test699");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        org.apache.commons.cli.Option option3 = options0.getOption("[]");
        java.util.List<org.apache.commons.cli.Option> optionList4 = options0.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup5 = new org.apache.commons.cli.OptionGroup();
        org.apache.commons.cli.Options options6 = options0.addOptionGroup(optionGroup5);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options9 = options0.addOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]", "[ Option null [][ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNull(option3);
        org.junit.Assert.assertNotNull(optionList4);
        org.junit.Assert.assertNotNull(options6);
    }

    @Test
    public void test700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test700");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        boolean boolean2 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        java.lang.String str4 = optionGroup0.getSelected();
        optionGroup0.setRequired(true);
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("");
        org.apache.commons.cli.Option.Builder builder11 = builder9.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder11.hasArg(true);
        org.apache.commons.cli.Option.Builder builder16 = builder11.longOpt("[]");
        org.apache.commons.cli.Option option17 = builder11.build();
        option17.setArgs((int) ' ');
        optionGroup0.setSelected(option17);
        boolean boolean21 = option17.acceptsArg();
        java.lang.String str22 = option17.getLongOpt();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(strCollection3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[]" + "'", str22, "[]");
    }

    @Test
    public void test701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test701");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder10 = builder2.desc("[]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test702");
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
        org.apache.commons.cli.Option option17 = options15.getOption("[ Option null [][ARG...] :: null :: class java.lang.String ]");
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
        org.junit.Assert.assertNull(option17);
    }

    @Test
    public void test703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test703");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test704");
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
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options4.getOptionGroups();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options14 = options4.addOption("[]", "[--hi!]");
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
    }

    @Test
    public void test705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test705");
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
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        java.lang.String str13 = options12.toString();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options12.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList15 = options12.helpOptions();
        org.apache.commons.cli.Options options16 = new org.apache.commons.cli.Options();
        java.lang.String str17 = options16.toString();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options16.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList19 = options16.helpOptions();
        org.apache.commons.cli.Options options20 = options12.addOptions(options16);
        boolean boolean22 = options20.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options23 = new org.apache.commons.cli.Options();
        java.lang.String str24 = options23.toString();
        java.util.List<org.apache.commons.cli.Option> optionList25 = options23.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList26 = options23.helpOptions();
        org.apache.commons.cli.Options options27 = options20.addOptions(options23);
        boolean boolean29 = options23.hasShortOption("");
        org.apache.commons.cli.OptionGroup optionGroup30 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str31 = optionGroup30.getSelected();
        java.util.Collection<java.lang.String> strCollection32 = optionGroup30.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection33 = optionGroup30.getOptions();
        boolean boolean34 = optionGroup30.isRequired();
        org.apache.commons.cli.Options options35 = options23.addOptionGroup(optionGroup30);
        org.apache.commons.cli.Options options36 = options4.addOptions(options35);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(wildcardList9);
        org.junit.Assert.assertNull(option11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str13, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertNotNull(optionList15);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str17, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(optionList19);
        org.junit.Assert.assertNotNull(options20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str24, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList25);
        org.junit.Assert.assertNotNull(optionList26);
        org.junit.Assert.assertNotNull(options27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNotNull(strCollection32);
        org.junit.Assert.assertNotNull(optionCollection33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertNotNull(options36);
    }

    @Test
    public void test706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test706");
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
        java.util.Collection<org.apache.commons.cli.Option> optionCollection24 = options23.getOptions();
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
        org.junit.Assert.assertNotNull(optionCollection24);
    }

    @Test
    public void test707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test707");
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
        java.lang.String str55 = option46.toDeprecatedString();
        java.lang.String str56 = option46.getArgName();
        option46.setLongOpt("hi!");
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
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "" + "'", str55, "");
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "" + "'", str56, "");
    }

    @Test
    public void test708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test708");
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
        int int22 = option10.getArgs();
        boolean boolean23 = option10.hasLongOpt();
        java.lang.String str24 = option10.toString();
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
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 32 + "'", int22 == 32);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[ Option null [][ARG...] :: null :: class java.lang.String ]" + "'", str24, "[ Option null [][ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test709");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        boolean boolean13 = option10.hasLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option10.getDeprecated();
        option10.setRequired(false);
        java.lang.Object obj17 = option10.clone();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(deprecatedAttributes14);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
    }

    @Test
    public void test710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test710");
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
        boolean boolean47 = option10.hasValueSeparator();
        java.lang.String str48 = option10.getValue();
        option10.processValue("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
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
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNull(str48);
    }

    @Test
    public void test711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test711");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes22 = option10.getDeprecated();
        option10.setRequired(true);
        int int25 = option10.getId();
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
        org.junit.Assert.assertNull(deprecatedAttributes22);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 91 + "'", int25 == 91);
    }

    @Test
    public void test712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test712");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[--hi!]", false, "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test713");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        boolean boolean2 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        org.apache.commons.cli.Option.Builder builder4 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder6 = builder4.argName("");
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder8.hasArg(true);
        org.apache.commons.cli.Option.Builder builder13 = builder8.longOpt("[]");
        org.apache.commons.cli.Option option14 = builder8.build();
        option14.setArgs((int) ' ');
        boolean boolean17 = option14.hasLongOpt();
        char char18 = option14.getValueSeparator();
        optionGroup0.setSelected(option14);
        option14.setArgs(100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(strCollection3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '\000' + "'", char18 == '\000');
    }

    @Test
    public void test714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test714");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        boolean boolean2 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        java.lang.String str4 = optionGroup0.getSelected();
        optionGroup0.setRequired(true);
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("");
        org.apache.commons.cli.Option.Builder builder11 = builder9.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder11.hasArg(true);
        org.apache.commons.cli.Option.Builder builder16 = builder11.longOpt("[]");
        org.apache.commons.cli.Option option17 = builder11.build();
        boolean boolean18 = option17.isRequired();
        boolean boolean19 = option17.isValuesEmpty();
        boolean boolean20 = option17.isRequired();
        java.lang.String str21 = option17.toDeprecatedString();
        java.util.List<java.lang.String> strList22 = option17.getValuesList();
        optionGroup0.setSelected(option17);
        boolean boolean24 = option17.acceptsArg();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(strCollection3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertNotNull(strList22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test715");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]", false, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test716");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        boolean boolean2 = optionGroup0.isRequired();
        org.apache.commons.cli.Option.Builder builder3 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder5 = builder3.argName("");
        org.apache.commons.cli.Option.Builder builder7 = builder5.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder7.hasArg(true);
        org.apache.commons.cli.Option.Builder builder12 = builder7.longOpt("[]");
        org.apache.commons.cli.Option option13 = builder7.build();
        option13.setArgs((int) ' ');
        boolean boolean16 = option13.hasLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes17 = option13.getDeprecated();
        option13.setRequired(false);
        java.lang.String str20 = option13.getValue();
        optionGroup0.setSelected(option13);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(option13);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(deprecatedAttributes17);
        org.junit.Assert.assertNull(str20);
    }

    @Test
    public void test717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test717");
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
        option10.setArgName("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        option10.setOptionalArg(true);
        java.lang.String str24 = option10.getValue("[ Option null [] [ARG] :: null :: class java.lang.String ]");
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
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str24, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test718");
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
        java.lang.Object obj16 = option10.clone();
        java.lang.Object obj17 = option10.clone();
        option10.setRequired(false);
        boolean boolean20 = option10.hasValueSeparator();
        java.lang.String str21 = option10.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNull(str21);
    }

    @Test
    public void test719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test719");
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
        boolean boolean15 = option14.isRequired();
        option14.clearValues();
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test720");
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
        java.lang.Object obj17 = option10.getType();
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
        org.junit.Assert.assertNotNull(wildcardConverter13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
    }

    @Test
    public void test721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test721");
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
        java.util.List<?> wildcardList24 = options23.getRequiredOptions();
        boolean boolean26 = options23.hasLongOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        java.util.List<?> wildcardList27 = options23.getRequiredOptions();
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
        org.junit.Assert.assertNotNull(wildcardList24);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(wildcardList27);
    }

    @Test
    public void test722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test722");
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
        java.lang.Class<?> wildcardClass43 = options8.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass43);
    }

    @Test
    public void test723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test723");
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
        boolean boolean40 = option15.hasArgs();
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
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test724");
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
        java.lang.Object obj17 = option10.getType();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option10.getConverter();
        java.lang.String[] strArray19 = option10.getValues();
        java.lang.String str20 = option10.getLongOpt();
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
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertNull(strArray19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[]" + "'", str20, "[]");
    }

    @Test
    public void test725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test725");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArg();
        org.apache.commons.cli.Option.Builder builder5 = builder2.hasArg(false);
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("");
        org.apache.commons.cli.Option.Builder builder9 = builder7.hasArg(false);
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test726");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", "[ Option null [] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test727");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.requiresArg();
        java.lang.String str12 = option10.getArgName();
        java.lang.String str14 = option10.getValue("[--[]]");
        boolean boolean15 = option10.hasArg();
        boolean boolean16 = option10.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[--[]]" + "'", str14, "[--[]]");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test728");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder4.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder10 = builder4.required(true);
        org.apache.commons.cli.Option.Builder builder12 = builder4.since("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Option.Builder builder14 = builder12.longOpt("[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test729");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        boolean boolean3 = options0.hasOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test730");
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
            org.apache.commons.cli.Options options60 = options54.addOption("", true, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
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
    public void test731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test731");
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
        option10.setArgName("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        option10.setOptionalArg(true);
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
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test732");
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
        java.lang.Class<?> wildcardClass18 = options11.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass18);
    }

    @Test
    public void test733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test733");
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
        boolean boolean17 = option10.requiresArg();
        java.util.List<java.lang.String> strList18 = option10.getValuesList();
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
        org.junit.Assert.assertNotNull(strList18);
    }

    @Test
    public void test734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test734");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test735");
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
            org.apache.commons.cli.Options options24 = options14.addOption("[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]", false, "[--hi!]");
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
    public void test736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test736");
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
            org.apache.commons.cli.Options options34 = options29.addRequiredOption("hi!", "", false, "[ Option null [][ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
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
    public void test737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test737");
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
        option23.setArgs((int) (short) 0);
        java.lang.String str36 = option23.getValue((int) '#');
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
        org.junit.Assert.assertNull(str36);
    }

    @Test
    public void test738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test738");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String str5 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options4.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options4.helpOptions();
        org.apache.commons.cli.Options options8 = options0.addOptions(options4);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection9 = options4.getOptionGroups();
        org.apache.commons.cli.Option option11 = options4.getOption("[]");
        boolean boolean13 = options4.hasOption("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionGroupCollection9);
        org.junit.Assert.assertNull(option11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test739");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        org.apache.commons.cli.Option option4 = options0.getOption("");
        java.util.List<java.lang.String> strList6 = options0.getMatchingOptions("[ Options: [ short {} ] [ long {} ]");
        boolean boolean8 = options0.hasLongOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Options options9 = new org.apache.commons.cli.Options();
        java.lang.String str10 = options9.toString();
        java.util.List<org.apache.commons.cli.Option> optionList11 = options9.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList12 = options9.helpOptions();
        org.apache.commons.cli.Options options13 = new org.apache.commons.cli.Options();
        java.lang.String str14 = options13.toString();
        java.util.List<org.apache.commons.cli.Option> optionList15 = options13.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList16 = options13.helpOptions();
        org.apache.commons.cli.Options options17 = options9.addOptions(options13);
        boolean boolean19 = options17.hasShortOption("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection20 = options17.getOptionGroups();
        boolean boolean22 = options17.hasShortOption("[]");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection23 = options17.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection24 = options17.getOptions();
        org.apache.commons.cli.Options options25 = options0.addOptions(options17);
        org.apache.commons.cli.Options options26 = new org.apache.commons.cli.Options();
        java.lang.String str27 = options26.toString();
        org.apache.commons.cli.Option option29 = options26.getOption("hi!");
        org.apache.commons.cli.Options options30 = options17.addOptions(options26);
        org.apache.commons.cli.Option.Builder builder31 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder33 = builder31.argName("");
        org.apache.commons.cli.Option.Builder builder35 = builder33.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder36 = builder35.hasArgs();
        org.apache.commons.cli.Option.Builder builder38 = builder35.hasArg(true);
        org.apache.commons.cli.Option.Builder builder40 = builder35.longOpt("[]");
        org.apache.commons.cli.Option option41 = builder35.build();
        option41.setArgs((int) ' ');
        int int44 = option41.getId();
        boolean boolean45 = option41.hasArgs();
        org.apache.commons.cli.OptionGroup optionGroup46 = options30.getOptionGroup(option41);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertNotNull(strList6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str10, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList11);
        org.junit.Assert.assertNotNull(optionList12);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str14, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList15);
        org.junit.Assert.assertNotNull(optionList16);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(optionCollection23);
        org.junit.Assert.assertNotNull(optionCollection24);
        org.junit.Assert.assertNotNull(options25);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str27, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNull(option29);
        org.junit.Assert.assertNotNull(options30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(option41);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + 91 + "'", int44 == 91);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNull(optionGroup46);
    }

    @Test
    public void test740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test740");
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
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection13 = options8.getOptionGroups();
        java.util.List<?> wildcardList14 = options8.getRequiredOptions();
        java.util.List<java.lang.String> strList16 = options8.getMatchingOptions("[ Option null [][ARG...] :: null :: class java.lang.String ]");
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
        org.junit.Assert.assertNotNull(optionGroupCollection13);
        org.junit.Assert.assertNotNull(wildcardList14);
        org.junit.Assert.assertNotNull(strList16);
    }

    @Test
    public void test741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test741");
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
        java.lang.String str36 = options35.toString();
        java.util.List<?> wildcardList37 = options35.getRequiredOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection38 = options35.getOptions();
        boolean boolean40 = options35.hasShortOption("[--[]]");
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
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]" + "'", str36, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(wildcardList37);
        org.junit.Assert.assertNotNull(optionCollection38);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test742");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        java.lang.String str12 = option10.getOpt();
        boolean boolean13 = option10.acceptsArg();
        option10.clearValues();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean16 = option10.addValue("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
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
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test743");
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
        java.lang.String str15 = option10.getOpt();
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
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test744");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder8.argName("[ Option null [] [ARG] :: null :: class java.lang.String ]");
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
    public void test745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test745");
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
            org.apache.commons.cli.Options options19 = options8.addOption("[ Option null [][ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]", false, "[--[]]");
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
    public void test746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test746");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        java.lang.String str11 = option10.getArgName();
        java.lang.String str12 = option10.getArgName();
        java.lang.String str13 = option10.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str13, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test747");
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
        java.lang.String str55 = option46.toDeprecatedString();
        boolean boolean56 = option46.isDeprecated();
        java.lang.String str57 = option46.getSince();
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
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "" + "'", str55, "");
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNull(str57);
    }

    @Test
    public void test748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test748");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        org.apache.commons.cli.Option option4 = options0.getOption("");
        java.util.List<java.lang.String> strList6 = options0.getMatchingOptions("[ Options: [ short {} ] [ long {} ]");
        java.util.List<java.lang.String> strList8 = options0.getMatchingOptions("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertNotNull(strList6);
        org.junit.Assert.assertNotNull(strList8);
    }

    @Test
    public void test749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test749");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        org.apache.commons.cli.Option option4 = null;
        optionGroup0.setSelected(option4);
        java.lang.String str6 = optionGroup0.toString();
        java.lang.String str7 = optionGroup0.getSelected();
        boolean boolean8 = optionGroup0.isRequired();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test750");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]", "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test751");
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
        option10.setOptionalArg(false);
        boolean boolean17 = option10.hasLongOpt();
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test752");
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
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options33 = options29.addOption("[ Option null hi! [ARG] :: null :: class java.lang.String ]", "hi!");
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
        org.junit.Assert.assertNotNull(wildcardList30);
    }

    @Test
    public void test753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test753");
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
        option10.processValue("");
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
    }

    @Test
    public void test754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test754");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder9 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder11 = builder8.since("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test755");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes17 = null;
        org.apache.commons.cli.Option.Builder builder18 = builder14.deprecated(deprecatedAttributes17);
        org.apache.commons.cli.Option.Builder builder19 = builder18.required();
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
        org.junit.Assert.assertNotNull(builder19);
    }

    @Test
    public void test756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test756");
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
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options24 = options8.addOption("[ Option null hi! [ARG] :: null :: class java.lang.String ]", false, "[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]");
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
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str20, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test757");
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
        option10.setDescription("");
        option10.setArgs(32);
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
    public void test758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test758");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", true, "[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test759");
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
        boolean boolean15 = option10.requiresArg();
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test760");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.lang.String str2 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        boolean boolean4 = optionGroup0.isSelected();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[]" + "'", str2, "[]");
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test761");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", "[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]", false, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test762");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArg();
        org.apache.commons.cli.Option.Builder builder5 = builder3.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder7 = builder5.optionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test763");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArg(false);
        org.apache.commons.cli.Option option12 = builder11.build();
        boolean boolean13 = option12.isRequired();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(option12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test764");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.valueSeparator('4');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test765");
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
        java.util.List<java.lang.String> strList25 = options0.getMatchingOptions("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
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
        org.junit.Assert.assertNotNull(strList25);
    }

    @Test
    public void test766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test766");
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
        optionGroup30.setRequired(false);
        java.util.Collection<java.lang.String> strCollection38 = optionGroup30.getNames();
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
        org.junit.Assert.assertNotNull(strCollection38);
    }

    @Test
    public void test767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test767");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.argName("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.apache.commons.cli.Option.Builder builder7 = builder5.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test768");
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
        option10.clearValues();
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
    }

    @Test
    public void test769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test769");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("");
        org.apache.commons.cli.Option option10 = builder9.get();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
    }

    @Test
    public void test770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test770");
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
        boolean boolean18 = option10.isValuesEmpty();
        java.util.List<java.lang.String> strList19 = option10.getValuesList();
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(strList19);
    }

    @Test
    public void test771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test771");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder10 = builder6.required(true);
        org.apache.commons.cli.Option.Builder builder12 = builder6.since("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test772");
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
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options32 = options0.addOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Options ]", "[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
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
    }

    @Test
    public void test773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test773");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.since("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder9.numberOfArgs(10);
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = null;
        org.apache.commons.cli.Option.Builder builder14 = builder12.deprecated(deprecatedAttributes13);
        org.apache.commons.cli.Option.Builder builder15 = builder12.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test774");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder8.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder12 = builder8.numberOfArgs(91);
        org.apache.commons.cli.Option.Builder builder14 = builder8.numberOfArgs((int) (short) -1);
        org.apache.commons.cli.Option.Builder builder16 = builder14.optionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test775");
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
        boolean boolean41 = option15.hasArgs();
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
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
    }

    @Test
    public void test776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test776");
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
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options4.getOptionGroups();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection12 = options4.getOptionGroups();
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
    }

    @Test
    public void test777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test777");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder8.required(true);
        org.apache.commons.cli.Option.Builder builder11 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder8.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test778");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null hi! [ARG] :: null :: class java.lang.String ]", "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", false, "[--[]]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test779");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder13 = builder9.required(false);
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
    public void test780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test780");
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
        java.lang.String[] strArray14 = option10.getValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(strArray14);
    }

    @Test
    public void test781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test781");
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
        java.util.Collection<java.lang.String> strCollection23 = optionGroup0.getNames();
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
        org.junit.Assert.assertNotNull(strCollection23);
    }

    @Test
    public void test782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test782");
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
        boolean boolean17 = option10.isRequired();
        java.lang.String str18 = option10.getOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes19 = option10.getDeprecated();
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
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(strArray16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(deprecatedAttributes19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test783");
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
        java.util.List<?> wildcardList55 = options54.getRequiredOptions();
        java.lang.String str56 = options54.toString();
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
        org.junit.Assert.assertNotNull(wildcardList55);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]" + "'", str56, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
    }

    @Test
    public void test784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test784");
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
        java.lang.String[] strArray23 = option10.getValues();
        option10.setValueSeparator('4');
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
        org.junit.Assert.assertNull(strArray23);
    }

    @Test
    public void test785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test785");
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
        boolean boolean15 = option10.acceptsArg();
        char char16 = option10.getValueSeparator();
        boolean boolean17 = option10.hasArgs();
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
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '\000' + "'", char16 == '\000');
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test786");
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
        java.lang.Object obj17 = option10.getType();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option10.getConverter();
        java.lang.String[] strArray19 = option10.getValues();
        java.lang.Object obj20 = option10.getType();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertNull(strArray19);
        org.junit.Assert.assertNotNull(obj20);
        org.junit.Assert.assertEquals(obj20.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj20), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj20), "class java.lang.String");
        org.junit.Assert.assertNull(str21);
    }

    @Test
    public void test787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test787");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes8 = null;
        org.apache.commons.cli.Option.Builder builder9 = builder7.deprecated(deprecatedAttributes8);
        org.apache.commons.cli.Option.Builder builder11 = builder9.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test788");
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
        java.lang.String str19 = option10.getValue("[]");
        boolean boolean20 = option10.hasArgName();
        java.lang.String str21 = option10.toDeprecatedString();
        java.lang.String str22 = option10.getKey();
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
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[]" + "'", str19, "[]");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[]" + "'", str22, "[]");
    }

    @Test
    public void test789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test789");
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
        java.util.List<java.lang.String> strList25 = options23.getMatchingOptions("");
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
        org.junit.Assert.assertNotNull(strList25);
    }

    @Test
    public void test790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test790");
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
        boolean boolean17 = option10.requiresArg();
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test791");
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
        org.apache.commons.cli.Options options21 = new org.apache.commons.cli.Options();
        java.lang.String str22 = options21.toString();
        java.util.List<org.apache.commons.cli.Option> optionList23 = options21.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList24 = options21.helpOptions();
        org.apache.commons.cli.Options options25 = new org.apache.commons.cli.Options();
        java.lang.String str26 = options25.toString();
        java.util.List<org.apache.commons.cli.Option> optionList27 = options25.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList28 = options25.helpOptions();
        org.apache.commons.cli.Options options29 = options21.addOptions(options25);
        boolean boolean31 = options25.hasOption("hi!");
        boolean boolean33 = options25.hasOption("[]");
        boolean boolean35 = options25.hasLongOption("hi!");
        boolean boolean37 = options25.hasOption("");
        java.util.List<java.lang.String> strList39 = options25.getMatchingOptions("");
        boolean boolean41 = options25.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        boolean boolean42 = option10.equals((java.lang.Object) "[ Options: [ short {} ] [ long {} ]");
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
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str22, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList23);
        org.junit.Assert.assertNotNull(optionList24);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str26, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList27);
        org.junit.Assert.assertNotNull(optionList28);
        org.junit.Assert.assertNotNull(options29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(strList39);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
    }

    @Test
    public void test792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test792");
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
        org.apache.commons.cli.OptionGroup optionGroup41 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str42 = optionGroup41.getSelected();
        java.util.Collection<java.lang.String> strCollection43 = optionGroup41.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection44 = optionGroup41.getOptions();
        java.lang.String str45 = optionGroup41.getSelected();
        boolean boolean46 = optionGroup41.isSelected();
        org.apache.commons.cli.Options options47 = new org.apache.commons.cli.Options();
        boolean boolean49 = options47.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option option51 = options47.getOption("hi!");
        java.util.List<java.lang.String> strList53 = options47.getMatchingOptions("[]");
        org.apache.commons.cli.Option.Builder builder54 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder56 = builder54.argName("");
        org.apache.commons.cli.Option.Builder builder58 = builder56.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder59 = builder58.hasArgs();
        org.apache.commons.cli.Option.Builder builder61 = builder58.hasArg(true);
        org.apache.commons.cli.Option.Builder builder63 = builder58.longOpt("[]");
        org.apache.commons.cli.Option option64 = builder58.build();
        boolean boolean65 = option64.isRequired();
        boolean boolean66 = option64.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter67 = option64.getConverter();
        java.lang.String str68 = option64.getLongOpt();
        java.lang.Object obj69 = option64.clone();
        boolean boolean70 = option64.hasArg();
        boolean boolean71 = option64.hasOptionalArg();
        org.apache.commons.cli.Options options72 = options47.addOption(option64);
        optionGroup41.setSelected(option64);
        org.apache.commons.cli.Options options74 = options8.addOptionGroup(optionGroup41);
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
        org.junit.Assert.assertNull(str42);
        org.junit.Assert.assertNotNull(strCollection43);
        org.junit.Assert.assertNotNull(optionCollection44);
        org.junit.Assert.assertNull(str45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNull(option51);
        org.junit.Assert.assertNotNull(strList53);
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(builder56);
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertNotNull(builder59);
        org.junit.Assert.assertNotNull(builder61);
        org.junit.Assert.assertNotNull(builder63);
        org.junit.Assert.assertNotNull(option64);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertNotNull(wildcardConverter67);
        org.junit.Assert.assertEquals("'" + str68 + "' != '" + "[]" + "'", str68, "[]");
        org.junit.Assert.assertNotNull(obj69);
        org.junit.Assert.assertEquals(obj69.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj69), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj69), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertNotNull(options72);
        org.junit.Assert.assertNotNull(options74);
    }

    @Test
    public void test793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test793");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", true, "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Options ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test794");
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
        option31.setRequired(true);
        option31.setArgName("");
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
    }

    @Test
    public void test795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test795");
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
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options17 = options8.addOption("[ Option null [][ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]", "", true, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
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
        org.junit.Assert.assertNotNull(optionGroupCollection12);
    }

    @Test
    public void test796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test796");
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
        org.apache.commons.cli.Option option12 = options8.getOption("[--[]]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNotNull(wildcardList10);
        org.junit.Assert.assertNull(option12);
    }

    @Test
    public void test797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test797");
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
        java.lang.String str21 = option10.getSince();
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
    public void test798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test798");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder8 = builder7.required();
        org.apache.commons.cli.Option.Builder builder10 = builder7.longOpt("hi!");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test799");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes17 = null;
        org.apache.commons.cli.Option.Builder builder18 = builder14.deprecated(deprecatedAttributes17);
        org.apache.commons.cli.Option.Builder builder20 = builder18.hasArg(true);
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
        org.junit.Assert.assertNotNull(builder20);
    }

    @Test
    public void test800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test800");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[--[]]", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test801");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.requiresArg();
        boolean boolean12 = option10.isValuesEmpty();
        boolean boolean13 = option10.hasArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test802");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder10 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder11 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder15 = builder13.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder17 = builder13.hasArg(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder19 = builder13.option("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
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
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
    }

    @Test
    public void test803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test803");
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
        java.util.Collection<org.apache.commons.cli.Option> optionCollection21 = optionGroup11.getOptions();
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
        org.junit.Assert.assertNotNull(optionCollection21);
    }

    @Test
    public void test804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test804");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        boolean boolean3 = options0.hasShortOption("hi!");
        boolean boolean5 = options0.hasLongOption("hi!");
        org.apache.commons.cli.Option option7 = options0.getOption("[ Options: [ short {} ] [ long {} ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options12 = options0.addOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", "[ Option null [] [ARG] :: null :: class java.lang.String ]", false, "[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNull(option7);
    }

    @Test
    public void test805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test805");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        org.apache.commons.cli.Option option4 = null;
        optionGroup0.setSelected(option4);
        java.lang.String str6 = optionGroup0.toString();
        java.lang.String str7 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection8 = optionGroup0.getOptions();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(optionCollection8);
    }

    @Test
    public void test806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test806");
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
        boolean boolean12 = options4.hasLongOption("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("");
        org.apache.commons.cli.Option.Builder builder17 = builder15.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArgs();
        org.apache.commons.cli.Option.Builder builder20 = builder17.hasArg(true);
        org.apache.commons.cli.Option.Builder builder22 = builder17.longOpt("[]");
        org.apache.commons.cli.Option option23 = builder17.build();
        boolean boolean24 = option23.isRequired();
        boolean boolean25 = option23.isValuesEmpty();
        java.lang.String str26 = option23.getKey();
        java.lang.String str27 = option23.toString();
        boolean boolean28 = option23.hasOptionalArg();
        org.apache.commons.cli.OptionGroup optionGroup29 = options4.getOptionGroup(option23);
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
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "[]" + "'", str26, "[]");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str27, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNull(optionGroup29);
    }

    @Test
    public void test807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test807");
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
        java.lang.Object obj16 = option10.clone();
        boolean boolean17 = option10.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test808");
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
        java.lang.String str29 = option21.getValue("[ Options: [ short {} ] [ long {} ]");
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
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str29, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test809");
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
        java.util.List<java.lang.String> strList27 = options0.getMatchingOptions("");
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
        org.junit.Assert.assertNotNull(strList27);
    }

    @Test
    public void test810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test810");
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
        java.util.List<org.apache.commons.cli.Option> optionList11 = options4.helpOptions();
        org.apache.commons.cli.Option option13 = options4.getOption("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionList11);
        org.junit.Assert.assertNull(option13);
    }

    @Test
    public void test811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test811");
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
        org.apache.commons.cli.Converter<?, ?> wildcardConverter26 = option23.getConverter();
        boolean boolean27 = option23.isDeprecated();
        boolean boolean28 = option23.hasArg();
        option23.setValueSeparator(' ');
        org.apache.commons.cli.OptionGroup optionGroup31 = options8.getOptionGroup(option23);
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
        org.junit.Assert.assertNotNull(wildcardConverter26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNull(optionGroup31);
    }

    @Test
    public void test812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test812");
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
        int int15 = option10.getArgs();
        java.lang.Object obj16 = option10.getType();
        char char17 = option10.getValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 1 + "'", int15 == 1);
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '\000' + "'", char17 == '\000');
    }

    @Test
    public void test813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test813");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.valueSeparator('4');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder6.deprecated(deprecatedAttributes9);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option11 = builder10.build();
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
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test814");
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
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options32 = options29.addOption("[--[]]", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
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
    }

    @Test
    public void test815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test815");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.since("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder9.numberOfArgs(10);
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArg();
        org.apache.commons.cli.Option.Builder builder14 = builder12.valueSeparator('a');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test816");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = null;
        org.apache.commons.cli.Option.Builder builder8 = builder2.deprecated(deprecatedAttributes7);
        java.lang.Class<?> wildcardClass9 = builder2.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test817");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder0.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder7 = builder4.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test818");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder8 = builder5.required();
        org.apache.commons.cli.Option.Builder builder10 = builder5.desc("[]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test819");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder11 = builder9.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test820");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.since("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder9.numberOfArgs(10);
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes13 = null;
        org.apache.commons.cli.Option.Builder builder14 = builder12.deprecated(deprecatedAttributes13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option15 = builder14.get();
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
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test821");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.desc("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder7 = builder3.numberOfArgs((int) (byte) 10);
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test822");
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
        boolean boolean31 = options8.hasOption("[--[]]");
        boolean boolean33 = options8.hasShortOption("[]");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection34 = options8.getOptions();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options38 = options8.addOption("", true, "[--[]]");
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
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(optionCollection34);
    }

    @Test
    public void test823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test823");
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
        boolean boolean18 = option10.isDeprecated();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test824");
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
        java.lang.String[] strArray38 = option15.getValues();
        option15.setRequired(true);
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
        org.junit.Assert.assertNull(strArray38);
    }

    @Test
    public void test825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test825");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("");
        org.apache.commons.cli.Option.Builder builder11 = builder9.optionalArg(true);
        org.apache.commons.cli.Option option12 = builder9.build();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(option12);
    }

    @Test
    public void test826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test826");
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
        option10.clearValues();
        option10.setValueSeparator('a');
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
    }

    @Test
    public void test827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test827");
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
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection10 = options8.getOptionGroups();
        boolean boolean12 = options8.hasLongOption("[ Option null [][ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNotNull(optionGroupCollection10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test828");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        org.apache.commons.cli.Option option4 = null;
        optionGroup0.setSelected(option4);
        java.lang.String str6 = optionGroup0.toString();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(strCollection7);
    }

    @Test
    public void test829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test829");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        boolean boolean2 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        org.apache.commons.cli.Option.Builder builder4 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder6 = builder4.argName("");
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder8.hasArg(true);
        org.apache.commons.cli.Option.Builder builder13 = builder8.longOpt("[]");
        org.apache.commons.cli.Option option14 = builder8.build();
        option14.setArgs((int) ' ');
        boolean boolean17 = option14.hasLongOpt();
        char char18 = option14.getValueSeparator();
        optionGroup0.setSelected(option14);
        boolean boolean20 = optionGroup0.isRequired();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(strCollection3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '\000' + "'", char18 == '\000');
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test830");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        java.lang.String str11 = option10.getValue();
        option10.clearValues();
        int int13 = option10.getId();
        char char14 = option10.getValueSeparator();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter15 = option10.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 91 + "'", int13 == 91);
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '\000' + "'", char14 == '\000');
        org.junit.Assert.assertNotNull(wildcardConverter15);
    }

    @Test
    public void test831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test831");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder5.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test832");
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
        java.lang.String[] strArray15 = option10.getValues();
        int int16 = option10.getArgs();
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(strArray15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 1 + "'", int16 == 1);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str17, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test833");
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
        boolean boolean20 = options0.hasShortOption("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection21 = options0.getOptionGroups();
        boolean boolean23 = options0.hasShortOption("[ Option null [][ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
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
        org.junit.Assert.assertNotNull(optionGroupCollection21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test834");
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
        boolean boolean20 = options0.hasShortOption("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection21 = options0.getOptionGroups();
        java.util.List<org.apache.commons.cli.Option> optionList22 = options0.helpOptions();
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
        org.junit.Assert.assertNotNull(optionGroupCollection21);
        org.junit.Assert.assertNotNull(optionList22);
    }

    @Test
    public void test835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test835");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator('#');
        org.apache.commons.cli.Option option9 = builder8.build();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter10 = option9.getConverter();
        option9.setArgName("[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertNotNull(wildcardConverter10);
    }

    @Test
    public void test836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test836");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder10.required(false);
        org.apache.commons.cli.Option.Builder builder14 = builder12.desc("[--[]]");
        org.apache.commons.cli.Option.Builder builder16 = builder12.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder18 = builder12.hasArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
    }

    @Test
    public void test837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test837");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes11 = null;
        org.apache.commons.cli.Option.Builder builder12 = builder9.deprecated(deprecatedAttributes11);
        org.apache.commons.cli.Option.Builder builder13 = builder9.valueSeparator();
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
    public void test838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test838");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        java.lang.String str11 = option10.getArgName();
        java.lang.String str12 = option10.getArgName();
        java.lang.Object obj13 = option10.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertNotNull(obj13);
        org.junit.Assert.assertEquals(obj13.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj13), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj13), "class java.lang.String");
    }

    @Test
    public void test839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test839");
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
        option15.clearValues();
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
    }

    @Test
    public void test840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test840");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder10 = builder6.argName("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Options ]");
        org.apache.commons.cli.Option.Builder builder12 = builder10.hasArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test841");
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
        org.apache.commons.cli.Option.Builder builder22 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder24 = builder22.argName("");
        org.apache.commons.cli.Option.Builder builder26 = builder24.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder27 = builder26.hasArgs();
        org.apache.commons.cli.Option.Builder builder29 = builder26.hasArg(true);
        org.apache.commons.cli.Option.Builder builder31 = builder26.longOpt("[]");
        org.apache.commons.cli.Option option32 = builder26.build();
        option32.setArgs((int) ' ');
        boolean boolean35 = option32.hasLongOpt();
        char char36 = option32.getValueSeparator();
        boolean boolean37 = option32.isValuesEmpty();
        org.apache.commons.cli.OptionGroup optionGroup38 = optionGroup11.addOption(option32);
        java.util.Collection<java.lang.String> strCollection39 = optionGroup11.getNames();
        org.apache.commons.cli.Option.Builder builder40 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder42 = builder40.argName("");
        org.apache.commons.cli.Option.Builder builder44 = builder42.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder45 = builder44.hasArgs();
        org.apache.commons.cli.Option.Builder builder47 = builder44.hasArg(true);
        org.apache.commons.cli.Option.Builder builder49 = builder44.longOpt("[]");
        org.apache.commons.cli.Option option50 = builder44.build();
        boolean boolean51 = option50.isRequired();
        boolean boolean52 = option50.isValuesEmpty();
        java.util.List<java.lang.String> strList53 = option50.getValuesList();
        option50.setLongOpt("[ Options: [ short {} ] [ long {} ]");
        int int56 = option50.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup57 = optionGroup11.addOption(option50);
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
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(option32);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + char36 + "' != '" + '\000' + "'", char36 == '\000');
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(optionGroup38);
        org.junit.Assert.assertNotNull(strCollection39);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(option50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertNotNull(strList53);
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 1 + "'", int56 == 1);
        org.junit.Assert.assertNotNull(optionGroup57);
    }

    @Test
    public void test842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test842");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = null;
        org.apache.commons.cli.Option.Builder builder8 = builder2.deprecated(deprecatedAttributes7);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder2.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder11 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder13 = builder2.desc("[ Options: [ short {} ] [ long {} ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder15 = builder2.option("[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]");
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
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test843");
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
        java.util.List<java.lang.String> strList30 = options8.getMatchingOptions("[ Options: [ short {} ] [ long {} ]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection31 = options8.getOptionGroups();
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
        org.junit.Assert.assertNotNull(strList30);
        org.junit.Assert.assertNotNull(optionGroupCollection31);
    }

    @Test
    public void test844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test844");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes17 = null;
        org.apache.commons.cli.Option.Builder builder18 = builder14.deprecated(deprecatedAttributes17);
        org.apache.commons.cli.Option.Builder builder19 = builder18.deprecated();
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
        org.junit.Assert.assertNotNull(builder19);
    }

    @Test
    public void test845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test845");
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
        option10.processValue("");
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
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(strList15);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[--hi!]" + "'", str18, "[--hi!]");
    }

    @Test
    public void test846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test846");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder10 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder12 = builder6.longOpt("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArgs();
        org.apache.commons.cli.Option.Builder builder16 = builder14.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
    }

    @Test
    public void test847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test847");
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
        option10.clearValues();
        java.lang.Class<?> wildcardClass21 = option10.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass21);
    }

    @Test
    public void test848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test848");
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
        java.util.Collection<java.lang.String> strCollection21 = optionGroup11.getNames();
        boolean boolean22 = optionGroup11.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection23 = optionGroup11.getOptions();
        boolean boolean24 = optionGroup11.isSelected();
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
        org.junit.Assert.assertNotNull(strCollection21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(optionCollection23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test849");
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
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection41 = options36.getOptionGroups();
        java.util.List<org.apache.commons.cli.Option> optionList42 = options36.helpOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection43 = options36.getOptionGroups();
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
        org.junit.Assert.assertNotNull(optionGroupCollection41);
        org.junit.Assert.assertNotNull(optionList42);
        org.junit.Assert.assertNotNull(optionGroupCollection43);
    }

    @Test
    public void test850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test850");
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
        option10.clearValues();
        boolean boolean22 = option10.hasOptionalArg();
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test851");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs(1);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = null;
        org.apache.commons.cli.Option.Builder builder13 = builder7.deprecated(deprecatedAttributes12);
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test852");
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
        char char16 = option10.getValueSeparator();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes17 = option10.getDeprecated();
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
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '\000' + "'", char16 == '\000');
        org.junit.Assert.assertNull(deprecatedAttributes17);
    }

    @Test
    public void test853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test853");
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
        boolean boolean22 = options0.hasOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        boolean boolean24 = options0.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options29 = options0.addOption("[]", "hi!", false, "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Options ]");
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test854");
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
        java.lang.Object obj17 = option10.getType();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option10.getConverter();
        java.lang.String str19 = option10.getKey();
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
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[]" + "'", str19, "[]");
    }

    @Test
    public void test855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test855");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder0.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder6.hasArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test856");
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
        boolean boolean18 = option10.acceptsArg();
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test857");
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
        java.lang.String str21 = option10.getValue("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        char char22 = option10.getValueSeparator();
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]" + "'", str21, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '\000' + "'", char22 == '\000');
    }

    @Test
    public void test858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test858");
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
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection41 = options36.getOptionGroups();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options44 = options36.addOption("[ Option null hi! [ARG] :: null :: class java.lang.String ]", "[ Option null [] [ARG] :: null :: class java.lang.String ]");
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
        org.junit.Assert.assertNotNull(optionGroupCollection41);
    }

    @Test
    public void test859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test859");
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
        option10.setLongOpt("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        java.lang.String str19 = option10.getValue("[--[]]");
        java.lang.String str20 = option10.toString();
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
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[--[]]" + "'", str19, "[--[]]");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Option null [ Option null [] [ARG] :: null :: class java.lang.String ] [ARG] :: null :: class java.lang.String ]" + "'", str20, "[ Option null [ Option null [] [ARG] :: null :: class java.lang.String ] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test860");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertNotNull(strCollection4);
    }

    @Test
    public void test861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test861");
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
        boolean boolean38 = option31.requiresArg();
        java.lang.String str39 = option31.getDescription();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes40 = option31.getDeprecated();
        java.lang.String[] strArray41 = option31.getValues();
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
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNull(str39);
        org.junit.Assert.assertNull(deprecatedAttributes40);
        org.junit.Assert.assertNull(strArray41);
    }

    @Test
    public void test862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test862");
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
            org.apache.commons.cli.Options options18 = options8.addOption("[ Option null [] [ARG] :: null :: class java.lang.String ]", "[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]");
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
    public void test863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test863");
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
        java.lang.String str20 = optionGroup11.toString();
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
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[]" + "'", str20, "[]");
    }

    @Test
    public void test864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test864");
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
        org.apache.commons.cli.Option.Builder builder37 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder39 = builder37.argName("");
        org.apache.commons.cli.Option.Builder builder41 = builder39.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder42 = builder41.hasArgs();
        org.apache.commons.cli.Option.Builder builder44 = builder41.hasArg(true);
        org.apache.commons.cli.Option.Builder builder46 = builder41.longOpt("[]");
        org.apache.commons.cli.Option option47 = builder41.build();
        boolean boolean48 = option47.isRequired();
        boolean boolean49 = option47.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter50 = option47.getConverter();
        boolean boolean51 = option47.isDeprecated();
        boolean boolean52 = option47.hasArg();
        option47.clearValues();
        boolean boolean54 = option47.hasOptionalArg();
        boolean boolean55 = option47.hasArgName();
        option47.setOptionalArg(false);
        org.apache.commons.cli.Options options58 = options36.addOption(option47);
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
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(option47);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNotNull(wildcardConverter50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNotNull(options58);
    }

    @Test
    public void test865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test865");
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
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection11 = options4.getOptionGroups();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options16 = options4.addOption("", "[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]", true, "[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]");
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
        org.junit.Assert.assertNotNull(optionGroupCollection11);
    }

    @Test
    public void test866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test866");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder8.required(true);
        org.apache.commons.cli.Option.Builder builder11 = builder8.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test867");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.since("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder8.hasArg(false);
        org.apache.commons.cli.Option.Builder builder12 = builder10.hasArg(false);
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
    public void test868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test868");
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
        java.lang.String str20 = option10.getValue((int) ' ');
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
        org.junit.Assert.assertNull(str20);
    }

    @Test
    public void test869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test869");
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
        java.lang.String str12 = options4.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options4.helpOptions();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options18 = options4.addOption("[ Option null [][ARG...] :: null :: class java.lang.String ]", "", false, "[ Option null [][ARG...] :: null :: class java.lang.String ]");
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
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
    }

    @Test
    public void test870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test870");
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
        java.lang.String str17 = option10.getOpt();
        option10.setArgName("");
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
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test871");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder4.required();
        org.apache.commons.cli.Option.Builder builder6 = builder5.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test872");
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
        org.apache.commons.cli.Option.Builder builder16 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder18 = builder16.argName("");
        org.apache.commons.cli.Option.Builder builder20 = builder18.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder21 = builder20.hasArgs();
        org.apache.commons.cli.Option.Builder builder23 = builder20.hasArg(true);
        org.apache.commons.cli.Option.Builder builder25 = builder20.longOpt("[]");
        org.apache.commons.cli.Option option26 = builder20.build();
        option26.setArgs((int) ' ');
        int int29 = option26.getId();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes30 = option26.getDeprecated();
        org.apache.commons.cli.OptionGroup optionGroup31 = options15.getOptionGroup(option26);
        boolean boolean32 = option26.hasArg();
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
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(option26);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 91 + "'", int29 == 91);
        org.junit.Assert.assertNull(deprecatedAttributes30);
        org.junit.Assert.assertNull(optionGroup31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test873");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[--hi!]", "", false, "[ Option null hi! [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test874");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", "[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]", true, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test875");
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
        java.lang.Object obj26 = option17.getType();
        option17.setOptionalArg(true);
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
        org.junit.Assert.assertNotNull(obj26);
        org.junit.Assert.assertEquals(obj26.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj26), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj26), "class java.lang.String");
    }

    @Test
    public void test876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test876");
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
        java.lang.Object obj16 = option10.getType();
        java.lang.String str18 = option10.getValue((int) '#');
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
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "class java.lang.String");
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test877");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup4 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str5 = optionGroup4.getSelected();
        optionGroup4.setRequired(false);
        org.apache.commons.cli.Options options8 = options0.addOptionGroup(optionGroup4);
        org.apache.commons.cli.Option option10 = options0.getOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        java.lang.String str12 = options11.toString();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options11.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options11.helpOptions();
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.lang.String str16 = options15.toString();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options15.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options15.helpOptions();
        org.apache.commons.cli.Options options19 = options11.addOptions(options15);
        boolean boolean21 = options19.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options22 = new org.apache.commons.cli.Options();
        java.lang.String str23 = options22.toString();
        java.util.List<org.apache.commons.cli.Option> optionList24 = options22.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList25 = options22.helpOptions();
        org.apache.commons.cli.Options options26 = options19.addOptions(options22);
        boolean boolean28 = options22.hasShortOption("");
        org.apache.commons.cli.Options options29 = options0.addOptions(options22);
        org.apache.commons.cli.OptionGroup optionGroup30 = new org.apache.commons.cli.OptionGroup();
        optionGroup30.setRequired(false);
        java.lang.String str33 = optionGroup30.getSelected();
        java.lang.String str34 = optionGroup30.toString();
        org.apache.commons.cli.Options options35 = options29.addOptionGroup(optionGroup30);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNull(option10);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str12, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str23, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList24);
        org.junit.Assert.assertNotNull(optionList25);
        org.junit.Assert.assertNotNull(options26);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(options29);
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "[]" + "'", str34, "[]");
        org.junit.Assert.assertNotNull(options35);
    }

    @Test
    public void test878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test878");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        org.apache.commons.cli.Option option4 = null;
        optionGroup0.setSelected(option4);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        java.lang.String str7 = optionGroup0.toString();
        java.lang.String str8 = optionGroup0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "[]" + "'", str7, "[]");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
    }

    @Test
    public void test879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test879");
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
        optionGroup11.setRequired(false);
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test880");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "[]", true, "[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test881");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("");
        org.apache.commons.cli.Option option10 = builder7.get();
        org.apache.commons.cli.Option.Builder builder12 = builder7.longOpt("[ Option null [ Option null [] [ARG] :: null :: class java.lang.String ] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test882");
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
        java.util.Collection<org.apache.commons.cli.Option> optionCollection27 = options26.getOptions();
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
        org.junit.Assert.assertNotNull(optionCollection27);
    }

    @Test
    public void test883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test883");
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
        java.lang.Object obj17 = option10.getType();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option10.getConverter();
        java.lang.String[] strArray19 = option10.getValues();
        java.lang.String str20 = option10.getDescription();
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
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertNotNull(wildcardConverter18);
        org.junit.Assert.assertNull(strArray19);
        org.junit.Assert.assertNull(str20);
    }

    @Test
    public void test884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test884");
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
        java.util.Collection<org.apache.commons.cli.Option> optionCollection11 = options4.getOptions();
        boolean boolean13 = options4.hasOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(optionCollection11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test885");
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
        org.apache.commons.cli.Options options41 = new org.apache.commons.cli.Options();
        java.lang.String str42 = options41.toString();
        java.util.List<org.apache.commons.cli.Option> optionList43 = options41.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList44 = options41.helpOptions();
        org.apache.commons.cli.Options options45 = new org.apache.commons.cli.Options();
        java.lang.String str46 = options45.toString();
        java.util.List<org.apache.commons.cli.Option> optionList47 = options45.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList48 = options45.helpOptions();
        org.apache.commons.cli.Options options49 = options41.addOptions(options45);
        boolean boolean51 = options49.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options52 = new org.apache.commons.cli.Options();
        java.lang.String str53 = options52.toString();
        java.util.List<org.apache.commons.cli.Option> optionList54 = options52.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList55 = options52.helpOptions();
        org.apache.commons.cli.Options options56 = options49.addOptions(options52);
        boolean boolean58 = options52.hasShortOption("");
        org.apache.commons.cli.OptionGroup optionGroup59 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str60 = optionGroup59.getSelected();
        java.util.Collection<java.lang.String> strCollection61 = optionGroup59.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection62 = optionGroup59.getOptions();
        boolean boolean63 = optionGroup59.isRequired();
        org.apache.commons.cli.Options options64 = options52.addOptionGroup(optionGroup59);
        org.apache.commons.cli.Option.Builder builder65 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder67 = builder65.argName("");
        org.apache.commons.cli.Option.Builder builder69 = builder67.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder70 = builder69.hasArgs();
        org.apache.commons.cli.Option.Builder builder72 = builder69.hasArg(true);
        org.apache.commons.cli.Option.Builder builder74 = builder69.longOpt("[]");
        org.apache.commons.cli.Option option75 = builder69.build();
        boolean boolean76 = option75.isRequired();
        boolean boolean77 = option75.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter78 = option75.getConverter();
        java.lang.String str79 = option75.getLongOpt();
        java.lang.String str81 = option75.getValue("[]");
        org.apache.commons.cli.OptionGroup optionGroup82 = optionGroup59.addOption(option75);
        org.apache.commons.cli.Options options83 = options8.addOptionGroup(optionGroup82);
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
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str42, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList43);
        org.junit.Assert.assertNotNull(optionList44);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str46, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList47);
        org.junit.Assert.assertNotNull(optionList48);
        org.junit.Assert.assertNotNull(options49);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str53, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList54);
        org.junit.Assert.assertNotNull(optionList55);
        org.junit.Assert.assertNotNull(options56);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertNull(str60);
        org.junit.Assert.assertNotNull(strCollection61);
        org.junit.Assert.assertNotNull(optionCollection62);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertNotNull(options64);
        org.junit.Assert.assertNotNull(builder65);
        org.junit.Assert.assertNotNull(builder67);
        org.junit.Assert.assertNotNull(builder69);
        org.junit.Assert.assertNotNull(builder70);
        org.junit.Assert.assertNotNull(builder72);
        org.junit.Assert.assertNotNull(builder74);
        org.junit.Assert.assertNotNull(option75);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + true + "'", boolean77 == true);
        org.junit.Assert.assertNotNull(wildcardConverter78);
        org.junit.Assert.assertEquals("'" + str79 + "' != '" + "[]" + "'", str79, "[]");
        org.junit.Assert.assertEquals("'" + str81 + "' != '" + "[]" + "'", str81, "[]");
        org.junit.Assert.assertNotNull(optionGroup82);
        org.junit.Assert.assertNotNull(options83);
    }

    @Test
    public void test886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test886");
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
        boolean boolean27 = option23.isDeprecated();
        option23.setOptionalArg(true);
        boolean boolean30 = option23.isDeprecated();
        boolean boolean31 = option23.hasValueSeparator();
        optionGroup9.setSelected(option23);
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
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test887");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder6 = builder4.longOpt("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder8 = builder4.desc("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Options ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test888");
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
        option10.processValue("");
        option10.setOptionalArg(false);
        java.lang.String str23 = option10.getOpt();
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
        org.junit.Assert.assertNull(str23);
    }

    @Test
    public void test889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test889");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        org.apache.commons.cli.Option option3 = options0.getOption("[]");
        java.util.List<org.apache.commons.cli.Option> optionList4 = options0.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup5 = new org.apache.commons.cli.OptionGroup();
        org.apache.commons.cli.Options options6 = options0.addOptionGroup(optionGroup5);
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
        java.lang.String str21 = option17.toDeprecatedString();
        java.util.List<java.lang.String> strList22 = option17.getValuesList();
        int int23 = option17.getArgs();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter24 = option17.getConverter();
        boolean boolean25 = option17.isValuesEmpty();
        org.apache.commons.cli.Options options26 = options6.addOption(option17);
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNull(option3);
        org.junit.Assert.assertNotNull(optionList4);
        org.junit.Assert.assertNotNull(options6);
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertNotNull(strList22);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 1 + "'", int23 == 1);
        org.junit.Assert.assertNotNull(wildcardConverter24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(options26);
    }

    @Test
    public void test890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest1.test890");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null [] [ARG] :: null :: class java.lang.String ]", "[ Options: [ short {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [][ARG...] :: null :: class java.lang.String ]} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }
}

