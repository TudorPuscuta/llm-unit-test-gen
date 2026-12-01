package org.apache.commons.cli;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class OptionsRandoopTest10 {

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
    public void test5001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5001");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("");
        org.apache.commons.cli.Option option10 = builder9.get();
        java.lang.Object obj11 = null;
        boolean boolean12 = option10.equals(obj11);
        boolean boolean13 = option10.hasArgs();
        java.lang.String str14 = option10.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[ Option null  :: null :: class java.lang.String ]" + "'", str14, "[ Option null  :: null :: class java.lang.String ]");
    }

    @Test
    public void test5002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5002");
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
        java.lang.String str22 = option10.getValue("[]");
        int int23 = option10.getId();
        java.lang.String str24 = option10.toString();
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
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[]" + "'", str22, "[]");
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 91 + "'", int23 == 91);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str24, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test5003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5003");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null  :: null :: class java.lang.String ]", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5004");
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
        boolean boolean39 = options26.hasLongOption("");
        java.util.List<org.apache.commons.cli.Option> optionList40 = options26.helpOptions();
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
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(optionList40);
    }

    @Test
    public void test5005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5005");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null [] [ARG] :: [ Option null [ Option null [] [ARG] :: null :: class java.lang.String ] [ARG] :: null :: class java.lang.String ] :: class java.lang.String ]", "[ Option null [] [ARG] :: [ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] :: class java.lang.String ]", false, "[ Option null [ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ], []=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ], []=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ARG] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5006");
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
        boolean boolean23 = option10.acceptsArg();
        java.lang.String str24 = option10.getArgName();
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
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
    }

    @Test
    public void test5007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5007");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        option10.setArgs((int) ' ');
        boolean boolean13 = option10.hasLongOpt();
        option10.setDescription("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = option10.addValue("[ Option null hi! [ARG] :: [ Option null hi! :: null :: class java.lang.String ] :: class java.lang.String ]");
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
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test5008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5008");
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
        optionGroup11.setRequired(false);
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
        java.lang.Object obj39 = option34.clone();
        java.lang.String str40 = option34.getValue();
        option34.setArgName("[]");
        org.apache.commons.cli.Converter<?, ?> wildcardConverter43 = option34.getConverter();
        boolean boolean44 = option34.requiresArg();
        java.lang.String str46 = option34.getValue("[]");
        java.lang.String str47 = option34.getSince();
        org.apache.commons.cli.OptionGroup optionGroup48 = optionGroup11.addOption(option34);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection49 = optionGroup48.getOptions();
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
        org.junit.Assert.assertNotNull(obj39);
        org.junit.Assert.assertEquals(obj39.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj39), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj39), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str40);
        org.junit.Assert.assertNotNull(wildcardConverter43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "[]" + "'", str46, "[]");
        org.junit.Assert.assertNull(str47);
        org.junit.Assert.assertNotNull(optionGroup48);
        org.junit.Assert.assertNotNull(optionCollection49);
    }

    @Test
    public void test5009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5009");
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
        boolean boolean23 = option10.isDeprecated();
        option10.setValueSeparator('4');
        java.lang.String str26 = option10.getOpt();
        java.lang.String str27 = option10.getKey();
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
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
    }

    @Test
    public void test5010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5010");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        boolean boolean3 = options0.hasShortOption("[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]");
        boolean boolean5 = options0.hasLongOption("[ Option null [ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ], []=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ], []=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test5011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5011");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("");
        org.apache.commons.cli.Option option10 = builder7.get();
        org.apache.commons.cli.Option.Builder builder12 = builder7.longOpt("[ Option null [ Option null [] [ARG] :: null :: class java.lang.String ] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder13 = builder7.deprecated();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = null;
        org.apache.commons.cli.Option.Builder builder15 = builder13.deprecated(deprecatedAttributes14);
        org.apache.commons.cli.Option.Builder builder16 = builder15.required();
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
    }

    @Test
    public void test5012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5012");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.lang.String str1 = options0.toString();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options0.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList3 = options0.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup4 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str5 = optionGroup4.getSelected();
        optionGroup4.setRequired(false);
        org.apache.commons.cli.Options options8 = options0.addOptionGroup(optionGroup4);
        java.lang.String str9 = optionGroup4.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection10 = optionGroup4.getOptions();
        boolean boolean11 = optionGroup4.isSelected();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNotNull(optionCollection10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test5013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5013");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("");
        org.apache.commons.cli.Option option10 = builder7.build();
        org.apache.commons.cli.Option.Builder builder11 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder11.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test5014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5014");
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
        org.apache.commons.cli.OptionGroup optionGroup21 = new org.apache.commons.cli.OptionGroup();
        optionGroup21.setRequired(false);
        boolean boolean24 = optionGroup21.isRequired();
        java.util.Collection<java.lang.String> strCollection25 = optionGroup21.getNames();
        java.lang.String str26 = optionGroup21.getSelected();
        boolean boolean27 = optionGroup21.isSelected();
        optionGroup21.setRequired(false);
        org.apache.commons.cli.Options options30 = options4.addOptionGroup(optionGroup21);
        org.apache.commons.cli.OptionGroup optionGroup31 = new org.apache.commons.cli.OptionGroup();
        optionGroup31.setRequired(false);
        boolean boolean34 = optionGroup31.isRequired();
        java.util.Collection<java.lang.String> strCollection35 = optionGroup31.getNames();
        org.apache.commons.cli.Option.Builder builder36 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder38 = builder36.argName("");
        org.apache.commons.cli.Option.Builder builder40 = builder38.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder41 = builder40.hasArgs();
        org.apache.commons.cli.Option.Builder builder43 = builder40.hasArg(true);
        org.apache.commons.cli.Option.Builder builder45 = builder40.longOpt("[]");
        org.apache.commons.cli.Option option46 = builder40.build();
        java.lang.String str47 = option46.getValue();
        option46.clearValues();
        boolean boolean49 = option46.hasArgName();
        org.apache.commons.cli.OptionGroup optionGroup50 = optionGroup31.addOption(option46);
        org.apache.commons.cli.Options options51 = options30.addOption(option46);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options54 = options51.addOption("[--[ Options: [ short {} ] [ long {} ], --[]]", "[--[ Options: [ short {} ] [ long {} ], --[]]");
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
        org.junit.Assert.assertNotNull(optionList19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str20, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(strCollection25);
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(options30);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(strCollection35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(option46);
        org.junit.Assert.assertNull(str47);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(optionGroup50);
        org.junit.Assert.assertNotNull(options51);
    }

    @Test
    public void test5015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5015");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.toString();
        java.lang.String str2 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        boolean boolean4 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[]" + "'", str1, "[]");
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test5016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5016");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder10 = builder6.argName("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Options ]");
        org.apache.commons.cli.Option.Builder builder12 = builder10.hasArg(true);
        org.apache.commons.cli.Option.Builder builder13 = builder10.valueSeparator();
        org.apache.commons.cli.Option.Builder builder15 = builder13.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder17 = builder13.longOpt("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes18 = null;
        org.apache.commons.cli.Option.Builder builder19 = builder17.deprecated(deprecatedAttributes18);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
    }

    @Test
    public void test5017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5017");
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
        java.util.Collection<org.apache.commons.cli.Option> optionCollection37 = options35.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection38 = options35.getOptionGroups();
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
        org.junit.Assert.assertNotNull(optionCollection37);
        org.junit.Assert.assertNotNull(optionGroupCollection38);
    }

    @Test
    public void test5018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5018");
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
        option10.clearValues();
        java.lang.String str19 = option10.getArgName();
        boolean boolean20 = option10.hasArgName();
        java.lang.String str22 = option10.getValue("[ Option null [] [ARG] :: [ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ] :: class java.lang.String ]");
        char char23 = option10.getValueSeparator();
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
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[ Option null [] [ARG] :: [ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ] :: class java.lang.String ]" + "'", str22, "[ Option null [] [ARG] :: [ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '\000' + "'", char23 == '\000');
    }

    @Test
    public void test5019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5019");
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
        java.util.List<?> wildcardList31 = options8.getRequiredOptions();
        boolean boolean33 = options8.hasLongOption("hi!");
        org.apache.commons.cli.Option option35 = options8.getOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Options ]");
        java.util.List<java.lang.String> strList37 = options8.getMatchingOptions("[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]");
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
        org.junit.Assert.assertNotNull(wildcardList31);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNull(option35);
        org.junit.Assert.assertNotNull(strList37);
    }

    @Test
    public void test5020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5020");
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
        org.apache.commons.cli.Option.Builder builder14 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder16 = builder14.required(false);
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
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test5021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5021");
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
        java.lang.Object obj34 = option28.clone();
        java.lang.Object obj35 = option28.clone();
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
        org.junit.Assert.assertNotNull(obj34);
        org.junit.Assert.assertEquals(obj34.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj34), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj34), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj35);
        org.junit.Assert.assertEquals(obj35.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj35), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj35), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test5022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5022");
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
        java.lang.String[] strArray18 = option10.getValues();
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
        org.junit.Assert.assertNull(strArray18);
    }

    @Test
    public void test5023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5023");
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
        org.apache.commons.cli.Option option13 = options4.getOption("hi!");
        org.apache.commons.cli.Option option15 = options4.getOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        boolean boolean17 = options4.hasOption("[ Option null [][ARG...] :: null :: class org.apache.commons.cli.OptionGroup ]");
        org.apache.commons.cli.Options options18 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection19 = options18.getOptions();
        boolean boolean21 = options18.hasShortOption("hi!");
        org.apache.commons.cli.Option option23 = options18.getOption("[]");
        org.apache.commons.cli.OptionGroup optionGroup24 = new org.apache.commons.cli.OptionGroup();
        boolean boolean25 = optionGroup24.isRequired();
        java.lang.String str26 = optionGroup24.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection27 = optionGroup24.getOptions();
        java.lang.String str28 = optionGroup24.getSelected();
        optionGroup24.setRequired(true);
        org.apache.commons.cli.Options options31 = options18.addOptionGroup(optionGroup24);
        org.apache.commons.cli.Options options32 = new org.apache.commons.cli.Options();
        java.lang.String str33 = options32.toString();
        java.util.List<org.apache.commons.cli.Option> optionList34 = options32.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList35 = options32.helpOptions();
        org.apache.commons.cli.Options options36 = new org.apache.commons.cli.Options();
        java.lang.String str37 = options36.toString();
        java.util.List<org.apache.commons.cli.Option> optionList38 = options36.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList39 = options36.helpOptions();
        org.apache.commons.cli.Options options40 = options32.addOptions(options36);
        boolean boolean42 = options36.hasOption("hi!");
        boolean boolean44 = options36.hasOption("[]");
        boolean boolean46 = options36.hasLongOption("hi!");
        org.apache.commons.cli.Options options47 = new org.apache.commons.cli.Options();
        java.lang.String str48 = options47.toString();
        java.util.List<org.apache.commons.cli.Option> optionList49 = options47.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList50 = options47.helpOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection51 = options47.getOptions();
        java.util.List<org.apache.commons.cli.Option> optionList52 = options47.helpOptions();
        org.apache.commons.cli.Options options53 = options36.addOptions(options47);
        org.apache.commons.cli.Options options54 = new org.apache.commons.cli.Options();
        java.lang.String str55 = options54.toString();
        java.util.List<org.apache.commons.cli.Option> optionList56 = options54.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList57 = options54.helpOptions();
        org.apache.commons.cli.Options options58 = new org.apache.commons.cli.Options();
        java.lang.String str59 = options58.toString();
        java.util.List<org.apache.commons.cli.Option> optionList60 = options58.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList61 = options58.helpOptions();
        org.apache.commons.cli.Options options62 = options54.addOptions(options58);
        java.util.List<?> wildcardList63 = options58.getRequiredOptions();
        boolean boolean65 = options58.hasShortOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Options options66 = options36.addOptions(options58);
        org.apache.commons.cli.Options options67 = options18.addOptions(options36);
        java.lang.String str68 = options36.toString();
        org.apache.commons.cli.Options options69 = options4.addOptions(options36);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options74 = options69.addRequiredOption("[ Option null [][ARG...] :: null :: class org.apache.commons.cli.OptionGroup ]", "[ Option null [] [ARG] :: [] :: class java.lang.String ]", true, "[ Options: [ short {} ] [ long {} ]");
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
        org.junit.Assert.assertNull(option13);
        org.junit.Assert.assertNull(option15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(optionCollection19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNull(option23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "[]" + "'", str26, "[]");
        org.junit.Assert.assertNotNull(optionCollection27);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertNotNull(options31);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str33, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList34);
        org.junit.Assert.assertNotNull(optionList35);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str37, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList38);
        org.junit.Assert.assertNotNull(optionList39);
        org.junit.Assert.assertNotNull(options40);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str48, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList49);
        org.junit.Assert.assertNotNull(optionList50);
        org.junit.Assert.assertNotNull(optionCollection51);
        org.junit.Assert.assertNotNull(optionList52);
        org.junit.Assert.assertNotNull(options53);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str55, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList56);
        org.junit.Assert.assertNotNull(optionList57);
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str59, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList60);
        org.junit.Assert.assertNotNull(optionList61);
        org.junit.Assert.assertNotNull(options62);
        org.junit.Assert.assertNotNull(wildcardList63);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertNotNull(options66);
        org.junit.Assert.assertNotNull(options67);
        org.junit.Assert.assertEquals("'" + str68 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str68, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(options69);
    }

    @Test
    public void test5024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5024");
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
        org.apache.commons.cli.Option option12 = options4.getOption("[ Option null [ Option null [] [ARG] :: null :: class java.lang.String ] [ARG] :: null :: class java.lang.String ]");
        java.util.List<org.apache.commons.cli.Option> optionList13 = options4.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup14 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str15 = optionGroup14.getSelected();
        java.lang.String str16 = optionGroup14.getSelected();
        java.lang.String str17 = optionGroup14.getSelected();
        org.apache.commons.cli.Options options18 = options4.addOptionGroup(optionGroup14);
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
        java.lang.Object obj63 = option34.getType();
        org.apache.commons.cli.OptionGroup optionGroup64 = optionGroup14.addOption(option34);
        java.lang.String str65 = optionGroup14.toString();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(option12);
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNotNull(options18);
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
        org.junit.Assert.assertNotNull(obj63);
        org.junit.Assert.assertEquals(obj63.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj63), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj63), "class java.lang.String");
        org.junit.Assert.assertNotNull(optionGroup64);
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "[--[] hi!]" + "'", str65, "[--[] hi!]");
    }

    @Test
    public void test5025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5025");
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
        org.apache.commons.cli.Options options14 = new org.apache.commons.cli.Options();
        java.lang.String str15 = options14.toString();
        java.util.List<org.apache.commons.cli.Option> optionList16 = options14.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options14.helpOptions();
        org.apache.commons.cli.Options options18 = new org.apache.commons.cli.Options();
        java.lang.String str19 = options18.toString();
        java.util.List<org.apache.commons.cli.Option> optionList20 = options18.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList21 = options18.helpOptions();
        org.apache.commons.cli.Options options22 = options14.addOptions(options18);
        boolean boolean24 = options18.hasOption("hi!");
        boolean boolean26 = options18.hasOption("[]");
        boolean boolean28 = options18.hasLongOption("hi!");
        org.apache.commons.cli.Options options29 = new org.apache.commons.cli.Options();
        java.lang.String str30 = options29.toString();
        java.util.List<org.apache.commons.cli.Option> optionList31 = options29.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList32 = options29.helpOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection33 = options29.getOptions();
        java.util.List<org.apache.commons.cli.Option> optionList34 = options29.helpOptions();
        org.apache.commons.cli.Options options35 = options18.addOptions(options29);
        org.apache.commons.cli.Options options36 = new org.apache.commons.cli.Options();
        java.lang.String str37 = options36.toString();
        java.util.List<org.apache.commons.cli.Option> optionList38 = options36.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList39 = options36.helpOptions();
        org.apache.commons.cli.Options options40 = new org.apache.commons.cli.Options();
        java.lang.String str41 = options40.toString();
        java.util.List<org.apache.commons.cli.Option> optionList42 = options40.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList43 = options40.helpOptions();
        org.apache.commons.cli.Options options44 = options36.addOptions(options40);
        java.util.List<?> wildcardList45 = options40.getRequiredOptions();
        boolean boolean47 = options40.hasShortOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Options options48 = options18.addOptions(options40);
        org.apache.commons.cli.Options options49 = options0.addOptions(options18);
        java.util.List<java.lang.String> strList51 = options0.getMatchingOptions("[ Option null [] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(option5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNotNull(options13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str15, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList16);
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str19, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList20);
        org.junit.Assert.assertNotNull(optionList21);
        org.junit.Assert.assertNotNull(options22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str30, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList31);
        org.junit.Assert.assertNotNull(optionList32);
        org.junit.Assert.assertNotNull(optionCollection33);
        org.junit.Assert.assertNotNull(optionList34);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str37, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList38);
        org.junit.Assert.assertNotNull(optionList39);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str41, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList42);
        org.junit.Assert.assertNotNull(optionList43);
        org.junit.Assert.assertNotNull(options44);
        org.junit.Assert.assertNotNull(wildcardList45);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(options48);
        org.junit.Assert.assertNotNull(options49);
        org.junit.Assert.assertNotNull(strList51);
    }

    @Test
    public void test5026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5026");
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
        boolean boolean32 = options26.hasOption("");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection33 = options26.getOptions();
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
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(optionCollection33);
    }

    @Test
    public void test5027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5027");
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
        boolean boolean32 = optionGroup30.isSelected();
        optionGroup30.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection35 = optionGroup30.getOptions();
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
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(optionCollection35);
    }

    @Test
    public void test5028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5028");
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
        org.apache.commons.cli.Option.Builder builder21 = builder19.since("[--[]]");
        org.apache.commons.cli.Option.Builder builder22 = builder19.hasArgs();
        org.apache.commons.cli.Option.Builder builder24 = builder22.valueSeparator('\000');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes25 = null;
        org.apache.commons.cli.Option.Builder builder26 = builder24.deprecated(deprecatedAttributes25);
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
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
    }

    @Test
    public void test5029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5029");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.lang.String str3 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        optionGroup0.setRequired(true);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[]" + "'", str3, "[]");
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(strCollection5);
    }

    @Test
    public void test5030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5030");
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
        boolean boolean59 = option47.hasValueSeparator();
        option47.setLongOpt("");
        option47.setValueSeparator('4');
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
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
    }

    @Test
    public void test5031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5031");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        org.apache.commons.cli.Option option3 = options0.getOption("[]");
        java.util.List<org.apache.commons.cli.Option> optionList4 = options0.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup5 = new org.apache.commons.cli.OptionGroup();
        org.apache.commons.cli.Options options6 = options0.addOptionGroup(optionGroup5);
        boolean boolean8 = options0.hasOption("[ Option null [][ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection9 = options0.getOptionGroups();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNull(option3);
        org.junit.Assert.assertNotNull(optionList4);
        org.junit.Assert.assertNotNull(options6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(optionGroupCollection9);
    }

    @Test
    public void test5032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5032");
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
        option10.setArgs(0);
        org.apache.commons.cli.Options options16 = new org.apache.commons.cli.Options();
        java.lang.String str17 = options16.toString();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options16.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList19 = options16.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup20 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str21 = optionGroup20.getSelected();
        optionGroup20.setRequired(false);
        org.apache.commons.cli.Options options24 = options16.addOptionGroup(optionGroup20);
        org.apache.commons.cli.Option option26 = options16.getOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        boolean boolean28 = options16.hasOption("");
        java.util.List<org.apache.commons.cli.Option> optionList29 = options16.helpOptions();
        boolean boolean30 = option10.equals((java.lang.Object) options16);
        boolean boolean32 = options16.hasOption("[--hi!]");
        boolean boolean34 = options16.hasShortOption("[ Option null [] [ARG] :: hi! :: class java.lang.String ]");
        java.lang.String str35 = options16.toString();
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
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str17, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(optionList19);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNotNull(options24);
        org.junit.Assert.assertNull(option26);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(optionList29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str35, "[ Options: [ short {} ] [ long {} ]");
    }

    @Test
    public void test5033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5033");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.since("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder9.numberOfArgs(10);
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder9.argName("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
        org.apache.commons.cli.Option.Builder builder15 = builder14.hasArgs();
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
    public void test5034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5034");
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
        org.apache.commons.cli.Option.Builder builder26 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder28 = builder26.argName("");
        org.apache.commons.cli.Option.Builder builder30 = builder28.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder31 = builder30.hasArgs();
        org.apache.commons.cli.Option.Builder builder33 = builder30.hasArg(true);
        org.apache.commons.cli.Option.Builder builder35 = builder30.longOpt("[]");
        org.apache.commons.cli.Option option36 = builder30.build();
        boolean boolean37 = option36.isRequired();
        boolean boolean38 = option36.isValuesEmpty();
        boolean boolean39 = option36.isRequired();
        boolean boolean40 = option36.hasArgName();
        boolean boolean41 = option36.isDeprecated();
        option36.setRequired(true);
        org.apache.commons.cli.OptionGroup optionGroup44 = options23.getOptionGroup(option36);
        boolean boolean45 = option36.hasOptionalArg();
        boolean boolean46 = option36.isValuesEmpty();
        int int47 = option36.getArgs();
        java.lang.Object obj48 = option36.clone();
        option36.setArgs(91);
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
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(option36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNull(optionGroup44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 1 + "'", int47 == 1);
        org.junit.Assert.assertNotNull(obj48);
        org.junit.Assert.assertEquals(obj48.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj48), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj48), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test5035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5035");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        org.apache.commons.cli.Option.Builder builder4 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder6 = builder4.argName("");
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder8.hasArg(true);
        org.apache.commons.cli.Option.Builder builder13 = builder8.longOpt("[]");
        org.apache.commons.cli.Option option14 = builder8.build();
        option14.setArgs((int) ' ');
        java.lang.String str17 = option14.toString();
        java.lang.String str19 = option14.getValue(0);
        boolean boolean20 = option14.isRequired();
        optionGroup0.setSelected(option14);
        boolean boolean22 = optionGroup0.isSelected();
        boolean boolean23 = optionGroup0.isRequired();
        boolean boolean24 = optionGroup0.isRequired();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null [][ARG...] :: null :: class java.lang.String ]" + "'", str17, "[ Option null [][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test5036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5036");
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
        java.lang.Object obj21 = option10.getType();
        option10.setOptionalArg(true);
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
        org.junit.Assert.assertNotNull(obj21);
        org.junit.Assert.assertEquals(obj21.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj21), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj21), "class java.lang.String");
    }

    @Test
    public void test5037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5037");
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
        java.util.List<org.apache.commons.cli.Option> optionList12 = options8.helpOptions();
        boolean boolean14 = options8.hasOption("[ Options: [ short {[]=[ Option null [] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Option option16 = options8.getOption("[ Option null [] [ARG] :: [ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] :: class java.lang.String ]");
        java.util.List<?> wildcardList17 = options8.getRequiredOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNull(option11);
        org.junit.Assert.assertNotNull(optionList12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNull(option16);
        org.junit.Assert.assertNotNull(wildcardList17);
    }

    @Test
    public void test5038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5038");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection2 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        org.apache.commons.cli.Option option4 = null;
        optionGroup0.setSelected(option4);
        java.lang.String str6 = optionGroup0.toString();
        java.lang.String str7 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection8 = optionGroup0.getOptions();
        java.lang.String str9 = optionGroup0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(strCollection2);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(optionCollection8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "[]" + "'", str9, "[]");
    }

    @Test
    public void test5039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5039");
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
        boolean boolean16 = option14.requiresArg();
        boolean boolean17 = option14.hasArgName();
        java.lang.String str18 = option14.toDeprecatedString();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test5040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5040");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder7 = builder3.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Option null [] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test5041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5041");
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
        org.apache.commons.cli.Options options39 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection40 = options39.getOptions();
        org.apache.commons.cli.Option option42 = options39.getOption("[]");
        java.util.List<org.apache.commons.cli.Option> optionList43 = options39.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup44 = new org.apache.commons.cli.OptionGroup();
        org.apache.commons.cli.Options options45 = options39.addOptionGroup(optionGroup44);
        org.apache.commons.cli.Option.Builder builder46 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder48 = builder46.argName("");
        org.apache.commons.cli.Option.Builder builder50 = builder48.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder51 = builder50.hasArgs();
        org.apache.commons.cli.Option.Builder builder53 = builder50.hasArg(true);
        org.apache.commons.cli.Option.Builder builder55 = builder50.longOpt("[]");
        org.apache.commons.cli.Option option56 = builder50.build();
        boolean boolean57 = option56.isRequired();
        boolean boolean58 = option56.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter59 = option56.getConverter();
        java.lang.String str60 = option56.toDeprecatedString();
        java.util.List<java.lang.String> strList61 = option56.getValuesList();
        int int62 = option56.getArgs();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter63 = option56.getConverter();
        boolean boolean64 = option56.isValuesEmpty();
        org.apache.commons.cli.Options options65 = options45.addOption(option56);
        org.apache.commons.cli.Options options66 = options36.addOptions(options65);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection67 = options36.getOptionGroups();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection68 = options36.getOptionGroups();
        org.apache.commons.cli.OptionGroup optionGroup69 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str70 = optionGroup69.getSelected();
        optionGroup69.setRequired(false);
        java.lang.String str73 = optionGroup69.toString();
        boolean boolean74 = optionGroup69.isSelected();
        java.util.Collection<java.lang.String> strCollection75 = optionGroup69.getNames();
        org.apache.commons.cli.Options options76 = options36.addOptionGroup(optionGroup69);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection77 = options36.getOptions();
        java.util.List<?> wildcardList78 = options36.getRequiredOptions();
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
        org.junit.Assert.assertNotNull(optionCollection40);
        org.junit.Assert.assertNull(option42);
        org.junit.Assert.assertNotNull(optionList43);
        org.junit.Assert.assertNotNull(options45);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertNotNull(builder53);
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(option56);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertNotNull(wildcardConverter59);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "" + "'", str60, "");
        org.junit.Assert.assertNotNull(strList61);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 1 + "'", int62 == 1);
        org.junit.Assert.assertNotNull(wildcardConverter63);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertNotNull(options65);
        org.junit.Assert.assertNotNull(options66);
        org.junit.Assert.assertNotNull(optionGroupCollection67);
        org.junit.Assert.assertNotNull(optionGroupCollection68);
        org.junit.Assert.assertNull(str70);
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "[]" + "'", str73, "[]");
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertNotNull(strCollection75);
        org.junit.Assert.assertNotNull(options76);
        org.junit.Assert.assertNotNull(optionCollection77);
        org.junit.Assert.assertNotNull(wildcardList78);
    }

    @Test
    public void test5042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5042");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isSelected();
        org.apache.commons.cli.Option.Builder builder2 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder4 = builder2.argName("");
        org.apache.commons.cli.Option.Builder builder6 = builder4.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder7 = builder6.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder6.hasArg(true);
        org.apache.commons.cli.Option.Builder builder11 = builder6.longOpt("[]");
        org.apache.commons.cli.Option option12 = builder6.build();
        boolean boolean13 = option12.isRequired();
        boolean boolean14 = option12.isValuesEmpty();
        java.lang.String str15 = option12.getKey();
        java.lang.String str16 = option12.toString();
        boolean boolean17 = option12.hasOptionalArg();
        boolean boolean18 = option12.hasArgName();
        boolean boolean19 = option12.hasLongOpt();
        org.apache.commons.cli.OptionGroup optionGroup20 = optionGroup0.addOption(option12);
        java.util.Collection<java.lang.String> strCollection21 = optionGroup20.getNames();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(option12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[]" + "'", str15, "[]");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str16, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(optionGroup20);
        org.junit.Assert.assertNotNull(strCollection21);
    }

    @Test
    public void test5043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5043");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes33 = option23.getDeprecated();
        boolean boolean34 = option23.isDeprecated();
        boolean boolean35 = option23.hasLongOpt();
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
        org.junit.Assert.assertNull(deprecatedAttributes33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
    }

    @Test
    public void test5044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5044");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes4 = null;
        org.apache.commons.cli.Option.Builder builder5 = builder3.deprecated(deprecatedAttributes4);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test5045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5045");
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
        java.lang.String str21 = option10.getSince();
        boolean boolean22 = option10.isDeprecated();
        option10.setArgName("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
        option10.setArgName("[ Options: [ short {} ] [ long {} ]");
        java.lang.String str27 = option10.getKey();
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
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
    }

    @Test
    public void test5046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5046");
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
        org.apache.commons.cli.Options options14 = new org.apache.commons.cli.Options();
        java.lang.String str15 = options14.toString();
        java.util.List<org.apache.commons.cli.Option> optionList16 = options14.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList17 = options14.helpOptions();
        org.apache.commons.cli.Options options18 = new org.apache.commons.cli.Options();
        java.lang.String str19 = options18.toString();
        java.util.List<org.apache.commons.cli.Option> optionList20 = options18.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList21 = options18.helpOptions();
        org.apache.commons.cli.Options options22 = options14.addOptions(options18);
        boolean boolean24 = options18.hasOption("hi!");
        boolean boolean26 = options18.hasOption("[]");
        boolean boolean28 = options18.hasLongOption("hi!");
        org.apache.commons.cli.Options options29 = new org.apache.commons.cli.Options();
        java.lang.String str30 = options29.toString();
        java.util.List<org.apache.commons.cli.Option> optionList31 = options29.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList32 = options29.helpOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection33 = options29.getOptions();
        java.util.List<org.apache.commons.cli.Option> optionList34 = options29.helpOptions();
        org.apache.commons.cli.Options options35 = options18.addOptions(options29);
        org.apache.commons.cli.Options options36 = new org.apache.commons.cli.Options();
        java.lang.String str37 = options36.toString();
        java.util.List<org.apache.commons.cli.Option> optionList38 = options36.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList39 = options36.helpOptions();
        org.apache.commons.cli.Options options40 = new org.apache.commons.cli.Options();
        java.lang.String str41 = options40.toString();
        java.util.List<org.apache.commons.cli.Option> optionList42 = options40.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList43 = options40.helpOptions();
        org.apache.commons.cli.Options options44 = options36.addOptions(options40);
        java.util.List<?> wildcardList45 = options40.getRequiredOptions();
        boolean boolean47 = options40.hasShortOption("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Options options48 = options18.addOptions(options40);
        org.apache.commons.cli.Options options49 = options0.addOptions(options18);
        java.lang.String str50 = options18.toString();
        java.util.List<?> wildcardList51 = options18.getRequiredOptions();
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(option5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNotNull(options13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str15, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList16);
        org.junit.Assert.assertNotNull(optionList17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str19, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList20);
        org.junit.Assert.assertNotNull(optionList21);
        org.junit.Assert.assertNotNull(options22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str30, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList31);
        org.junit.Assert.assertNotNull(optionList32);
        org.junit.Assert.assertNotNull(optionCollection33);
        org.junit.Assert.assertNotNull(optionList34);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str37, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList38);
        org.junit.Assert.assertNotNull(optionList39);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str41, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList42);
        org.junit.Assert.assertNotNull(optionList43);
        org.junit.Assert.assertNotNull(options44);
        org.junit.Assert.assertNotNull(wildcardList45);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(options48);
        org.junit.Assert.assertNotNull(options49);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str50, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(wildcardList51);
    }

    @Test
    public void test5047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5047");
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
        org.apache.commons.cli.Converter<?, ?> wildcardConverter54 = option46.getConverter();
        java.lang.String str55 = option46.getOpt();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter56 = option46.getConverter();
        org.apache.commons.cli.OptionGroup optionGroup57 = optionGroup30.addOption(option46);
        option46.setOptionalArg(true);
        boolean boolean60 = option46.hasOptionalArg();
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
        org.junit.Assert.assertNotNull(wildcardConverter54);
        org.junit.Assert.assertNull(str55);
        org.junit.Assert.assertNotNull(wildcardConverter56);
        org.junit.Assert.assertNotNull(optionGroup57);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
    }

    @Test
    public void test5048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5048");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder8 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder5.required(false);
        org.apache.commons.cli.Option.Builder builder12 = builder5.required(true);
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
    public void test5049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5049");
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
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = options8.getOptions();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options19 = options8.addRequiredOption("", "[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]", false, "[ Option null [] [ARG] :: [ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] :: class java.lang.String ]");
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
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(optionCollection14);
    }

    @Test
    public void test5050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5050");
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
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options20 = options15.addOption("[ Option null [ Options: [ short {} ] [ long {} ] [ARG] :: null :: class java.lang.String ]", "[ Option null [] [ARG] :: [] :: class java.lang.String ]", false, "[ Option null [][ARG...] :: null :: class java.lang.String ]");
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
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(options15);
    }

    @Test
    public void test5051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5051");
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
        option31.setRequired(false);
        java.lang.String str40 = option31.toString();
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
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str40, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test5052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5052");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder10 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder11 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder13 = builder11.argName("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder13.since("[ Option null hi! [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder17 = builder15.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder19 = builder17.required(true);
        org.apache.commons.cli.Option.Builder builder21 = builder19.valueSeparator(' ');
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
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
    }

    @Test
    public void test5053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5053");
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
        java.lang.String str21 = option10.getDescription();
        java.util.List<java.lang.String> strList22 = option10.getValuesList();
        option10.setArgs((int) '#');
        option10.setDescription("[ Options: [ short {[]=[ Option null [] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] :: null :: class java.lang.String ]} ]");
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "hi!" + "'", str21, "hi!");
        org.junit.Assert.assertNotNull(strList22);
    }

    @Test
    public void test5054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5054");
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
        java.util.List<java.lang.String> strList29 = options26.getMatchingOptions("[ Option null [] [ARG] :: [ Option null [ Option null [] [ARG] :: null :: class java.lang.String ] [ARG] :: null :: class java.lang.String ] :: class java.lang.String ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options33 = options26.addOption("[ Option null hi! [ARG] :: [ Option null hi! :: null :: class java.lang.String ] :: class java.lang.String ]", false, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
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
        org.junit.Assert.assertNotNull(strList29);
    }

    @Test
    public void test5055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5055");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.requiresArg();
        java.lang.Object obj12 = option10.clone();
        java.lang.Object obj13 = option10.getType();
        boolean boolean14 = option10.hasArg();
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
        org.junit.Assert.assertNotNull(obj13);
        org.junit.Assert.assertEquals(obj13.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj13), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj13), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test5056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5056");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder6 = builder5.valueSeparator();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]");
        org.apache.commons.cli.Option.Builder builder10 = builder8.since("[--[]]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test5057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5057");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.argName("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.apache.commons.cli.Option.Builder builder7 = builder5.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]");
        org.apache.commons.cli.Option.Builder builder13 = builder11.hasArg(false);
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
    public void test5058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5058");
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
        java.util.Collection<org.apache.commons.cli.Option> optionCollection30 = options22.getOptions();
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
        org.junit.Assert.assertNotNull(optionCollection30);
    }

    @Test
    public void test5059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5059");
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
        org.apache.commons.cli.Option.Builder builder16 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder18 = builder16.argName("");
        org.apache.commons.cli.Option.Builder builder20 = builder18.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder21 = builder20.hasArgs();
        org.apache.commons.cli.Option.Builder builder23 = builder20.hasArg(true);
        org.apache.commons.cli.Option.Builder builder25 = builder20.longOpt("[]");
        org.apache.commons.cli.Option option26 = builder20.build();
        option26.setArgs((int) ' ');
        boolean boolean29 = option26.hasLongOpt();
        char char30 = option26.getValueSeparator();
        java.lang.String str31 = option26.getArgName();
        java.lang.String str32 = option26.getDescription();
        boolean boolean33 = option26.acceptsArg();
        boolean boolean34 = option26.hasValueSeparator();
        org.apache.commons.cli.Options options35 = options8.addOption(option26);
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
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(option26);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + char30 + "' != '" + '\000' + "'", char30 == '\000');
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "" + "'", str31, "");
        org.junit.Assert.assertNull(str32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(options35);
    }

    @Test
    public void test5060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5060");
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
        java.lang.String str21 = option15.getDescription();
        java.lang.String str22 = option15.getKey();
        option15.setLongOpt("");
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
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[]" + "'", str22, "[]");
    }

    @Test
    public void test5061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5061");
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
        java.lang.Object obj18 = option10.getType();
        java.lang.String[] strArray19 = option10.getValues();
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
        org.junit.Assert.assertNotNull(obj18);
        org.junit.Assert.assertEquals(obj18.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj18), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj18), "class java.lang.String");
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "" });
    }

    @Test
    public void test5062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5062");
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
        java.util.List<org.apache.commons.cli.Option> optionList12 = options8.helpOptions();
        boolean boolean14 = options8.hasOption("[ Options: [ short {[]=[ Option null [] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] :: null :: class java.lang.String ]} ]");
        boolean boolean16 = options8.hasLongOption("hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNull(option11);
        org.junit.Assert.assertNotNull(optionList12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test5063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5063");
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
        boolean boolean16 = option10.acceptsArg();
        java.lang.String str18 = option10.getValue((int) (short) 100);
        char char19 = option10.getValueSeparator();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '\000' + "'", char19 == '\000');
    }

    @Test
    public void test5064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5064");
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
        option31.setArgName("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        java.lang.String str45 = option31.getValue(0);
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
        org.junit.Assert.assertNull(str45);
    }

    @Test
    public void test5065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5065");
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
        boolean boolean18 = options8.hasLongOption("[ Option null  [ARG] :: null :: class java.lang.String ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options22 = options8.addOption("[ Option null [ Options: [ short {} ] [ long {} ][ARG...] :: null :: class java.lang.String ]", true, "[--[]]");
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
        org.junit.Assert.assertNotNull(optionGroupCollection13);
        org.junit.Assert.assertNotNull(wildcardList14);
        org.junit.Assert.assertNotNull(strList16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test5066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5066");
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
        java.lang.String str24 = option10.toDeprecatedString();
        option10.processValue("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]");
        boolean boolean27 = option10.requiresArg();
        java.lang.String str28 = option10.getSince();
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
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNull(str28);
    }

    @Test
    public void test5067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5067");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.since("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder8.valueSeparator();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option10 = builder9.get();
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
    }

    @Test
    public void test5068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5068");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null [ Option null [] [ARG] :: null :: class java.lang.String ] [ARG] :: null :: class java.lang.String ]", true, "[--[] hi!]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5069");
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
        org.apache.commons.cli.Option.Builder builder36 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder38 = builder36.argName("");
        org.apache.commons.cli.Option.Builder builder40 = builder38.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder41 = builder40.hasArgs();
        org.apache.commons.cli.Option.Builder builder43 = builder40.hasArg(true);
        org.apache.commons.cli.Option.Builder builder45 = builder40.longOpt("[]");
        org.apache.commons.cli.Option option46 = builder40.build();
        option46.setArgs((int) ' ');
        java.lang.String str49 = option46.getSince();
        java.lang.String str51 = option46.getValue((int) (short) 1);
        option46.setArgs(104);
        java.lang.String str54 = option46.getLongOpt();
        org.apache.commons.cli.Options options55 = options28.addOption(option46);
        boolean boolean56 = option46.isDeprecated();
        option46.processValue("[ Option null hi! [ARG] :: null :: class java.lang.String ]");
        boolean boolean59 = option46.isRequired();
        java.lang.String str60 = option46.getKey();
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
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(option46);
        org.junit.Assert.assertNull(str49);
        org.junit.Assert.assertNull(str51);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "[]" + "'", str54, "[]");
        org.junit.Assert.assertNotNull(options55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "[]" + "'", str60, "[]");
    }

    @Test
    public void test5070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5070");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.hasArg();
        org.apache.commons.cli.Option.Builder builder5 = builder3.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder7 = builder5.valueSeparator('a');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option8 = builder7.get();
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
    public void test5071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5071");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder7 = builder3.argName("[--hi!]");
        org.apache.commons.cli.Option.Builder builder9 = builder3.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder3.longOpt("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Option option12 = builder3.get();
        int int13 = option12.getArgs();
        java.lang.String str15 = option12.getValue(10);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(option12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 100 + "'", int13 == 100);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test5072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5072");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection1 = options0.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection2 = options0.getOptionGroups();
        boolean boolean4 = options0.hasLongOption("");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = options0.getOptions();
        org.apache.commons.cli.Option option7 = options0.getOption("[]");
        org.junit.Assert.assertNotNull(optionCollection1);
        org.junit.Assert.assertNotNull(optionGroupCollection2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNull(option7);
    }

    @Test
    public void test5073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5073");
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
        org.apache.commons.cli.Options options31 = new org.apache.commons.cli.Options();
        java.lang.String str32 = options31.toString();
        java.util.List<org.apache.commons.cli.Option> optionList33 = options31.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList34 = options31.helpOptions();
        org.apache.commons.cli.Options options35 = new org.apache.commons.cli.Options();
        java.lang.String str36 = options35.toString();
        java.util.List<org.apache.commons.cli.Option> optionList37 = options35.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList38 = options35.helpOptions();
        org.apache.commons.cli.Options options39 = options31.addOptions(options35);
        org.apache.commons.cli.OptionGroup optionGroup40 = new org.apache.commons.cli.OptionGroup();
        optionGroup40.setRequired(false);
        org.apache.commons.cli.Options options43 = options39.addOptionGroup(optionGroup40);
        org.apache.commons.cli.Option.Builder builder44 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder46 = builder44.argName("");
        org.apache.commons.cli.Option.Builder builder48 = builder46.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder49 = builder48.hasArgs();
        org.apache.commons.cli.Option.Builder builder51 = builder48.hasArg(true);
        org.apache.commons.cli.Option.Builder builder53 = builder48.longOpt("[]");
        org.apache.commons.cli.Option option54 = builder48.build();
        boolean boolean55 = option54.isRequired();
        boolean boolean56 = option54.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter57 = option54.getConverter();
        java.lang.String str58 = option54.getLongOpt();
        java.lang.Object obj59 = option54.clone();
        org.apache.commons.cli.Options options60 = options39.addOption(option54);
        org.apache.commons.cli.OptionGroup optionGroup61 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str62 = optionGroup61.getSelected();
        java.util.Collection<java.lang.String> strCollection63 = optionGroup61.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection64 = optionGroup61.getOptions();
        java.lang.String str65 = optionGroup61.getSelected();
        org.apache.commons.cli.Options options66 = options39.addOptionGroup(optionGroup61);
        org.apache.commons.cli.OptionGroup optionGroup67 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str68 = optionGroup67.getSelected();
        java.lang.String str69 = optionGroup67.getSelected();
        boolean boolean70 = optionGroup67.isSelected();
        org.apache.commons.cli.Options options71 = options39.addOptionGroup(optionGroup67);
        boolean boolean73 = options39.hasOption("");
        org.apache.commons.cli.Options options74 = options8.addOptions(options39);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection75 = options39.getOptions();
        java.lang.String str76 = options39.toString();
        boolean boolean78 = options39.hasOption("[ Option null [] [ARG] :: [ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ] :: class java.lang.String ]");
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
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str32, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList33);
        org.junit.Assert.assertNotNull(optionList34);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str36, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList37);
        org.junit.Assert.assertNotNull(optionList38);
        org.junit.Assert.assertNotNull(options39);
        org.junit.Assert.assertNotNull(options43);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertNotNull(builder53);
        org.junit.Assert.assertNotNull(option54);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(wildcardConverter57);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "[]" + "'", str58, "[]");
        org.junit.Assert.assertNotNull(obj59);
        org.junit.Assert.assertEquals(obj59.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj59), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj59), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options60);
        org.junit.Assert.assertNull(str62);
        org.junit.Assert.assertNotNull(strCollection63);
        org.junit.Assert.assertNotNull(optionCollection64);
        org.junit.Assert.assertNull(str65);
        org.junit.Assert.assertNotNull(options66);
        org.junit.Assert.assertNull(str68);
        org.junit.Assert.assertNull(str69);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertNotNull(options71);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertNotNull(options74);
        org.junit.Assert.assertNotNull(optionCollection75);
        org.junit.Assert.assertEquals("'" + str76 + "' != '" + "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]" + "'", str76, "[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
    }

    @Test
    public void test5074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5074");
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
        java.util.Collection<java.lang.String> strCollection50 = optionGroup11.getNames();
        optionGroup11.setRequired(false);
        org.apache.commons.cli.Option.Builder builder53 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder55 = builder53.argName("");
        org.apache.commons.cli.Option.Builder builder57 = builder55.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder58 = builder57.hasArgs();
        org.apache.commons.cli.Option.Builder builder60 = builder57.hasArg(true);
        org.apache.commons.cli.Option.Builder builder62 = builder57.longOpt("[]");
        org.apache.commons.cli.Option option63 = builder57.build();
        boolean boolean64 = option63.isRequired();
        boolean boolean65 = option63.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter66 = option63.getConverter();
        java.lang.String str67 = option63.getLongOpt();
        java.lang.Object obj68 = option63.clone();
        boolean boolean69 = option63.hasArg();
        boolean boolean70 = option63.hasOptionalArg();
        option63.setArgName("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class java.lang.String ]} ]");
        java.lang.String str73 = option63.toDeprecatedString();
        optionGroup11.setSelected(option63);
        boolean boolean75 = option63.hasLongOpt();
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
        org.junit.Assert.assertNotNull(strCollection50);
        org.junit.Assert.assertNotNull(builder53);
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(builder57);
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertNotNull(builder60);
        org.junit.Assert.assertNotNull(builder62);
        org.junit.Assert.assertNotNull(option63);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertNotNull(wildcardConverter66);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "[]" + "'", str67, "[]");
        org.junit.Assert.assertNotNull(obj68);
        org.junit.Assert.assertEquals(obj68.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj68), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj68), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "" + "'", str73, "");
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + true + "'", boolean75 == true);
    }

    @Test
    public void test5075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5075");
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
        boolean boolean12 = options4.hasShortOption("[ Option null [] [ARG] :: [ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] :: class java.lang.String ]");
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
    public void test5076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5076");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder10 = builder6.required(true);
        org.apache.commons.cli.Option.Builder builder12 = builder10.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder13 = builder10.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder10.deprecated();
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
    }

    @Test
    public void test5077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5077");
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
        org.apache.commons.cli.Options options39 = new org.apache.commons.cli.Options();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection40 = options39.getOptions();
        org.apache.commons.cli.Option option42 = options39.getOption("[]");
        java.util.List<org.apache.commons.cli.Option> optionList43 = options39.helpOptions();
        org.apache.commons.cli.OptionGroup optionGroup44 = new org.apache.commons.cli.OptionGroup();
        org.apache.commons.cli.Options options45 = options39.addOptionGroup(optionGroup44);
        org.apache.commons.cli.Option.Builder builder46 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder48 = builder46.argName("");
        org.apache.commons.cli.Option.Builder builder50 = builder48.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder51 = builder50.hasArgs();
        org.apache.commons.cli.Option.Builder builder53 = builder50.hasArg(true);
        org.apache.commons.cli.Option.Builder builder55 = builder50.longOpt("[]");
        org.apache.commons.cli.Option option56 = builder50.build();
        boolean boolean57 = option56.isRequired();
        boolean boolean58 = option56.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter59 = option56.getConverter();
        java.lang.String str60 = option56.toDeprecatedString();
        java.util.List<java.lang.String> strList61 = option56.getValuesList();
        int int62 = option56.getArgs();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter63 = option56.getConverter();
        boolean boolean64 = option56.isValuesEmpty();
        org.apache.commons.cli.Options options65 = options45.addOption(option56);
        org.apache.commons.cli.Options options66 = options36.addOptions(options65);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection67 = options36.getOptionGroups();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection68 = options36.getOptionGroups();
        org.apache.commons.cli.Option option70 = options36.getOption("hi!");
        org.apache.commons.cli.OptionGroup optionGroup71 = new org.apache.commons.cli.OptionGroup();
        boolean boolean72 = optionGroup71.isRequired();
        boolean boolean73 = optionGroup71.isRequired();
        java.util.Collection<java.lang.String> strCollection74 = optionGroup71.getNames();
        org.apache.commons.cli.Option.Builder builder75 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder77 = builder75.argName("");
        org.apache.commons.cli.Option.Builder builder79 = builder77.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder80 = builder79.hasArgs();
        org.apache.commons.cli.Option.Builder builder82 = builder79.hasArg(true);
        org.apache.commons.cli.Option.Builder builder84 = builder79.longOpt("[]");
        org.apache.commons.cli.Option option85 = builder79.build();
        option85.setArgs((int) ' ');
        boolean boolean88 = option85.hasLongOpt();
        char char89 = option85.getValueSeparator();
        optionGroup71.setSelected(option85);
        java.util.Collection<java.lang.String> strCollection91 = optionGroup71.getNames();
        org.apache.commons.cli.Options options92 = options36.addOptionGroup(optionGroup71);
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
        org.junit.Assert.assertNotNull(optionCollection40);
        org.junit.Assert.assertNull(option42);
        org.junit.Assert.assertNotNull(optionList43);
        org.junit.Assert.assertNotNull(options45);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertNotNull(builder53);
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(option56);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertNotNull(wildcardConverter59);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "" + "'", str60, "");
        org.junit.Assert.assertNotNull(strList61);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 1 + "'", int62 == 1);
        org.junit.Assert.assertNotNull(wildcardConverter63);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertNotNull(options65);
        org.junit.Assert.assertNotNull(options66);
        org.junit.Assert.assertNotNull(optionGroupCollection67);
        org.junit.Assert.assertNotNull(optionGroupCollection68);
        org.junit.Assert.assertNull(option70);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertNotNull(strCollection74);
        org.junit.Assert.assertNotNull(builder75);
        org.junit.Assert.assertNotNull(builder77);
        org.junit.Assert.assertNotNull(builder79);
        org.junit.Assert.assertNotNull(builder80);
        org.junit.Assert.assertNotNull(builder82);
        org.junit.Assert.assertNotNull(builder84);
        org.junit.Assert.assertNotNull(option85);
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + true + "'", boolean88 == true);
        org.junit.Assert.assertTrue("'" + char89 + "' != '" + '\000' + "'", char89 == '\000');
        org.junit.Assert.assertNotNull(strCollection91);
        org.junit.Assert.assertNotNull(options92);
    }

    @Test
    public void test5078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5078");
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
        boolean boolean26 = option17.requiresArg();
        java.lang.String str27 = option17.getSince();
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
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNull(str27);
    }

    @Test
    public void test5079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5079");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = null;
        org.apache.commons.cli.Option.Builder builder8 = builder2.deprecated(deprecatedAttributes7);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder8.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder11 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder13 = builder8.desc("[ Option null [] :: null :: class org.apache.commons.cli.Option$Builder ]");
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
    public void test5080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5080");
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
        java.util.List<org.apache.commons.cli.Option> optionList23 = options0.helpOptions();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options28 = options0.addRequiredOption("[ Option null [] [ARG] :: hi! :: class java.lang.String ]", "hi!", true, "[--[]]");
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
        org.junit.Assert.assertNotNull(optionList23);
    }

    @Test
    public void test5081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5081");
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
        org.junit.Assert.assertNotNull(strList13);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 1 + "'", int16 == 1);
        org.junit.Assert.assertNotNull(wildcardConverter21);
    }

    @Test
    public void test5082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5082");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("[]");
        org.apache.commons.cli.Option option10 = builder4.build();
        boolean boolean11 = option10.isRequired();
        java.lang.Object obj12 = option10.clone();
        java.lang.String str13 = option10.getValue();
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
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test5083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5083");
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
        java.lang.String str43 = option15.getValue();
        option15.setDescription("[ Option null  :: null :: class java.lang.String ]");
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
        org.junit.Assert.assertNull(str43);
    }

    @Test
    public void test5084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5084");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ]", false, "[ Option null [] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5085");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = null;
        org.apache.commons.cli.Option.Builder builder8 = builder2.deprecated(deprecatedAttributes7);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder8.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder11 = builder10.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test5086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5086");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.required();
        org.apache.commons.cli.Option.Builder builder5 = builder3.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder6 = builder3.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder3.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder3.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder8.since("[]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder12 = builder8.option("[ Option null [] [ARG] :: [ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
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
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test5087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5087");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder12.numberOfArgs((int) (short) 100);
        org.apache.commons.cli.Option.Builder builder16 = builder12.required(true);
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
    public void test5088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5088");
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
        org.apache.commons.cli.Option.Builder builder20 = builder12.longOpt("hi!");
        org.apache.commons.cli.Option.Builder builder21 = builder12.required();
        org.apache.commons.cli.Option.Builder builder23 = builder12.numberOfArgs((int) (short) 0);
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
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
    }

    @Test
    public void test5089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5089");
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
        java.lang.String str58 = optionGroup57.toString();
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
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "[--[], --[ Options: [ short {} ] [ long {} ]]" + "'", str58, "[--[], --[ Options: [ short {} ] [ long {} ]]");
    }

    @Test
    public void test5090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5090");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.hasArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test5091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5091");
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
        boolean boolean30 = option21.hasArg();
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
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test5092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5092");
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
        boolean boolean37 = options35.hasShortOption("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ]");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection38 = options35.getOptions();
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
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(optionCollection38);
    }

    @Test
    public void test5093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5093");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.since("");
        org.apache.commons.cli.Option.Builder builder10 = builder2.required(false);
        org.apache.commons.cli.Option.Builder builder12 = builder10.required(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test5094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5094");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.numberOfArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder10 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder11 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder13 = builder11.argName("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder13.since("[ Option null hi! [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder17 = builder15.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder19 = builder17.required(true);
        org.apache.commons.cli.Option.Builder builder21 = builder19.argName("[ Options: [ short {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ] [ long {hi!=[ Option null hi! [ARG] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Option.Builder builder22 = builder21.deprecated();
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
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
    }

    @Test
    public void test5095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5095");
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
        boolean boolean23 = optionGroup0.isSelected();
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
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test5096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5096");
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
        org.apache.commons.cli.Option.Builder builder21 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder23 = builder21.argName("");
        org.apache.commons.cli.Option.Builder builder25 = builder23.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder26 = builder25.hasArgs();
        org.apache.commons.cli.Option.Builder builder28 = builder25.hasArg(true);
        org.apache.commons.cli.Option.Builder builder30 = builder25.longOpt("[]");
        org.apache.commons.cli.Option option31 = builder25.build();
        boolean boolean32 = option31.isRequired();
        java.lang.String str33 = option31.getOpt();
        boolean boolean34 = option31.isDeprecated();
        org.apache.commons.cli.Options options35 = options14.addOption(option31);
        boolean boolean37 = options14.hasShortOption("[--[]]");
        org.apache.commons.cli.OptionGroup optionGroup38 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str39 = optionGroup38.getSelected();
        java.lang.String str40 = optionGroup38.getSelected();
        boolean boolean41 = optionGroup38.isSelected();
        java.lang.String str42 = optionGroup38.getSelected();
        org.apache.commons.cli.Options options43 = options14.addOptionGroup(optionGroup38);
        optionGroup38.setRequired(true);
        boolean boolean46 = optionGroup38.isRequired();
        java.lang.String str47 = optionGroup38.toString();
        java.lang.String str48 = optionGroup38.getSelected();
        boolean boolean49 = optionGroup38.isRequired();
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
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(option31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNull(str39);
        org.junit.Assert.assertNull(str40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNull(str42);
        org.junit.Assert.assertNotNull(options43);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "[]" + "'", str47, "[]");
        org.junit.Assert.assertNull(str48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
    }

    @Test
    public void test5097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5097");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.deprecated();
        org.apache.commons.cli.Option.Builder builder6 = builder3.required(true);
        org.apache.commons.cli.Option.Builder builder8 = builder3.argName("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder9 = builder8.required();
        org.apache.commons.cli.Option.Builder builder11 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder13 = builder9.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test5098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5098");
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
        option10.clearValues();
        option10.processValue("[ Option null  [ARG] :: null :: class java.lang.String ]");
        boolean boolean20 = option10.hasValueSeparator();
        java.util.List<java.lang.String> strList21 = option10.getValuesList();
        java.lang.String str22 = option10.getLongOpt();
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(strList21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[]" + "'", str22, "[]");
    }

    @Test
    public void test5099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5099");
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
        java.lang.String str18 = option10.getLongOpt();
        boolean boolean19 = option10.hasValueSeparator();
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
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test5100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5100");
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
        java.util.List<?> wildcardList31 = options8.getRequiredOptions();
        java.util.List<java.lang.String> strList33 = options8.getMatchingOptions("[ Option null [ Option null [] [ARG] :: null :: class java.lang.String ] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Options options34 = new org.apache.commons.cli.Options();
        java.lang.String str35 = options34.toString();
        java.util.List<org.apache.commons.cli.Option> optionList36 = options34.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList37 = options34.helpOptions();
        org.apache.commons.cli.Options options38 = new org.apache.commons.cli.Options();
        java.lang.String str39 = options38.toString();
        java.util.List<org.apache.commons.cli.Option> optionList40 = options38.helpOptions();
        java.util.List<org.apache.commons.cli.Option> optionList41 = options38.helpOptions();
        org.apache.commons.cli.Options options42 = options34.addOptions(options38);
        org.apache.commons.cli.OptionGroup optionGroup43 = new org.apache.commons.cli.OptionGroup();
        optionGroup43.setRequired(false);
        org.apache.commons.cli.Options options46 = options42.addOptionGroup(optionGroup43);
        org.apache.commons.cli.Option.Builder builder47 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder49 = builder47.argName("");
        org.apache.commons.cli.Option.Builder builder51 = builder49.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder52 = builder51.hasArgs();
        org.apache.commons.cli.Option.Builder builder54 = builder51.hasArg(true);
        org.apache.commons.cli.Option.Builder builder56 = builder51.longOpt("[]");
        org.apache.commons.cli.Option option57 = builder51.build();
        boolean boolean58 = option57.isRequired();
        boolean boolean59 = option57.isValuesEmpty();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter60 = option57.getConverter();
        java.lang.String str61 = option57.getLongOpt();
        java.lang.Object obj62 = option57.clone();
        org.apache.commons.cli.Options options63 = options42.addOption(option57);
        org.apache.commons.cli.OptionGroup optionGroup64 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str65 = optionGroup64.getSelected();
        java.util.Collection<java.lang.String> strCollection66 = optionGroup64.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection67 = optionGroup64.getOptions();
        java.lang.String str68 = optionGroup64.getSelected();
        org.apache.commons.cli.Options options69 = options42.addOptionGroup(optionGroup64);
        optionGroup64.setRequired(false);
        org.apache.commons.cli.Options options72 = options8.addOptionGroup(optionGroup64);
        boolean boolean73 = optionGroup64.isSelected();
        java.util.Collection<java.lang.String> strCollection74 = optionGroup64.getNames();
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
        org.junit.Assert.assertNotNull(wildcardList31);
        org.junit.Assert.assertNotNull(strList33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str35, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList36);
        org.junit.Assert.assertNotNull(optionList37);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str39, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList40);
        org.junit.Assert.assertNotNull(optionList41);
        org.junit.Assert.assertNotNull(options42);
        org.junit.Assert.assertNotNull(options46);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(builder56);
        org.junit.Assert.assertNotNull(option57);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertNotNull(wildcardConverter60);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "[]" + "'", str61, "[]");
        org.junit.Assert.assertNotNull(obj62);
        org.junit.Assert.assertEquals(obj62.toString(), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj62), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj62), "[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options63);
        org.junit.Assert.assertNull(str65);
        org.junit.Assert.assertNotNull(strCollection66);
        org.junit.Assert.assertNotNull(optionCollection67);
        org.junit.Assert.assertNull(str68);
        org.junit.Assert.assertNotNull(options69);
        org.junit.Assert.assertNotNull(options72);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertNotNull(strCollection74);
    }

    @Test
    public void test5101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5101");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder2.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder5.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder8 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder5.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder11 = builder10.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = null;
        org.apache.commons.cli.Option.Builder builder13 = builder11.deprecated(deprecatedAttributes12);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test5102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5102");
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
        java.lang.String str17 = option10.getDescription();
        option10.clearValues();
        boolean boolean19 = option10.hasValueSeparator();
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
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test5103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5103");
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
        java.lang.String str16 = option10.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = option10.addValue("[ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Options ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Options ]} ]");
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
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str16, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test5104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5104");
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
        boolean boolean18 = option10.hasOptionalArg();
        java.lang.String str19 = option10.toString();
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Option null [] [ARG] :: null :: class java.lang.String ]" + "'", str19, "[ Option null [] [ARG] :: null :: class java.lang.String ]");
    }

    @Test
    public void test5105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5105");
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
        boolean boolean33 = options8.hasOption("[ Option null hi! [ARG] :: null :: class java.lang.String ]");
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
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test5106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5106");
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
        boolean boolean12 = options8.hasLongOption("[--hi!]");
        java.util.List<java.lang.String> strList14 = options8.getMatchingOptions("[ Option null [] [ARG] :: [ Options: [ short {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] [ long {[]=[ Option null [] [ARG] :: null :: class org.apache.commons.cli.OptionGroup ]} ] :: class java.lang.String ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options17 = options8.addOption("[ Option null [] [ARG] :: [ Option null [] [ARG] :: null :: class org.apache.commons.cli.Option$Builder ] :: class java.lang.String ]", "[ Option null [ Options: [ short {} ] [ long {} ] [ARG] :: null :: class java.lang.String ]");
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(strList14);
    }

    @Test
    public void test5107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5107");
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
        option10.setOptionalArg(true);
        boolean boolean17 = option10.hasArgs();
        java.lang.String str18 = option10.getArgName();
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test5108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5108");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.hasArg(false);
        org.apache.commons.cli.Option.Builder builder5 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test5109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5109");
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
        java.lang.String str16 = option10.getOpt();
        java.lang.String str17 = option10.getValue();
        boolean boolean18 = option10.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test5110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5110");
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
        java.util.Collection<org.apache.commons.cli.Option> optionCollection11 = options8.getOptions();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str1, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertNotNull(optionList3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str5, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(optionList9);
        org.junit.Assert.assertNotNull(wildcardList10);
        org.junit.Assert.assertNotNull(optionCollection11);
    }

    @Test
    public void test5111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5111");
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
        java.lang.String str23 = optionGroup0.getSelected();
        boolean boolean24 = optionGroup0.isRequired();
        org.apache.commons.cli.OptionGroup optionGroup25 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str26 = optionGroup25.getSelected();
        java.lang.String str27 = optionGroup25.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection28 = optionGroup25.getOptions();
        org.apache.commons.cli.Option.Builder builder29 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder31 = builder29.argName("");
        org.apache.commons.cli.Option.Builder builder33 = builder31.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder34 = builder33.hasArgs();
        org.apache.commons.cli.Option.Builder builder36 = builder33.hasArg(true);
        org.apache.commons.cli.Option.Builder builder38 = builder33.longOpt("[]");
        org.apache.commons.cli.Option option39 = builder33.build();
        boolean boolean40 = option39.isRequired();
        optionGroup25.setSelected(option39);
        option39.setOptionalArg(false);
        org.apache.commons.cli.OptionGroup optionGroup44 = optionGroup0.addOption(option39);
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
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
        org.junit.Assert.assertNotNull(optionCollection28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(option39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(optionGroup44);
    }

    @Test
    public void test5112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5112");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder6 = builder2.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator('#');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder10 = builder2.option("[ Option null [ Option null [] [ARG] :: null :: class java.lang.String ] [ARG] :: null :: class org.apache.commons.cli.Options ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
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
    public void test5113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5113");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        java.lang.String str1 = optionGroup0.toString();
        java.lang.String str2 = optionGroup0.getSelected();
        org.apache.commons.cli.Option.Builder builder3 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder5 = builder3.argName("");
        org.apache.commons.cli.Option.Builder builder7 = builder5.numberOfArgs(100);
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder7.hasArg(true);
        org.apache.commons.cli.Option.Builder builder12 = builder7.longOpt("[]");
        org.apache.commons.cli.Option option13 = builder7.build();
        option13.setArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder16 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder18 = builder16.argName("");
        org.apache.commons.cli.Option.Builder builder19 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder20 = builder19.deprecated();
        org.apache.commons.cli.Option.Builder builder21 = builder19.required();
        boolean boolean22 = option13.equals((java.lang.Object) builder19);
        char char23 = option13.getValueSeparator();
        option13.setOptionalArg(false);
        java.lang.String str26 = option13.toDeprecatedString();
        java.lang.String str27 = option13.getLongOpt();
        option13.processValue("[--hi!]");
        org.apache.commons.cli.OptionGroup optionGroup30 = optionGroup0.addOption(option13);
        java.util.Collection<java.lang.String> strCollection31 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection32 = optionGroup0.getNames();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "[]" + "'", str1, "[]");
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(option13);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '\000' + "'", char23 == '\000');
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
        org.junit.Assert.assertNotNull(optionGroup30);
        org.junit.Assert.assertNotNull(strCollection31);
        org.junit.Assert.assertNotNull(strCollection32);
    }

    @Test
    public void test5114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5114");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder6 = builder4.longOpt("[ Option null [] [ARG] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder8 = builder4.desc("[ Option null [] [ARG] :: null :: class org.apache.commons.cli.Options ]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder4.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test5115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionsRandoopTest10.test5115");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.argName("");
        org.apache.commons.cli.Option.Builder builder4 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder6 = builder4.since("[--hi!]");
        org.apache.commons.cli.Option.Builder builder8 = builder4.numberOfArgs(0);
        org.apache.commons.cli.Option.Builder builder10 = builder8.hasArg(false);
        org.apache.commons.cli.Option.Builder builder12 = builder8.argName("[ Option null [ Options: [ short {} ] [ long {} ][ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder14 = builder12.required(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }
}

