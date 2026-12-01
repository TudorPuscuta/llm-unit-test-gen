package org.apache.commons.cli;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class DefaultParserRandoopTest2 {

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
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1001");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        org.apache.commons.cli.Converter<?, ?> wildcardConverter11 = option8.getConverter();
        char char12 = option8.getValueSeparator();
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
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertNotNull(wildcardConverter11);
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'a' + "'", char12 == 'a');
        org.junit.Assert.assertNull(deprecatedAttributes13);
    }

    @Test
    public void test1002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1002");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        java.util.List list3 = defaultParser1.expectedOpts;
        java.lang.String str4 = defaultParser1.currentToken;
        org.apache.commons.cli.CommandLine commandLine5 = null;
        defaultParser1.cmd = commandLine5;
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction7 = defaultParser1.nonOptionAction;
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction8 = defaultParser1.nonOptionAction;
        defaultParser1.skipParsing = false;
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options12.helpOptions();
        boolean boolean15 = options12.hasLongOption("hi!");
        org.apache.commons.cli.Options options16 = options11.addOptions(options12);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection17 = options12.getOptionGroups();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options12.helpOptions();
        java.util.List<java.lang.String> strList20 = options12.getMatchingOptions("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection21 = options12.getOptionGroups();
        boolean boolean23 = options12.hasLongOption("[ Option null  :: null :: class java.lang.String ]");
        java.util.List<org.apache.commons.cli.Option> optionList24 = options12.helpOptions();
        defaultParser1.expectedOpts = optionList24;
        org.apache.commons.cli.Option option26 = defaultParser1.currentOption;
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(list3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(nonOptionAction7);
        org.junit.Assert.assertNull(nonOptionAction8);
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(options16);
        org.junit.Assert.assertNotNull(optionGroupCollection17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(strList20);
        org.junit.Assert.assertNotNull(optionGroupCollection21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(optionList24);
        org.junit.Assert.assertNull(option26);
    }

    @Test
    public void test1003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1003");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        java.lang.String str9 = option8.toDeprecatedString();
        boolean boolean10 = option8.hasArgs();
        boolean boolean11 = option8.hasOptionalArg();
        boolean boolean12 = option8.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test1004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1004");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder2 = builder0.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder0.required(true);
        org.apache.commons.cli.Option.Builder builder5 = builder0.required();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required(false);
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder7.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder12 = builder7.longOpt("[ Option null [ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] :: null :: class java.lang.String ]");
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
    public void test1005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1005");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        java.util.List list3 = defaultParser1.expectedOpts;
        java.lang.String str4 = defaultParser1.currentToken;
        org.apache.commons.cli.CommandLine commandLine5 = null;
        defaultParser1.cmd = commandLine5;
        java.util.List list7 = null;
        defaultParser1.expectedOpts = list7;
        org.apache.commons.cli.CommandLine commandLine9 = defaultParser1.cmd;
        defaultParser1.stopAtNonOption = false;
        java.lang.String str12 = defaultParser1.currentToken;
        java.util.List list13 = defaultParser1.expectedOpts;
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(list3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(commandLine9);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNull(list13);
    }

    @Test
    public void test1006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1006");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        org.apache.commons.cli.Option option3 = defaultParser1.currentOption;
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine11 = defaultParser1.parse(options4, strArray10);
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options13 = options4.addOptions(options12);
        boolean boolean15 = options4.hasShortOption("[ Option null [ARG...] :: null :: class java.lang.String ]");
        boolean boolean17 = options4.hasShortOption("[ Option null [ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(option3);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine11);
        org.junit.Assert.assertNotNull(options13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test1007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1007");
        org.apache.commons.cli.DefaultParser defaultParser0 = new org.apache.commons.cli.DefaultParser();
        org.apache.commons.cli.Option option1 = null;
        defaultParser0.currentOption = option1;
        org.apache.commons.cli.CommandLine commandLine3 = null;
        defaultParser0.cmd = commandLine3;
        java.util.List list5 = defaultParser0.expectedOpts;
        org.apache.commons.cli.DefaultParser defaultParser7 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction8 = defaultParser7.nonOptionAction;
        java.util.List list9 = defaultParser7.expectedOpts;
        org.apache.commons.cli.Option option10 = defaultParser7.currentOption;
        defaultParser7.skipParsing = true;
        org.apache.commons.cli.Options options13 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options14 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList15 = options14.helpOptions();
        boolean boolean17 = options14.hasLongOption("hi!");
        org.apache.commons.cli.Options options18 = options13.addOptions(options14);
        org.apache.commons.cli.DefaultParser defaultParser20 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction21 = defaultParser20.nonOptionAction;
        org.apache.commons.cli.DefaultParser defaultParser23 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean24 = defaultParser23.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser26 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction27 = defaultParser26.nonOptionAction;
        org.apache.commons.cli.Options options28 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList29 = options28.helpOptions();
        boolean boolean31 = options28.hasLongOption("hi!");
        java.lang.String[] strArray33 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties34 = null;
        org.apache.commons.cli.CommandLine commandLine36 = defaultParser26.parse(options28, strArray33, properties34, false);
        org.apache.commons.cli.DefaultParser defaultParser38 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction39 = defaultParser38.nonOptionAction;
        org.apache.commons.cli.Option option40 = defaultParser38.currentOption;
        org.apache.commons.cli.Options options41 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray47 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine48 = defaultParser38.parse(options41, strArray47);
        java.util.Properties properties49 = null;
        org.apache.commons.cli.CommandLine commandLine50 = defaultParser23.parse(options28, strArray47, properties49);
        org.apache.commons.cli.DefaultParser defaultParser52 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean53 = defaultParser52.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser55 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction56 = defaultParser55.nonOptionAction;
        org.apache.commons.cli.Options options57 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList58 = options57.helpOptions();
        boolean boolean60 = options57.hasLongOption("hi!");
        java.lang.String[] strArray62 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties63 = null;
        org.apache.commons.cli.CommandLine commandLine65 = defaultParser55.parse(options57, strArray62, properties63, false);
        org.apache.commons.cli.DefaultParser defaultParser67 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction68 = defaultParser67.nonOptionAction;
        org.apache.commons.cli.Option option69 = defaultParser67.currentOption;
        org.apache.commons.cli.Options options70 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray76 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine77 = defaultParser67.parse(options70, strArray76);
        java.util.Properties properties78 = null;
        org.apache.commons.cli.CommandLine commandLine79 = defaultParser52.parse(options57, strArray76, properties78);
        java.util.Properties properties80 = null;
        org.apache.commons.cli.CommandLine commandLine81 = defaultParser20.parse(options28, strArray76, properties80);
        java.util.Properties properties82 = null;
        org.apache.commons.cli.CommandLine commandLine83 = defaultParser7.parse(options18, strArray76, properties82);
        defaultParser0.cmd = commandLine83;
        defaultParser0.stopAtNonOption = true;
        org.junit.Assert.assertNull(list5);
        org.junit.Assert.assertNull(nonOptionAction8);
        org.junit.Assert.assertNull(list9);
        org.junit.Assert.assertNull(option10);
        org.junit.Assert.assertNotNull(optionList15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(options18);
        org.junit.Assert.assertNull(nonOptionAction21);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNull(nonOptionAction27);
        org.junit.Assert.assertNotNull(optionList29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(strArray33);
        org.junit.Assert.assertArrayEquals(strArray33, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine36);
        org.junit.Assert.assertNull(nonOptionAction39);
        org.junit.Assert.assertNull(option40);
        org.junit.Assert.assertNotNull(strArray47);
        org.junit.Assert.assertArrayEquals(strArray47, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine48);
        org.junit.Assert.assertNotNull(commandLine50);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertNull(nonOptionAction56);
        org.junit.Assert.assertNotNull(optionList58);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertNotNull(strArray62);
        org.junit.Assert.assertArrayEquals(strArray62, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine65);
        org.junit.Assert.assertNull(nonOptionAction68);
        org.junit.Assert.assertNull(option69);
        org.junit.Assert.assertNotNull(strArray76);
        org.junit.Assert.assertArrayEquals(strArray76, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine77);
        org.junit.Assert.assertNotNull(commandLine79);
        org.junit.Assert.assertNotNull(commandLine81);
        org.junit.Assert.assertNotNull(commandLine83);
    }

    @Test
    public void test1008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1008");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        java.lang.String str11 = option8.toString();
        option8.setRequired(false);
        java.util.List<java.lang.String> strList14 = option8.getValuesList();
        java.lang.String str15 = option8.getSince();
        boolean boolean16 = option8.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = option8.addValue("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str11, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(strList14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test1009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1009");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = builder6.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder10 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder12 = builder6.argName("");
        org.apache.commons.cli.Option.Builder builder13 = builder6.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test1010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1010");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        java.util.List list3 = defaultParser1.expectedOpts;
        java.lang.String str4 = defaultParser1.currentToken;
        org.apache.commons.cli.CommandLine commandLine5 = null;
        defaultParser1.cmd = commandLine5;
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction7 = defaultParser1.nonOptionAction;
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction8 = defaultParser1.nonOptionAction;
        org.apache.commons.cli.DefaultParser defaultParser10 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean11 = defaultParser10.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser13 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction14 = defaultParser13.nonOptionAction;
        org.apache.commons.cli.Options options15 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList16 = options15.helpOptions();
        boolean boolean18 = options15.hasLongOption("hi!");
        java.lang.String[] strArray20 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties21 = null;
        org.apache.commons.cli.CommandLine commandLine23 = defaultParser13.parse(options15, strArray20, properties21, false);
        org.apache.commons.cli.DefaultParser defaultParser25 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction26 = defaultParser25.nonOptionAction;
        org.apache.commons.cli.Option option27 = defaultParser25.currentOption;
        org.apache.commons.cli.Options options28 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray34 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine35 = defaultParser25.parse(options28, strArray34);
        java.util.Properties properties36 = null;
        org.apache.commons.cli.CommandLine commandLine37 = defaultParser10.parse(options15, strArray34, properties36);
        boolean boolean39 = options15.hasLongOption("");
        org.apache.commons.cli.DefaultParser defaultParser41 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction42 = defaultParser41.nonOptionAction;
        org.apache.commons.cli.Options options43 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList44 = options43.helpOptions();
        boolean boolean46 = options43.hasLongOption("hi!");
        java.lang.String[] strArray48 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties49 = null;
        org.apache.commons.cli.CommandLine commandLine51 = defaultParser41.parse(options43, strArray48, properties49, false);
        java.util.Properties properties52 = null;
        org.apache.commons.cli.CommandLine commandLine53 = defaultParser1.parse(options15, strArray48, properties52);
        org.apache.commons.cli.Options options54 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options55 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList56 = options55.helpOptions();
        boolean boolean58 = options55.hasLongOption("hi!");
        org.apache.commons.cli.Options options59 = options54.addOptions(options55);
        org.apache.commons.cli.DefaultParser defaultParser61 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction62 = defaultParser61.nonOptionAction;
        java.util.List list63 = defaultParser61.expectedOpts;
        java.lang.String str64 = defaultParser61.currentToken;
        org.apache.commons.cli.Option option65 = null;
        defaultParser61.currentOption = option65;
        org.apache.commons.cli.Options options67 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options68 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList69 = options68.helpOptions();
        boolean boolean71 = options68.hasLongOption("hi!");
        org.apache.commons.cli.Options options72 = options67.addOptions(options68);
        org.apache.commons.cli.DefaultParser defaultParser74 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction75 = defaultParser74.nonOptionAction;
        org.apache.commons.cli.Option option76 = defaultParser74.currentOption;
        org.apache.commons.cli.Options options77 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray83 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine84 = defaultParser74.parse(options77, strArray83);
        org.apache.commons.cli.CommandLine commandLine85 = defaultParser61.parse(options67, strArray83);
        java.util.Properties properties86 = null;
        org.apache.commons.cli.CommandLine commandLine87 = defaultParser1.parse(options55, strArray83, properties86);
        java.lang.String str88 = defaultParser1.currentToken;
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(list3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(nonOptionAction7);
        org.junit.Assert.assertNull(nonOptionAction8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(nonOptionAction14);
        org.junit.Assert.assertNotNull(optionList16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine23);
        org.junit.Assert.assertNull(nonOptionAction26);
        org.junit.Assert.assertNull(option27);
        org.junit.Assert.assertNotNull(strArray34);
        org.junit.Assert.assertArrayEquals(strArray34, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine35);
        org.junit.Assert.assertNotNull(commandLine37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNull(nonOptionAction42);
        org.junit.Assert.assertNotNull(optionList44);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(strArray48);
        org.junit.Assert.assertArrayEquals(strArray48, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine51);
        org.junit.Assert.assertNotNull(commandLine53);
        org.junit.Assert.assertNotNull(optionList56);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertNotNull(options59);
        org.junit.Assert.assertNull(nonOptionAction62);
        org.junit.Assert.assertNull(list63);
        org.junit.Assert.assertNull(str64);
        org.junit.Assert.assertNotNull(optionList69);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertNotNull(options72);
        org.junit.Assert.assertNull(nonOptionAction75);
        org.junit.Assert.assertNull(option76);
        org.junit.Assert.assertNotNull(strArray83);
        org.junit.Assert.assertArrayEquals(strArray83, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine84);
        org.junit.Assert.assertNotNull(commandLine85);
        org.junit.Assert.assertNotNull(commandLine87);
        org.junit.Assert.assertEquals("'" + str88 + "' != '" + "hi!" + "'", str88, "hi!");
    }

    @Test
    public void test1011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1011");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList1 = options0.helpOptions();
        boolean boolean3 = options0.hasLongOption("hi!");
        java.lang.String str4 = options0.toString();
        boolean boolean6 = options0.hasShortOption("hi!");
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder7.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder12 = builder10.since("");
        org.apache.commons.cli.Option.Builder builder14 = builder10.longOpt("");
        org.apache.commons.cli.Option option15 = builder14.build();
        option15.setArgs((int) (byte) 100);
        java.lang.String str18 = option15.toString();
        org.apache.commons.cli.Options options19 = options0.addOption(option15);
        java.lang.String str20 = options0.toString();
        org.apache.commons.cli.Option.Builder builder21 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder22 = builder21.valueSeparator();
        org.apache.commons.cli.Option.Builder builder24 = builder21.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder26 = builder24.since("");
        org.apache.commons.cli.Option.Builder builder28 = builder24.longOpt("");
        org.apache.commons.cli.Option option29 = builder28.build();
        boolean boolean30 = option29.hasLongOpt();
        boolean boolean31 = option29.hasValueSeparator();
        java.lang.String str32 = option29.getDescription();
        org.apache.commons.cli.Options options33 = options0.addOption(option29);
        boolean boolean35 = options33.hasLongOption("[ Options: [ short {=[ Option null  :: null :: class java.lang.String ]} ] [ long {=[ Option null  :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(optionList1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str4, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str18, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ]" + "'", str20, "[ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(option29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNull(str32);
        org.junit.Assert.assertNotNull(options33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test1012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1012");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options1 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options1.helpOptions();
        boolean boolean4 = options1.hasLongOption("hi!");
        org.apache.commons.cli.Options options5 = options0.addOptions(options1);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection6 = options1.getOptionGroups();
        boolean boolean8 = options1.hasLongOption("");
        org.apache.commons.cli.DefaultParser defaultParser10 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean11 = defaultParser10.stopAtNonOption;
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options13 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options13.helpOptions();
        boolean boolean16 = options13.hasLongOption("hi!");
        org.apache.commons.cli.Options options17 = options12.addOptions(options13);
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder19 = builder18.valueSeparator();
        org.apache.commons.cli.Option.Builder builder21 = builder18.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder23 = builder21.since("");
        org.apache.commons.cli.Option.Builder builder25 = builder21.longOpt("");
        org.apache.commons.cli.Option option26 = builder25.build();
        org.apache.commons.cli.OptionGroup optionGroup27 = options13.getOptionGroup(option26);
        defaultParser10.currentOption = option26;
        java.lang.String str29 = option26.getLongOpt();
        org.apache.commons.cli.Options options30 = options1.addOption(option26);
        org.apache.commons.cli.Option option32 = options30.getOption("[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(options5);
        org.junit.Assert.assertNotNull(optionGroupCollection6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(option26);
        org.junit.Assert.assertNull(optionGroup27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertNotNull(options30);
        org.junit.Assert.assertNull(option32);
    }

    @Test
    public void test1013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1013");
        org.apache.commons.cli.DefaultParser defaultParser0 = new org.apache.commons.cli.DefaultParser();
        org.apache.commons.cli.Option option1 = null;
        defaultParser0.currentOption = option1;
        org.apache.commons.cli.CommandLine commandLine3 = null;
        defaultParser0.cmd = commandLine3;
        java.util.List list5 = defaultParser0.expectedOpts;
        defaultParser0.skipParsing = false;
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction8 = defaultParser0.nonOptionAction;
        org.apache.commons.cli.Options options9 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList10 = options9.helpOptions();
        boolean boolean12 = options9.hasLongOption("hi!");
        java.lang.String str13 = options9.toString();
        boolean boolean15 = options9.hasShortOption("hi!");
        org.apache.commons.cli.Option.Builder builder16 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder17 = builder16.valueSeparator();
        org.apache.commons.cli.Option.Builder builder19 = builder16.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder21 = builder19.since("");
        org.apache.commons.cli.Option.Builder builder23 = builder19.longOpt("");
        org.apache.commons.cli.Option option24 = builder23.build();
        option24.setArgs((int) (byte) 100);
        java.lang.String str27 = option24.toString();
        org.apache.commons.cli.Options options28 = options9.addOption(option24);
        java.lang.String str29 = options9.toString();
        org.apache.commons.cli.Option.Builder builder30 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder31 = builder30.valueSeparator();
        org.apache.commons.cli.Option.Builder builder33 = builder30.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder35 = builder33.since("");
        org.apache.commons.cli.Option.Builder builder37 = builder33.longOpt("");
        org.apache.commons.cli.Option option38 = builder37.build();
        boolean boolean39 = option38.hasLongOpt();
        boolean boolean40 = option38.hasValueSeparator();
        java.lang.String str41 = option38.getDescription();
        org.apache.commons.cli.Options options42 = options9.addOption(option38);
        org.apache.commons.cli.DefaultParser defaultParser44 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction45 = defaultParser44.nonOptionAction;
        java.util.List list46 = defaultParser44.expectedOpts;
        org.apache.commons.cli.Option option47 = defaultParser44.currentOption;
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction48 = defaultParser44.nonOptionAction;
        org.apache.commons.cli.Options options49 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options50 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList51 = options50.helpOptions();
        boolean boolean53 = options50.hasLongOption("hi!");
        org.apache.commons.cli.Options options54 = options49.addOptions(options50);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection55 = options50.getOptionGroups();
        org.apache.commons.cli.Options options56 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options57 = options50.addOptions(options56);
        org.apache.commons.cli.DefaultParser defaultParser59 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction60 = defaultParser59.nonOptionAction;
        org.apache.commons.cli.Option option61 = defaultParser59.currentOption;
        org.apache.commons.cli.Options options62 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray68 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine69 = defaultParser59.parse(options62, strArray68);
        org.apache.commons.cli.CommandLine commandLine71 = defaultParser44.parse(options50, strArray68, false);
        org.apache.commons.cli.CommandLine commandLine73 = defaultParser0.parse(options42, strArray68, true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options76 = options42.addOption("hi!", "[ Option null [ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(list5);
        org.junit.Assert.assertNull(nonOptionAction8);
        org.junit.Assert.assertNotNull(optionList10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str13, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(option24);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str27, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "[ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ]" + "'", str29, "[ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(option38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertNull(str41);
        org.junit.Assert.assertNotNull(options42);
        org.junit.Assert.assertNull(nonOptionAction45);
        org.junit.Assert.assertNull(list46);
        org.junit.Assert.assertNull(option47);
        org.junit.Assert.assertNull(nonOptionAction48);
        org.junit.Assert.assertNotNull(optionList51);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertNotNull(options54);
        org.junit.Assert.assertNotNull(optionGroupCollection55);
        org.junit.Assert.assertNotNull(options57);
        org.junit.Assert.assertNull(nonOptionAction60);
        org.junit.Assert.assertNull(option61);
        org.junit.Assert.assertNotNull(strArray68);
        org.junit.Assert.assertArrayEquals(strArray68, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine69);
        org.junit.Assert.assertNotNull(commandLine71);
        org.junit.Assert.assertNotNull(commandLine73);
    }

    @Test
    public void test1014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1014");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean2 = defaultParser1.stopAtNonOption;
        org.apache.commons.cli.Options options3 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList5 = options4.helpOptions();
        boolean boolean7 = options4.hasLongOption("hi!");
        org.apache.commons.cli.Options options8 = options3.addOptions(options4);
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder10 = builder9.valueSeparator();
        org.apache.commons.cli.Option.Builder builder12 = builder9.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder14 = builder12.since("");
        org.apache.commons.cli.Option.Builder builder16 = builder12.longOpt("");
        org.apache.commons.cli.Option option17 = builder16.build();
        org.apache.commons.cli.OptionGroup optionGroup18 = options4.getOptionGroup(option17);
        defaultParser1.currentOption = option17;
        java.lang.String str20 = option17.toString();
        boolean boolean21 = option17.requiresArg();
        option17.setRequired(false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(optionList5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
        org.junit.Assert.assertNull(optionGroup18);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Option null  :: null :: class java.lang.String ]" + "'", str20, "[ Option null  :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test1015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1015");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        org.apache.commons.cli.DefaultParser defaultParser4 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean5 = defaultParser4.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser7 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction8 = defaultParser7.nonOptionAction;
        org.apache.commons.cli.Options options9 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList10 = options9.helpOptions();
        boolean boolean12 = options9.hasLongOption("hi!");
        java.lang.String[] strArray14 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties15 = null;
        org.apache.commons.cli.CommandLine commandLine17 = defaultParser7.parse(options9, strArray14, properties15, false);
        org.apache.commons.cli.DefaultParser defaultParser19 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction20 = defaultParser19.nonOptionAction;
        org.apache.commons.cli.Option option21 = defaultParser19.currentOption;
        org.apache.commons.cli.Options options22 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray28 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine29 = defaultParser19.parse(options22, strArray28);
        java.util.Properties properties30 = null;
        org.apache.commons.cli.CommandLine commandLine31 = defaultParser4.parse(options9, strArray28, properties30);
        org.apache.commons.cli.DefaultParser defaultParser33 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean34 = defaultParser33.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser36 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction37 = defaultParser36.nonOptionAction;
        org.apache.commons.cli.Options options38 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList39 = options38.helpOptions();
        boolean boolean41 = options38.hasLongOption("hi!");
        java.lang.String[] strArray43 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties44 = null;
        org.apache.commons.cli.CommandLine commandLine46 = defaultParser36.parse(options38, strArray43, properties44, false);
        org.apache.commons.cli.DefaultParser defaultParser48 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction49 = defaultParser48.nonOptionAction;
        org.apache.commons.cli.Option option50 = defaultParser48.currentOption;
        org.apache.commons.cli.Options options51 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray57 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine58 = defaultParser48.parse(options51, strArray57);
        java.util.Properties properties59 = null;
        org.apache.commons.cli.CommandLine commandLine60 = defaultParser33.parse(options38, strArray57, properties59);
        java.util.Properties properties61 = null;
        org.apache.commons.cli.CommandLine commandLine62 = defaultParser1.parse(options9, strArray57, properties61);
        boolean boolean64 = options9.hasLongOption("[ Option null [ARG...] :: null :: class java.lang.String ]");
        boolean boolean66 = options9.hasOption("hi!");
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNull(nonOptionAction8);
        org.junit.Assert.assertNotNull(optionList10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine17);
        org.junit.Assert.assertNull(nonOptionAction20);
        org.junit.Assert.assertNull(option21);
        org.junit.Assert.assertNotNull(strArray28);
        org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine29);
        org.junit.Assert.assertNotNull(commandLine31);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNull(nonOptionAction37);
        org.junit.Assert.assertNotNull(optionList39);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(strArray43);
        org.junit.Assert.assertArrayEquals(strArray43, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine46);
        org.junit.Assert.assertNull(nonOptionAction49);
        org.junit.Assert.assertNull(option50);
        org.junit.Assert.assertNotNull(strArray57);
        org.junit.Assert.assertArrayEquals(strArray57, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine58);
        org.junit.Assert.assertNotNull(commandLine60);
        org.junit.Assert.assertNotNull(commandLine62);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
    }

    @Test
    public void test1016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1016");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        java.lang.String str11 = option8.toString();
        option8.setRequired(false);
        boolean boolean14 = option8.hasLongOpt();
        java.util.List<java.lang.String> strList15 = option8.getValuesList();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str11, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(strList15);
    }

    @Test
    public void test1017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1017");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList1 = options0.helpOptions();
        boolean boolean3 = options0.hasLongOption("hi!");
        java.lang.String str4 = options0.toString();
        boolean boolean6 = options0.hasShortOption("hi!");
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder7.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder12 = builder10.since("");
        org.apache.commons.cli.Option.Builder builder14 = builder10.longOpt("");
        org.apache.commons.cli.Option option15 = builder14.build();
        option15.setArgs((int) (byte) 100);
        java.lang.String str18 = option15.toString();
        org.apache.commons.cli.Options options19 = options0.addOption(option15);
        org.apache.commons.cli.DefaultParser defaultParser21 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean22 = defaultParser21.stopAtNonOption;
        org.apache.commons.cli.Option.Builder builder23 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder24 = builder23.valueSeparator();
        org.apache.commons.cli.Option.Builder builder26 = builder23.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder28 = builder26.since("");
        org.apache.commons.cli.Option.Builder builder30 = builder26.longOpt("");
        org.apache.commons.cli.Option option31 = builder30.build();
        option31.setArgs((int) (byte) 100);
        java.lang.String str34 = option31.toString();
        option31.setRequired(false);
        defaultParser21.currentOption = option31;
        java.lang.String[] strArray38 = option31.getValues();
        org.apache.commons.cli.Options options39 = options19.addOption(option31);
        option31.setLongOpt("hi!");
        java.lang.Object obj42 = option31.getType();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter43 = option31.getConverter();
        org.junit.Assert.assertNotNull(optionList1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str4, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str18, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(option31);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str34, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(strArray38);
        org.junit.Assert.assertNotNull(options39);
        org.junit.Assert.assertNotNull(obj42);
        org.junit.Assert.assertEquals(obj42.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj42), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj42), "class java.lang.String");
        org.junit.Assert.assertNotNull(wildcardConverter43);
    }

    @Test
    public void test1018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1018");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", "[ Option null [ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] :: null :: class java.lang.String ]", false, "[ Option null [ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1019");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder1.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder5 = builder1.hasArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder1.longOpt("hi!");
        org.apache.commons.cli.Option.Builder builder9 = builder7.since("");
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArgs();
        org.apache.commons.cli.Option option11 = builder10.build();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(option11);
    }

    @Test
    public void test1020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1020");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder2 = builder0.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder2.longOpt("[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option option5 = builder2.build();
        boolean boolean6 = option5.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(option5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1021");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer3 = null;
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder2.setDeprecatedHandler(optionConsumer3);
        org.apache.commons.cli.DefaultParser.Builder builder6 = builder2.setAllowPartialMatching(false);
        org.apache.commons.cli.DefaultParser.Builder builder8 = builder2.setStripLeadingAndTrailingQuotes((java.lang.Boolean) true);
        org.apache.commons.cli.DefaultParser defaultParser9 = builder2.get();
        org.apache.commons.cli.DefaultParser.Builder builder11 = builder2.setAllowPartialMatching(false);
        org.apache.commons.cli.DefaultParser defaultParser12 = builder11.get();
        org.apache.commons.cli.Options options13 = defaultParser12.options;
        org.apache.commons.cli.DefaultParser.Builder builder14 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder16 = builder14.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer17 = null;
        org.apache.commons.cli.DefaultParser.Builder builder18 = builder16.setDeprecatedHandler(optionConsumer17);
        org.apache.commons.cli.DefaultParser.Builder builder20 = builder16.setAllowPartialMatching(false);
        org.apache.commons.cli.DefaultParser defaultParser21 = builder20.build();
        org.apache.commons.cli.DefaultParser.Builder builder23 = builder20.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        org.apache.commons.cli.DefaultParser defaultParser24 = builder23.build();
        org.apache.commons.cli.Options options25 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options26 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList27 = options26.helpOptions();
        boolean boolean29 = options26.hasLongOption("hi!");
        org.apache.commons.cli.Options options30 = options25.addOptions(options26);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection31 = options26.getOptionGroups();
        java.util.List<org.apache.commons.cli.Option> optionList32 = options26.helpOptions();
        java.util.List<java.lang.String> strList34 = options26.getMatchingOptions("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection35 = options26.getOptionGroups();
        org.apache.commons.cli.Options options36 = new org.apache.commons.cli.Options();
        boolean boolean38 = options36.hasLongOption("[ Option null  :: null :: class java.lang.String ]");
        boolean boolean40 = options36.hasShortOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options41 = options26.addOptions(options36);
        org.apache.commons.cli.DefaultParser defaultParser43 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction44 = defaultParser43.nonOptionAction;
        java.util.List list45 = defaultParser43.expectedOpts;
        org.apache.commons.cli.Option option46 = defaultParser43.currentOption;
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction47 = defaultParser43.nonOptionAction;
        org.apache.commons.cli.Options options48 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options49 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList50 = options49.helpOptions();
        boolean boolean52 = options49.hasLongOption("hi!");
        org.apache.commons.cli.Options options53 = options48.addOptions(options49);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection54 = options49.getOptionGroups();
        org.apache.commons.cli.Options options55 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options56 = options49.addOptions(options55);
        org.apache.commons.cli.DefaultParser defaultParser58 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction59 = defaultParser58.nonOptionAction;
        org.apache.commons.cli.Option option60 = defaultParser58.currentOption;
        org.apache.commons.cli.Options options61 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray67 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine68 = defaultParser58.parse(options61, strArray67);
        org.apache.commons.cli.CommandLine commandLine70 = defaultParser43.parse(options49, strArray67, false);
        org.apache.commons.cli.CommandLine commandLine71 = defaultParser24.parse(options36, strArray67);
        defaultParser12.options = options36;
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(defaultParser9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(defaultParser12);
        org.junit.Assert.assertNull(options13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(defaultParser21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(defaultParser24);
        org.junit.Assert.assertNotNull(optionList27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(options30);
        org.junit.Assert.assertNotNull(optionGroupCollection31);
        org.junit.Assert.assertNotNull(optionList32);
        org.junit.Assert.assertNotNull(strList34);
        org.junit.Assert.assertNotNull(optionGroupCollection35);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(options41);
        org.junit.Assert.assertNull(nonOptionAction44);
        org.junit.Assert.assertNull(list45);
        org.junit.Assert.assertNull(option46);
        org.junit.Assert.assertNull(nonOptionAction47);
        org.junit.Assert.assertNotNull(optionList50);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertNotNull(options53);
        org.junit.Assert.assertNotNull(optionGroupCollection54);
        org.junit.Assert.assertNotNull(options56);
        org.junit.Assert.assertNull(nonOptionAction59);
        org.junit.Assert.assertNull(option60);
        org.junit.Assert.assertNotNull(strArray67);
        org.junit.Assert.assertArrayEquals(strArray67, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine68);
        org.junit.Assert.assertNotNull(commandLine70);
        org.junit.Assert.assertNotNull(commandLine71);
    }

    @Test
    public void test1022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1022");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        org.apache.commons.cli.Option option3 = defaultParser1.currentOption;
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine11 = defaultParser1.parse(options4, strArray10);
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options13 = options4.addOptions(options12);
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder14.valueSeparator();
        org.apache.commons.cli.Option.Builder builder17 = builder14.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder19 = builder17.since("");
        org.apache.commons.cli.Option.Builder builder21 = builder17.longOpt("");
        org.apache.commons.cli.Option option22 = builder21.build();
        option22.setArgs((int) (byte) 100);
        java.lang.String str25 = option22.toString();
        option22.setRequired(false);
        option22.clearValues();
        java.lang.String str29 = option22.getOpt();
        boolean boolean30 = option22.hasValueSeparator();
        org.apache.commons.cli.Options options31 = options4.addOption(option22);
        int int32 = option22.getArgs();
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(option3);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine11);
        org.junit.Assert.assertNotNull(options13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(option22);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str25, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(options31);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 100 + "'", int32 == 100);
    }

    @Test
    public void test1023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1023");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        java.lang.String str11 = option8.toString();
        option8.setRequired(false);
        boolean boolean14 = option8.hasLongOpt();
        // The following exception was thrown during execution in test generation
        try {
            int int15 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str11, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test1024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1024");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        boolean boolean11 = option8.hasArgs();
        option8.setOptionalArg(false);
        option8.setRequired(true);
        option8.setValueSeparator('a');
        boolean boolean18 = option8.isRequired();
        boolean boolean19 = option8.isValuesEmpty();
        java.lang.String str20 = option8.getLongOpt();
        option8.setArgs((-1));
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
    }

    @Test
    public void test1025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1025");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        org.apache.commons.cli.DefaultParser defaultParser4 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean5 = defaultParser4.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser7 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction8 = defaultParser7.nonOptionAction;
        org.apache.commons.cli.Options options9 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList10 = options9.helpOptions();
        boolean boolean12 = options9.hasLongOption("hi!");
        java.lang.String[] strArray14 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties15 = null;
        org.apache.commons.cli.CommandLine commandLine17 = defaultParser7.parse(options9, strArray14, properties15, false);
        org.apache.commons.cli.DefaultParser defaultParser19 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction20 = defaultParser19.nonOptionAction;
        org.apache.commons.cli.Option option21 = defaultParser19.currentOption;
        org.apache.commons.cli.Options options22 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray28 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine29 = defaultParser19.parse(options22, strArray28);
        java.util.Properties properties30 = null;
        org.apache.commons.cli.CommandLine commandLine31 = defaultParser4.parse(options9, strArray28, properties30);
        org.apache.commons.cli.DefaultParser defaultParser33 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean34 = defaultParser33.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser36 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction37 = defaultParser36.nonOptionAction;
        org.apache.commons.cli.Options options38 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList39 = options38.helpOptions();
        boolean boolean41 = options38.hasLongOption("hi!");
        java.lang.String[] strArray43 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties44 = null;
        org.apache.commons.cli.CommandLine commandLine46 = defaultParser36.parse(options38, strArray43, properties44, false);
        org.apache.commons.cli.DefaultParser defaultParser48 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction49 = defaultParser48.nonOptionAction;
        org.apache.commons.cli.Option option50 = defaultParser48.currentOption;
        org.apache.commons.cli.Options options51 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray57 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine58 = defaultParser48.parse(options51, strArray57);
        java.util.Properties properties59 = null;
        org.apache.commons.cli.CommandLine commandLine60 = defaultParser33.parse(options38, strArray57, properties59);
        java.util.Properties properties61 = null;
        org.apache.commons.cli.CommandLine commandLine62 = defaultParser1.parse(options9, strArray57, properties61);
        org.apache.commons.cli.Options options63 = defaultParser1.options;
        boolean boolean64 = defaultParser1.stopAtNonOption;
        org.apache.commons.cli.Option.Builder builder65 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder66 = builder65.valueSeparator();
        org.apache.commons.cli.Option.Builder builder68 = builder65.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder70 = builder68.since("");
        org.apache.commons.cli.Option.Builder builder72 = builder68.longOpt("");
        org.apache.commons.cli.Option option73 = builder72.build();
        option73.setArgs((int) (byte) 100);
        java.lang.String str76 = option73.toString();
        option73.setRequired(false);
        option73.setArgName("");
        char char81 = option73.getValueSeparator();
        java.lang.String str82 = option73.getSince();
        defaultParser1.currentOption = option73;
        java.util.List<java.lang.String> strList84 = option73.getValuesList();
        char char85 = option73.getValueSeparator();
        option73.setDescription("[ Options: [ short {=[ Option null  :: null :: class java.lang.String ]} ] [ long {=[ Option null  :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNull(nonOptionAction8);
        org.junit.Assert.assertNotNull(optionList10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine17);
        org.junit.Assert.assertNull(nonOptionAction20);
        org.junit.Assert.assertNull(option21);
        org.junit.Assert.assertNotNull(strArray28);
        org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine29);
        org.junit.Assert.assertNotNull(commandLine31);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNull(nonOptionAction37);
        org.junit.Assert.assertNotNull(optionList39);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(strArray43);
        org.junit.Assert.assertArrayEquals(strArray43, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine46);
        org.junit.Assert.assertNull(nonOptionAction49);
        org.junit.Assert.assertNull(option50);
        org.junit.Assert.assertNotNull(strArray57);
        org.junit.Assert.assertArrayEquals(strArray57, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine58);
        org.junit.Assert.assertNotNull(commandLine60);
        org.junit.Assert.assertNotNull(commandLine62);
        org.junit.Assert.assertNotNull(options63);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertNotNull(builder65);
        org.junit.Assert.assertNotNull(builder66);
        org.junit.Assert.assertNotNull(builder68);
        org.junit.Assert.assertNotNull(builder70);
        org.junit.Assert.assertNotNull(builder72);
        org.junit.Assert.assertNotNull(option73);
        org.junit.Assert.assertEquals("'" + str76 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str76, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char81 + "' != '" + 'a' + "'", char81 == 'a');
        org.junit.Assert.assertEquals("'" + str82 + "' != '" + "" + "'", str82, "");
        org.junit.Assert.assertNotNull(strList84);
        org.junit.Assert.assertTrue("'" + char85 + "' != '" + 'a' + "'", char85 == 'a');
    }

    @Test
    public void test1026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1026");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        java.util.List list3 = defaultParser1.expectedOpts;
        org.apache.commons.cli.CommandLine commandLine4 = defaultParser1.cmd;
        org.apache.commons.cli.DefaultParser defaultParser6 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction7 = defaultParser6.nonOptionAction;
        org.apache.commons.cli.DefaultParser defaultParser9 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean10 = defaultParser9.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser12 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction13 = defaultParser12.nonOptionAction;
        org.apache.commons.cli.Options options14 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList15 = options14.helpOptions();
        boolean boolean17 = options14.hasLongOption("hi!");
        java.lang.String[] strArray19 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties20 = null;
        org.apache.commons.cli.CommandLine commandLine22 = defaultParser12.parse(options14, strArray19, properties20, false);
        org.apache.commons.cli.DefaultParser defaultParser24 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction25 = defaultParser24.nonOptionAction;
        org.apache.commons.cli.Option option26 = defaultParser24.currentOption;
        org.apache.commons.cli.Options options27 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray33 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine34 = defaultParser24.parse(options27, strArray33);
        java.util.Properties properties35 = null;
        org.apache.commons.cli.CommandLine commandLine36 = defaultParser9.parse(options14, strArray33, properties35);
        org.apache.commons.cli.DefaultParser defaultParser38 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean39 = defaultParser38.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser41 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction42 = defaultParser41.nonOptionAction;
        org.apache.commons.cli.Options options43 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList44 = options43.helpOptions();
        boolean boolean46 = options43.hasLongOption("hi!");
        java.lang.String[] strArray48 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties49 = null;
        org.apache.commons.cli.CommandLine commandLine51 = defaultParser41.parse(options43, strArray48, properties49, false);
        org.apache.commons.cli.DefaultParser defaultParser53 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction54 = defaultParser53.nonOptionAction;
        org.apache.commons.cli.Option option55 = defaultParser53.currentOption;
        org.apache.commons.cli.Options options56 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray62 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine63 = defaultParser53.parse(options56, strArray62);
        java.util.Properties properties64 = null;
        org.apache.commons.cli.CommandLine commandLine65 = defaultParser38.parse(options43, strArray62, properties64);
        java.util.Properties properties66 = null;
        org.apache.commons.cli.CommandLine commandLine67 = defaultParser6.parse(options14, strArray62, properties66);
        boolean boolean69 = options14.hasLongOption("[ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.DefaultParser defaultParser71 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction72 = defaultParser71.nonOptionAction;
        org.apache.commons.cli.Option option73 = defaultParser71.currentOption;
        org.apache.commons.cli.Options options74 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray80 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine81 = defaultParser71.parse(options74, strArray80);
        java.util.Properties properties82 = null;
        org.apache.commons.cli.CommandLine commandLine83 = defaultParser1.parse(options14, strArray80, properties82);
        org.apache.commons.cli.Options options84 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options85 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList86 = options85.helpOptions();
        boolean boolean88 = options85.hasLongOption("hi!");
        org.apache.commons.cli.Options options89 = options84.addOptions(options85);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection90 = options85.getOptionGroups();
        boolean boolean92 = options85.hasLongOption("");
        org.apache.commons.cli.Options options93 = options14.addOptions(options85);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection94 = options14.getOptions();
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection95 = options14.getOptionGroups();
        boolean boolean97 = options14.hasShortOption("[ Option null [ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(list3);
        org.junit.Assert.assertNull(commandLine4);
        org.junit.Assert.assertNull(nonOptionAction7);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(nonOptionAction13);
        org.junit.Assert.assertNotNull(optionList15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine22);
        org.junit.Assert.assertNull(nonOptionAction25);
        org.junit.Assert.assertNull(option26);
        org.junit.Assert.assertNotNull(strArray33);
        org.junit.Assert.assertArrayEquals(strArray33, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine34);
        org.junit.Assert.assertNotNull(commandLine36);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNull(nonOptionAction42);
        org.junit.Assert.assertNotNull(optionList44);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(strArray48);
        org.junit.Assert.assertArrayEquals(strArray48, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine51);
        org.junit.Assert.assertNull(nonOptionAction54);
        org.junit.Assert.assertNull(option55);
        org.junit.Assert.assertNotNull(strArray62);
        org.junit.Assert.assertArrayEquals(strArray62, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine63);
        org.junit.Assert.assertNotNull(commandLine65);
        org.junit.Assert.assertNotNull(commandLine67);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertNull(nonOptionAction72);
        org.junit.Assert.assertNull(option73);
        org.junit.Assert.assertNotNull(strArray80);
        org.junit.Assert.assertArrayEquals(strArray80, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine81);
        org.junit.Assert.assertNotNull(commandLine83);
        org.junit.Assert.assertNotNull(optionList86);
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
        org.junit.Assert.assertNotNull(options89);
        org.junit.Assert.assertNotNull(optionGroupCollection90);
        org.junit.Assert.assertTrue("'" + boolean92 + "' != '" + false + "'", boolean92 == false);
        org.junit.Assert.assertNotNull(options93);
        org.junit.Assert.assertNotNull(optionCollection94);
        org.junit.Assert.assertNotNull(optionGroupCollection95);
        org.junit.Assert.assertTrue("'" + boolean97 + "' != '" + false + "'", boolean97 == false);
    }

    @Test
    public void test1027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1027");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        java.util.List list3 = defaultParser1.expectedOpts;
        org.apache.commons.cli.CommandLine commandLine4 = defaultParser1.cmd;
        org.apache.commons.cli.DefaultParser defaultParser6 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction7 = defaultParser6.nonOptionAction;
        org.apache.commons.cli.DefaultParser defaultParser9 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean10 = defaultParser9.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser12 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction13 = defaultParser12.nonOptionAction;
        org.apache.commons.cli.Options options14 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList15 = options14.helpOptions();
        boolean boolean17 = options14.hasLongOption("hi!");
        java.lang.String[] strArray19 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties20 = null;
        org.apache.commons.cli.CommandLine commandLine22 = defaultParser12.parse(options14, strArray19, properties20, false);
        org.apache.commons.cli.DefaultParser defaultParser24 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction25 = defaultParser24.nonOptionAction;
        org.apache.commons.cli.Option option26 = defaultParser24.currentOption;
        org.apache.commons.cli.Options options27 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray33 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine34 = defaultParser24.parse(options27, strArray33);
        java.util.Properties properties35 = null;
        org.apache.commons.cli.CommandLine commandLine36 = defaultParser9.parse(options14, strArray33, properties35);
        org.apache.commons.cli.DefaultParser defaultParser38 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean39 = defaultParser38.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser41 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction42 = defaultParser41.nonOptionAction;
        org.apache.commons.cli.Options options43 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList44 = options43.helpOptions();
        boolean boolean46 = options43.hasLongOption("hi!");
        java.lang.String[] strArray48 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties49 = null;
        org.apache.commons.cli.CommandLine commandLine51 = defaultParser41.parse(options43, strArray48, properties49, false);
        org.apache.commons.cli.DefaultParser defaultParser53 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction54 = defaultParser53.nonOptionAction;
        org.apache.commons.cli.Option option55 = defaultParser53.currentOption;
        org.apache.commons.cli.Options options56 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray62 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine63 = defaultParser53.parse(options56, strArray62);
        java.util.Properties properties64 = null;
        org.apache.commons.cli.CommandLine commandLine65 = defaultParser38.parse(options43, strArray62, properties64);
        java.util.Properties properties66 = null;
        org.apache.commons.cli.CommandLine commandLine67 = defaultParser6.parse(options14, strArray62, properties66);
        boolean boolean69 = options14.hasLongOption("[ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.DefaultParser defaultParser71 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction72 = defaultParser71.nonOptionAction;
        org.apache.commons.cli.Option option73 = defaultParser71.currentOption;
        org.apache.commons.cli.Options options74 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray80 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine81 = defaultParser71.parse(options74, strArray80);
        java.util.Properties properties82 = null;
        org.apache.commons.cli.CommandLine commandLine83 = defaultParser1.parse(options14, strArray80, properties82);
        org.apache.commons.cli.CommandLine commandLine84 = defaultParser1.cmd;
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(list3);
        org.junit.Assert.assertNull(commandLine4);
        org.junit.Assert.assertNull(nonOptionAction7);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(nonOptionAction13);
        org.junit.Assert.assertNotNull(optionList15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine22);
        org.junit.Assert.assertNull(nonOptionAction25);
        org.junit.Assert.assertNull(option26);
        org.junit.Assert.assertNotNull(strArray33);
        org.junit.Assert.assertArrayEquals(strArray33, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine34);
        org.junit.Assert.assertNotNull(commandLine36);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNull(nonOptionAction42);
        org.junit.Assert.assertNotNull(optionList44);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(strArray48);
        org.junit.Assert.assertArrayEquals(strArray48, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine51);
        org.junit.Assert.assertNull(nonOptionAction54);
        org.junit.Assert.assertNull(option55);
        org.junit.Assert.assertNotNull(strArray62);
        org.junit.Assert.assertArrayEquals(strArray62, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine63);
        org.junit.Assert.assertNotNull(commandLine65);
        org.junit.Assert.assertNotNull(commandLine67);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertNull(nonOptionAction72);
        org.junit.Assert.assertNull(option73);
        org.junit.Assert.assertNotNull(strArray80);
        org.junit.Assert.assertArrayEquals(strArray80, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine81);
        org.junit.Assert.assertNotNull(commandLine83);
        org.junit.Assert.assertNotNull(commandLine84);
    }

    @Test
    public void test1028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1028");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options1 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options1.helpOptions();
        boolean boolean4 = options1.hasLongOption("hi!");
        org.apache.commons.cli.Options options5 = options0.addOptions(options1);
        org.apache.commons.cli.Options options6 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options7 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList8 = options7.helpOptions();
        boolean boolean10 = options7.hasLongOption("hi!");
        org.apache.commons.cli.Options options11 = options6.addOptions(options7);
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.valueSeparator();
        org.apache.commons.cli.Option.Builder builder15 = builder12.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder17 = builder15.since("");
        org.apache.commons.cli.Option.Builder builder19 = builder15.longOpt("");
        org.apache.commons.cli.Option option20 = builder19.build();
        org.apache.commons.cli.OptionGroup optionGroup21 = options7.getOptionGroup(option20);
        java.lang.String str22 = option20.getLongOpt();
        option20.setOptionalArg(false);
        org.apache.commons.cli.OptionGroup optionGroup25 = options0.getOptionGroup(option20);
        option20.setRequired(true);
        option20.setOptionalArg(true);
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(options5);
        org.junit.Assert.assertNotNull(optionList8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(options11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertNull(optionGroup21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNull(optionGroup25);
    }

    @Test
    public void test1029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1029");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder1.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder5 = builder1.hasArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder1.longOpt("hi!");
        org.apache.commons.cli.Option.Builder builder9 = builder7.since("");
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("[ Options: [ short {} ] [ long {} ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder13 = builder11.option("[ Option null [ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test1030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1030");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        boolean boolean9 = option8.hasLongOpt();
        boolean boolean10 = option8.hasValueSeparator();
        boolean boolean11 = option8.requiresArg();
        option8.setValueSeparator('4');
        option8.clearValues();
        java.lang.String str15 = option8.toDeprecatedString();
        java.lang.Object obj16 = option8.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "class java.lang.String");
    }

    @Test
    public void test1031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1031");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        java.util.List list3 = defaultParser1.expectedOpts;
        java.lang.String str4 = defaultParser1.currentToken;
        org.apache.commons.cli.CommandLine commandLine5 = null;
        defaultParser1.cmd = commandLine5;
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction7 = defaultParser1.nonOptionAction;
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction8 = defaultParser1.nonOptionAction;
        defaultParser1.skipParsing = false;
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList13 = options12.helpOptions();
        boolean boolean15 = options12.hasLongOption("hi!");
        org.apache.commons.cli.Options options16 = options11.addOptions(options12);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection17 = options12.getOptionGroups();
        java.util.List<org.apache.commons.cli.Option> optionList18 = options12.helpOptions();
        java.util.List<java.lang.String> strList20 = options12.getMatchingOptions("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection21 = options12.getOptionGroups();
        boolean boolean23 = options12.hasLongOption("[ Option null  :: null :: class java.lang.String ]");
        java.util.List<org.apache.commons.cli.Option> optionList24 = options12.helpOptions();
        defaultParser1.expectedOpts = optionList24;
        org.apache.commons.cli.Option.Builder builder26 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder27 = builder26.valueSeparator();
        org.apache.commons.cli.Option.Builder builder29 = builder26.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder31 = builder29.since("");
        org.apache.commons.cli.Option.Builder builder33 = builder29.longOpt("");
        org.apache.commons.cli.Option option34 = builder33.build();
        option34.setArgs((int) (byte) 100);
        boolean boolean37 = option34.hasArgs();
        option34.setOptionalArg(false);
        boolean boolean40 = option34.hasArgs();
        boolean boolean41 = option34.isValuesEmpty();
        java.lang.String str43 = option34.getValue(0);
        java.lang.String str44 = option34.getOpt();
        defaultParser1.currentOption = option34;
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(list3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(nonOptionAction7);
        org.junit.Assert.assertNull(nonOptionAction8);
        org.junit.Assert.assertNotNull(optionList13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(options16);
        org.junit.Assert.assertNotNull(optionGroupCollection17);
        org.junit.Assert.assertNotNull(optionList18);
        org.junit.Assert.assertNotNull(strList20);
        org.junit.Assert.assertNotNull(optionGroupCollection21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(optionList24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(option34);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNull(str43);
        org.junit.Assert.assertNull(str44);
    }

    @Test
    public void test1032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1032");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer3 = null;
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder2.setDeprecatedHandler(optionConsumer3);
        org.apache.commons.cli.DefaultParser defaultParser5 = builder4.build();
        defaultParser5.skipParsing = false;
        org.apache.commons.cli.Options options8 = defaultParser5.options;
        boolean boolean9 = defaultParser5.skipParsing;
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(defaultParser5);
        org.junit.Assert.assertNull(options8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test1033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1033");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        java.lang.String str11 = option8.toString();
        option8.setRequired(false);
        option8.setArgName("");
        char char16 = option8.getValueSeparator();
        java.lang.String str18 = option8.getValue("[ Option null  :: null :: class java.lang.String ]");
        option8.setValueSeparator('#');
        boolean boolean21 = option8.isRequired();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str11, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'a' + "'", char16 == 'a');
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[ Option null  :: null :: class java.lang.String ]" + "'", str18, "[ Option null  :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test1034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1034");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        org.apache.commons.cli.DefaultParser defaultParser4 = new org.apache.commons.cli.DefaultParser(true);
        org.apache.commons.cli.Options options5 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList6 = options5.helpOptions();
        boolean boolean8 = options5.hasLongOption("hi!");
        java.lang.String str9 = options5.toString();
        boolean boolean11 = options5.hasShortOption("hi!");
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder12.valueSeparator();
        org.apache.commons.cli.Option.Builder builder15 = builder12.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder17 = builder15.since("");
        org.apache.commons.cli.Option.Builder builder19 = builder15.longOpt("");
        org.apache.commons.cli.Option option20 = builder19.build();
        option20.setArgs((int) (byte) 100);
        java.lang.String str23 = option20.toString();
        org.apache.commons.cli.Options options24 = options5.addOption(option20);
        java.lang.String str25 = options5.toString();
        org.apache.commons.cli.Option.Builder builder26 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder27 = builder26.valueSeparator();
        org.apache.commons.cli.Option.Builder builder29 = builder26.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder31 = builder29.since("");
        org.apache.commons.cli.Option.Builder builder33 = builder29.longOpt("");
        org.apache.commons.cli.Option option34 = builder33.build();
        boolean boolean35 = option34.hasLongOpt();
        boolean boolean36 = option34.hasValueSeparator();
        java.lang.String str37 = option34.getDescription();
        org.apache.commons.cli.Options options38 = options5.addOption(option34);
        java.lang.String str39 = options5.toString();
        java.lang.String[] strArray40 = null;
        java.util.Properties properties41 = null;
        org.apache.commons.cli.CommandLine commandLine43 = defaultParser4.parse(options5, strArray40, properties41, true);
        defaultParser1.cmd = commandLine43;
        org.apache.commons.cli.Option.Builder builder45 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder46 = builder45.valueSeparator();
        org.apache.commons.cli.Option.Builder builder48 = builder45.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder50 = builder48.since("");
        org.apache.commons.cli.Option.Builder builder52 = builder48.longOpt("");
        org.apache.commons.cli.Option option53 = builder52.build();
        option53.setArgs((int) (byte) 100);
        boolean boolean56 = option53.hasArgs();
        option53.setOptionalArg(false);
        boolean boolean59 = option53.hasArgs();
        boolean boolean60 = option53.isValuesEmpty();
        java.lang.String str62 = option53.getValue(0);
        boolean boolean63 = option53.acceptsArg();
        java.lang.Object obj64 = option53.clone();
        defaultParser1.currentOption = option53;
        java.util.List<java.lang.String> strList66 = option53.getValuesList();
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNotNull(optionList6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str9, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str23, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ]" + "'", str25, "[ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(option34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNull(str37);
        org.junit.Assert.assertNotNull(options38);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "[ Options: [ short {=[ Option null  :: null :: class java.lang.String ]} ] [ long {=[ Option null  :: null :: class java.lang.String ]} ]" + "'", str39, "[ Options: [ short {=[ Option null  :: null :: class java.lang.String ]} ] [ long {=[ Option null  :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(commandLine43);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(option53);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
        org.junit.Assert.assertNull(str62);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertNotNull(obj64);
        org.junit.Assert.assertEquals(obj64.toString(), "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj64), "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj64), "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(strList66);
    }

    @Test
    public void test1035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1035");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder0.setAllowPartialMatching(false);
        org.apache.commons.cli.DefaultParser defaultParser5 = builder0.get();
        org.apache.commons.cli.DefaultParser.Builder builder7 = builder0.setAllowPartialMatching(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(defaultParser5);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test1036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1036");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder7 = builder3.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("[ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.desc("[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder13 = builder7.hasArg(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option14 = builder7.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test1037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1037");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        org.apache.commons.cli.Option option3 = defaultParser1.currentOption;
        org.apache.commons.cli.Option option4 = defaultParser1.currentOption;
        org.apache.commons.cli.Options options5 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options6 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options6.helpOptions();
        boolean boolean9 = options6.hasLongOption("hi!");
        org.apache.commons.cli.Options options10 = options5.addOptions(options6);
        boolean boolean12 = options5.hasShortOption("[ Option null [ARG...] :: null :: class java.lang.String ]");
        java.lang.String[] strArray18 = new java.lang.String[] { "", "[ Option null [ARG...] :: null :: class java.lang.String ]", "[ Option null [ARG...] :: null :: class java.lang.String ]", "[ Option null [ARG...] :: null :: class java.lang.String ]", "[ Option null [ARG...] :: null :: class java.lang.String ]" };
        java.util.Properties properties19 = null;
        org.apache.commons.cli.CommandLine commandLine21 = defaultParser1.parse(options5, strArray18, properties19, true);
        java.util.List<org.apache.commons.cli.Option> optionList22 = options5.helpOptions();
        java.util.List<java.lang.String> strList24 = options5.getMatchingOptions("[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(option3);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(options10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(strArray18);
        org.junit.Assert.assertArrayEquals(strArray18, new java.lang.String[] { "", "[ Option null [ARG...] :: null :: class java.lang.String ]", "[ Option null [ARG...] :: null :: class java.lang.String ]", "[ Option null [ARG...] :: null :: class java.lang.String ]", "[ Option null [ARG...] :: null :: class java.lang.String ]" });
        org.junit.Assert.assertNotNull(commandLine21);
        org.junit.Assert.assertNotNull(optionList22);
        org.junit.Assert.assertNotNull(strList24);
    }

    @Test
    public void test1038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1038");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        boolean boolean9 = option8.hasLongOpt();
        boolean boolean10 = option8.hasValueSeparator();
        boolean boolean11 = option8.requiresArg();
        java.lang.Object obj12 = option8.clone();
        java.lang.String[] strArray13 = option8.getValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(obj12);
        org.junit.Assert.assertEquals(obj12.toString(), "[ Option null  :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj12), "[ Option null  :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj12), "[ Option null  :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(strArray13);
    }

    @Test
    public void test1039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1039");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options1 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options1.helpOptions();
        boolean boolean4 = options1.hasLongOption("hi!");
        org.apache.commons.cli.Options options5 = options0.addOptions(options1);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection6 = options1.getOptionGroups();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options1.helpOptions();
        java.util.List<java.lang.String> strList9 = options1.getMatchingOptions("hi!");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection10 = options1.getOptionGroups();
        org.apache.commons.cli.Options options11 = new org.apache.commons.cli.Options();
        boolean boolean13 = options11.hasLongOption("[ Option null  :: null :: class java.lang.String ]");
        boolean boolean15 = options11.hasShortOption("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Options options16 = options1.addOptions(options11);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Options options21 = options1.addRequiredOption("[ Option null [ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] :: null :: class java.lang.String ]", "[ Options: [ short {} ] [ long {} ]", false, "[ Option null [ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(options5);
        org.junit.Assert.assertNotNull(optionGroupCollection6);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertNotNull(strList9);
        org.junit.Assert.assertNotNull(optionGroupCollection10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(options16);
    }

    @Test
    public void test1040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1040");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean2 = defaultParser1.stopAtNonOption;
        org.apache.commons.cli.Options options3 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList5 = options4.helpOptions();
        boolean boolean7 = options4.hasLongOption("hi!");
        org.apache.commons.cli.Options options8 = options3.addOptions(options4);
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder10 = builder9.valueSeparator();
        org.apache.commons.cli.Option.Builder builder12 = builder9.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder14 = builder12.since("");
        org.apache.commons.cli.Option.Builder builder16 = builder12.longOpt("");
        org.apache.commons.cli.Option option17 = builder16.build();
        org.apache.commons.cli.OptionGroup optionGroup18 = options4.getOptionGroup(option17);
        defaultParser1.currentOption = option17;
        boolean boolean20 = option17.requiresArg();
        java.lang.String[] strArray21 = option17.getValues();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes22 = option17.getDeprecated();
        java.lang.String str23 = option17.getLongOpt();
        option17.clearValues();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes25 = option17.getDeprecated();
        org.apache.commons.cli.DefaultParser defaultParser27 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean28 = defaultParser27.stopAtNonOption;
        org.apache.commons.cli.Options options29 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options30 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList31 = options30.helpOptions();
        boolean boolean33 = options30.hasLongOption("hi!");
        org.apache.commons.cli.Options options34 = options29.addOptions(options30);
        org.apache.commons.cli.Option.Builder builder35 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder36 = builder35.valueSeparator();
        org.apache.commons.cli.Option.Builder builder38 = builder35.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder40 = builder38.since("");
        org.apache.commons.cli.Option.Builder builder42 = builder38.longOpt("");
        org.apache.commons.cli.Option option43 = builder42.build();
        org.apache.commons.cli.OptionGroup optionGroup44 = options30.getOptionGroup(option43);
        defaultParser27.currentOption = option43;
        boolean boolean46 = option43.requiresArg();
        boolean boolean47 = option17.equals((java.lang.Object) boolean46);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(optionList5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(options8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
        org.junit.Assert.assertNull(optionGroup18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNull(strArray21);
        org.junit.Assert.assertNull(deprecatedAttributes22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertNull(deprecatedAttributes25);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(optionList31);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(options34);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(option43);
        org.junit.Assert.assertNull(optionGroup44);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
    }

    @Test
    public void test1041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1041");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options1 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options1.helpOptions();
        boolean boolean4 = options1.hasLongOption("hi!");
        org.apache.commons.cli.Options options5 = options0.addOptions(options1);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection6 = options1.getOptionGroups();
        boolean boolean8 = options1.hasLongOption("");
        org.apache.commons.cli.DefaultParser defaultParser10 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean11 = defaultParser10.stopAtNonOption;
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options13 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList14 = options13.helpOptions();
        boolean boolean16 = options13.hasLongOption("hi!");
        org.apache.commons.cli.Options options17 = options12.addOptions(options13);
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder19 = builder18.valueSeparator();
        org.apache.commons.cli.Option.Builder builder21 = builder18.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder23 = builder21.since("");
        org.apache.commons.cli.Option.Builder builder25 = builder21.longOpt("");
        org.apache.commons.cli.Option option26 = builder25.build();
        org.apache.commons.cli.OptionGroup optionGroup27 = options13.getOptionGroup(option26);
        defaultParser10.currentOption = option26;
        java.lang.String str29 = option26.getLongOpt();
        org.apache.commons.cli.Options options30 = options1.addOption(option26);
        boolean boolean32 = options30.hasOption("");
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection33 = options30.getOptionGroups();
        java.util.List<java.lang.String> strList35 = options30.getMatchingOptions("[ Option null  :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(options5);
        org.junit.Assert.assertNotNull(optionGroupCollection6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(optionList14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(options17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(option26);
        org.junit.Assert.assertNull(optionGroup27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertNotNull(options30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(optionGroupCollection33);
        org.junit.Assert.assertNotNull(strList35);
    }

    @Test
    public void test1042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1042");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        java.util.List list3 = defaultParser1.expectedOpts;
        defaultParser1.skipParsing = true;
        org.apache.commons.cli.DefaultParser defaultParser7 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction8 = defaultParser7.nonOptionAction;
        org.apache.commons.cli.Option option9 = defaultParser7.currentOption;
        org.apache.commons.cli.Options options10 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray16 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine17 = defaultParser7.parse(options10, strArray16);
        org.apache.commons.cli.Options options18 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options19 = options10.addOptions(options18);
        org.apache.commons.cli.Option.Builder builder20 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder21 = builder20.valueSeparator();
        org.apache.commons.cli.Option.Builder builder23 = builder20.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder25 = builder23.since("");
        org.apache.commons.cli.Option.Builder builder27 = builder23.longOpt("");
        org.apache.commons.cli.Option option28 = builder27.build();
        option28.setArgs((int) (byte) 100);
        java.lang.String str31 = option28.toString();
        option28.setRequired(false);
        option28.clearValues();
        java.lang.String str35 = option28.getOpt();
        boolean boolean36 = option28.hasValueSeparator();
        org.apache.commons.cli.Options options37 = options10.addOption(option28);
        defaultParser1.options = options37;
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(list3);
        org.junit.Assert.assertNull(nonOptionAction8);
        org.junit.Assert.assertNull(option9);
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine17);
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(option28);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str31, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(options37);
    }

    @Test
    public void test1043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1043");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = builder6.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder10 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder12 = builder6.argName("");
        org.apache.commons.cli.Option.Builder builder14 = builder6.longOpt("[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test1044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1044");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder0.setAllowPartialMatching(false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer5 = null;
        org.apache.commons.cli.DefaultParser.Builder builder6 = builder4.setDeprecatedHandler(optionConsumer5);
        org.apache.commons.cli.DefaultParser defaultParser7 = builder6.get();
        org.apache.commons.cli.DefaultParser.Builder builder9 = builder6.setStripLeadingAndTrailingQuotes((java.lang.Boolean) true);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer10 = null;
        org.apache.commons.cli.DefaultParser.Builder builder11 = builder6.setDeprecatedHandler(optionConsumer10);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(defaultParser7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test1045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1045");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        boolean boolean11 = option8.hasArgs();
        option8.setOptionalArg(false);
        boolean boolean14 = option8.hasArgs();
        java.lang.String str16 = option8.getValue("[ Options: [ short {} ] [ long {} ]");
        boolean boolean17 = option8.hasArgName();
        option8.setValueSeparator(' ');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str16, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test1046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1046");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Options: [ short {=[ Option null  :: null :: class java.lang.String ]} ] [ long {=[ Option null  :: null :: class java.lang.String ]} ]", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1047");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        java.util.List list3 = defaultParser1.expectedOpts;
        java.lang.String str4 = defaultParser1.currentToken;
        java.lang.String str5 = defaultParser1.currentToken;
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(list3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test1048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1048");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        boolean boolean9 = option8.hasLongOpt();
        boolean boolean10 = option8.hasValueSeparator();
        java.lang.String str11 = option8.getDescription();
        java.lang.String str12 = option8.getOpt();
        boolean boolean14 = option8.equals((java.lang.Object) 1.0d);
        java.lang.String str15 = option8.getSince();
        // The following exception was thrown during execution in test generation
        try {
            option8.processValue("[ Option null [ARG...] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test1049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1049");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        java.util.List list3 = defaultParser1.expectedOpts;
        org.apache.commons.cli.Option option4 = defaultParser1.currentOption;
        java.util.List list5 = defaultParser1.expectedOpts;
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(list3);
        org.junit.Assert.assertNull(option4);
        org.junit.Assert.assertNull(list5);
    }

    @Test
    public void test1050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1050");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        java.lang.String str11 = option8.toString();
        char char12 = option8.getValueSeparator();
        option8.setDescription("[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Converter<?, ?> wildcardConverter15 = option8.getConverter();
        java.lang.String str17 = option8.getValue(0);
        option8.setValueSeparator(' ');
        option8.setLongOpt("[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str11, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'a' + "'", char12 == 'a');
        org.junit.Assert.assertNotNull(wildcardConverter15);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test1051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1051");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Options: [ short {} ] [ long {} ]", "[ Option null [ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]", false, "[ Options: [ short {} ] [ long {} ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1052");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer3 = null;
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder0.setDeprecatedHandler(optionConsumer3);
        org.apache.commons.cli.DefaultParser defaultParser5 = builder0.get();
        defaultParser5.handleConcatenatedOptions("");
        org.apache.commons.cli.Options options8 = null;
        defaultParser5.options = options8;
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(defaultParser5);
    }

    @Test
    public void test1053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1053");
        org.apache.commons.cli.DefaultParser defaultParser0 = new org.apache.commons.cli.DefaultParser();
        org.apache.commons.cli.CommandLine commandLine1 = defaultParser0.cmd;
        java.util.List list2 = defaultParser0.expectedOpts;
        java.lang.String str3 = defaultParser0.currentToken;
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction4 = org.apache.commons.cli.DefaultParser.NonOptionAction.IGNORE;
        defaultParser0.nonOptionAction = nonOptionAction4;
        java.util.List list6 = defaultParser0.expectedOpts;
        org.junit.Assert.assertNull(commandLine1);
        org.junit.Assert.assertNull(list2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + nonOptionAction4 + "' != '" + org.apache.commons.cli.DefaultParser.NonOptionAction.IGNORE + "'", nonOptionAction4.equals(org.apache.commons.cli.DefaultParser.NonOptionAction.IGNORE));
        org.junit.Assert.assertNull(list6);
    }

    @Test
    public void test1054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1054");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder0.setAllowPartialMatching(false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer5 = null;
        org.apache.commons.cli.DefaultParser.Builder builder6 = builder4.setDeprecatedHandler(optionConsumer5);
        org.apache.commons.cli.DefaultParser defaultParser7 = builder4.build();
        org.apache.commons.cli.DefaultParser.Builder builder9 = builder4.setAllowPartialMatching(false);
        org.apache.commons.cli.DefaultParser.Builder builder11 = builder9.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(defaultParser7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test1055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1055");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options1 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options1.helpOptions();
        boolean boolean4 = options1.hasLongOption("hi!");
        org.apache.commons.cli.Options options5 = options0.addOptions(options1);
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = builder6.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("");
        org.apache.commons.cli.Option.Builder builder13 = builder9.longOpt("");
        org.apache.commons.cli.Option option14 = builder13.build();
        org.apache.commons.cli.OptionGroup optionGroup15 = options1.getOptionGroup(option14);
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option14.getConverter();
        java.lang.String str18 = option14.getValue((int) (short) -1);
        java.lang.String str19 = option14.getArgName();
        java.lang.String str20 = option14.getArgName();
        java.lang.String[] strArray21 = option14.getValues();
        option14.setDescription("[ Option null [ARG...] :: null :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(options5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertNull(optionGroup15);
        org.junit.Assert.assertNotNull(wildcardConverter16);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(strArray21);
    }

    @Test
    public void test1056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1056");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        boolean boolean11 = option8.hasArgs();
        option8.setOptionalArg(false);
        option8.setRequired(true);
        option8.setLongOpt("[ Option null  :: null :: class java.lang.String ]");
        java.lang.String str18 = option8.getDescription();
        java.lang.String str19 = option8.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
    }

    @Test
    public void test1057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1057");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList1 = options0.helpOptions();
        boolean boolean3 = options0.hasLongOption("hi!");
        java.lang.String str4 = options0.toString();
        boolean boolean6 = options0.hasShortOption("hi!");
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder7.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder12 = builder10.since("");
        org.apache.commons.cli.Option.Builder builder14 = builder10.longOpt("");
        org.apache.commons.cli.Option option15 = builder14.build();
        option15.setArgs((int) (byte) 100);
        java.lang.String str18 = option15.toString();
        org.apache.commons.cli.Options options19 = options0.addOption(option15);
        org.apache.commons.cli.DefaultParser defaultParser21 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean22 = defaultParser21.stopAtNonOption;
        org.apache.commons.cli.Option.Builder builder23 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder24 = builder23.valueSeparator();
        org.apache.commons.cli.Option.Builder builder26 = builder23.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder28 = builder26.since("");
        org.apache.commons.cli.Option.Builder builder30 = builder26.longOpt("");
        org.apache.commons.cli.Option option31 = builder30.build();
        option31.setArgs((int) (byte) 100);
        java.lang.String str34 = option31.toString();
        option31.setRequired(false);
        defaultParser21.currentOption = option31;
        java.lang.String[] strArray38 = option31.getValues();
        org.apache.commons.cli.Options options39 = options19.addOption(option31);
        org.apache.commons.cli.Options options40 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList41 = options40.helpOptions();
        org.apache.commons.cli.Option option43 = options40.getOption("[ Option null [ARG...] :: null :: class java.lang.String ]");
        java.util.List<?> wildcardList44 = options40.getRequiredOptions();
        org.apache.commons.cli.Options options45 = options39.addOptions(options40);
        java.util.List<java.lang.String> strList47 = options45.getMatchingOptions("[ Options: [ short {=[ Option null  :: null :: class java.lang.String ]} ] [ long {=[ Option null  :: null :: class java.lang.String ]} ]");
        org.junit.Assert.assertNotNull(optionList1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str4, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str18, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options19);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(option31);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str34, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(strArray38);
        org.junit.Assert.assertNotNull(options39);
        org.junit.Assert.assertNotNull(optionList41);
        org.junit.Assert.assertNull(option43);
        org.junit.Assert.assertNotNull(wildcardList44);
        org.junit.Assert.assertNotNull(options45);
        org.junit.Assert.assertNotNull(strList47);
    }

    @Test
    public void test1058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1058");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        org.apache.commons.cli.DefaultParser defaultParser4 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean5 = defaultParser4.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser7 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction8 = defaultParser7.nonOptionAction;
        org.apache.commons.cli.Options options9 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList10 = options9.helpOptions();
        boolean boolean12 = options9.hasLongOption("hi!");
        java.lang.String[] strArray14 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties15 = null;
        org.apache.commons.cli.CommandLine commandLine17 = defaultParser7.parse(options9, strArray14, properties15, false);
        org.apache.commons.cli.DefaultParser defaultParser19 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction20 = defaultParser19.nonOptionAction;
        org.apache.commons.cli.Option option21 = defaultParser19.currentOption;
        org.apache.commons.cli.Options options22 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray28 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine29 = defaultParser19.parse(options22, strArray28);
        java.util.Properties properties30 = null;
        org.apache.commons.cli.CommandLine commandLine31 = defaultParser4.parse(options9, strArray28, properties30);
        org.apache.commons.cli.DefaultParser defaultParser33 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean34 = defaultParser33.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser36 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction37 = defaultParser36.nonOptionAction;
        org.apache.commons.cli.Options options38 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList39 = options38.helpOptions();
        boolean boolean41 = options38.hasLongOption("hi!");
        java.lang.String[] strArray43 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties44 = null;
        org.apache.commons.cli.CommandLine commandLine46 = defaultParser36.parse(options38, strArray43, properties44, false);
        org.apache.commons.cli.DefaultParser defaultParser48 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction49 = defaultParser48.nonOptionAction;
        org.apache.commons.cli.Option option50 = defaultParser48.currentOption;
        org.apache.commons.cli.Options options51 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray57 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine58 = defaultParser48.parse(options51, strArray57);
        java.util.Properties properties59 = null;
        org.apache.commons.cli.CommandLine commandLine60 = defaultParser33.parse(options38, strArray57, properties59);
        java.util.Properties properties61 = null;
        org.apache.commons.cli.CommandLine commandLine62 = defaultParser1.parse(options9, strArray57, properties61);
        org.apache.commons.cli.Options options63 = defaultParser1.options;
        boolean boolean64 = defaultParser1.stopAtNonOption;
        org.apache.commons.cli.CommandLine commandLine65 = defaultParser1.cmd;
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction66 = defaultParser1.nonOptionAction;
        org.apache.commons.cli.DefaultParser defaultParser68 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean69 = defaultParser68.stopAtNonOption;
        org.apache.commons.cli.Options options70 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options71 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList72 = options71.helpOptions();
        boolean boolean74 = options71.hasLongOption("hi!");
        org.apache.commons.cli.Options options75 = options70.addOptions(options71);
        org.apache.commons.cli.Option.Builder builder76 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder77 = builder76.valueSeparator();
        org.apache.commons.cli.Option.Builder builder79 = builder76.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder81 = builder79.since("");
        org.apache.commons.cli.Option.Builder builder83 = builder79.longOpt("");
        org.apache.commons.cli.Option option84 = builder83.build();
        org.apache.commons.cli.OptionGroup optionGroup85 = options71.getOptionGroup(option84);
        defaultParser68.currentOption = option84;
        boolean boolean87 = option84.requiresArg();
        java.lang.String[] strArray88 = option84.getValues();
        char char89 = option84.getValueSeparator();
        defaultParser1.currentOption = option84;
        boolean boolean91 = option84.hasOptionalArg();
        java.lang.String str92 = option84.getDescription();
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNull(nonOptionAction8);
        org.junit.Assert.assertNotNull(optionList10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine17);
        org.junit.Assert.assertNull(nonOptionAction20);
        org.junit.Assert.assertNull(option21);
        org.junit.Assert.assertNotNull(strArray28);
        org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine29);
        org.junit.Assert.assertNotNull(commandLine31);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNull(nonOptionAction37);
        org.junit.Assert.assertNotNull(optionList39);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(strArray43);
        org.junit.Assert.assertArrayEquals(strArray43, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine46);
        org.junit.Assert.assertNull(nonOptionAction49);
        org.junit.Assert.assertNull(option50);
        org.junit.Assert.assertNotNull(strArray57);
        org.junit.Assert.assertArrayEquals(strArray57, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine58);
        org.junit.Assert.assertNotNull(commandLine60);
        org.junit.Assert.assertNotNull(commandLine62);
        org.junit.Assert.assertNotNull(options63);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertNotNull(commandLine65);
        org.junit.Assert.assertTrue("'" + nonOptionAction66 + "' != '" + org.apache.commons.cli.DefaultParser.NonOptionAction.THROW + "'", nonOptionAction66.equals(org.apache.commons.cli.DefaultParser.NonOptionAction.THROW));
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertNotNull(optionList72);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertNotNull(options75);
        org.junit.Assert.assertNotNull(builder76);
        org.junit.Assert.assertNotNull(builder77);
        org.junit.Assert.assertNotNull(builder79);
        org.junit.Assert.assertNotNull(builder81);
        org.junit.Assert.assertNotNull(builder83);
        org.junit.Assert.assertNotNull(option84);
        org.junit.Assert.assertNull(optionGroup85);
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + false + "'", boolean87 == false);
        org.junit.Assert.assertNull(strArray88);
        org.junit.Assert.assertTrue("'" + char89 + "' != '" + 'a' + "'", char89 == 'a');
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + false + "'", boolean91 == false);
        org.junit.Assert.assertNull(str92);
    }

    @Test
    public void test1059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1059");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        java.lang.String str11 = option8.toString();
        option8.setRequired(false);
        option8.setArgName("");
        char char16 = option8.getValueSeparator();
        java.lang.String str18 = option8.getValue((int) (byte) 100);
        boolean boolean19 = option8.hasArgName();
        boolean boolean20 = option8.acceptsArg();
        option8.clearValues();
        option8.setLongOpt("[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str11, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'a' + "'", char16 == 'a');
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test1060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1060");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder2 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder0.desc("");
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArg();
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs((int) '4');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test1061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1061");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        java.lang.String str11 = option8.toString();
        option8.setRequired(false);
        java.util.List<java.lang.String> strList14 = option8.getValuesList();
        java.lang.String str15 = option8.getSince();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes16 = option8.getDeprecated();
        option8.setOptionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str11, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(strList14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertNull(deprecatedAttributes16);
    }

    @Test
    public void test1062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1062");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        java.util.List list3 = defaultParser1.expectedOpts;
        java.lang.String str4 = defaultParser1.currentToken;
        defaultParser1.stopAtNonOption = true;
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder7.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder12 = builder10.since("");
        org.apache.commons.cli.Option.Builder builder14 = builder10.longOpt("");
        org.apache.commons.cli.Option option15 = builder14.build();
        option15.setArgs((int) (byte) 100);
        java.lang.String str18 = option15.toString();
        java.util.List<java.lang.String> strList19 = option15.getValuesList();
        defaultParser1.expectedOpts = strList19;
        org.apache.commons.cli.CommandLine commandLine21 = defaultParser1.cmd;
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(list3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str18, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(strList19);
        org.junit.Assert.assertNull(commandLine21);
    }

    @Test
    public void test1063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1063");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer3 = null;
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder0.setDeprecatedHandler(optionConsumer3);
        org.apache.commons.cli.DefaultParser defaultParser5 = builder4.get();
        org.apache.commons.cli.Options options6 = defaultParser5.options;
        boolean boolean7 = defaultParser5.stopAtNonOption;
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(defaultParser5);
        org.junit.Assert.assertNull(options6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1064");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer3 = null;
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder2.setDeprecatedHandler(optionConsumer3);
        org.apache.commons.cli.DefaultParser.Builder builder6 = builder2.setAllowPartialMatching(false);
        org.apache.commons.cli.DefaultParser.Builder builder8 = builder2.setStripLeadingAndTrailingQuotes((java.lang.Boolean) true);
        org.apache.commons.cli.DefaultParser defaultParser9 = builder8.build();
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer10 = null;
        org.apache.commons.cli.DefaultParser.Builder builder11 = builder8.setDeprecatedHandler(optionConsumer10);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(defaultParser9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test1065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1065");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer3 = null;
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder2.setDeprecatedHandler(optionConsumer3);
        org.apache.commons.cli.DefaultParser.Builder builder6 = builder2.setAllowPartialMatching(false);
        org.apache.commons.cli.DefaultParser.Builder builder8 = builder2.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer9 = null;
        org.apache.commons.cli.DefaultParser.Builder builder10 = builder8.setDeprecatedHandler(optionConsumer9);
        org.apache.commons.cli.DefaultParser defaultParser11 = builder8.get();
        org.apache.commons.cli.DefaultParser defaultParser13 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction14 = defaultParser13.nonOptionAction;
        org.apache.commons.cli.Option option15 = defaultParser13.currentOption;
        org.apache.commons.cli.Options options16 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray22 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine23 = defaultParser13.parse(options16, strArray22);
        org.apache.commons.cli.Options options24 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options25 = options16.addOptions(options24);
        boolean boolean27 = options24.hasOption("[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder28 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder29 = builder28.valueSeparator();
        org.apache.commons.cli.Option.Builder builder31 = builder28.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder33 = builder31.since("");
        org.apache.commons.cli.Option.Builder builder35 = builder31.longOpt("");
        org.apache.commons.cli.Option option36 = builder35.build();
        option36.setArgs((int) (byte) 100);
        boolean boolean39 = option36.hasArgs();
        option36.setOptionalArg(false);
        boolean boolean42 = option36.hasArgs();
        boolean boolean43 = option36.isValuesEmpty();
        java.lang.String str45 = option36.getValue(0);
        boolean boolean46 = option36.acceptsArg();
        org.apache.commons.cli.Options options47 = options24.addOption(option36);
        java.lang.String[] strArray48 = null;
        java.util.Properties properties49 = null;
        org.apache.commons.cli.CommandLine commandLine50 = defaultParser11.parse(options24, strArray48, properties49);
        java.util.List list51 = defaultParser11.expectedOpts;
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(defaultParser11);
        org.junit.Assert.assertNull(nonOptionAction14);
        org.junit.Assert.assertNull(option15);
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine23);
        org.junit.Assert.assertNotNull(options25);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(option36);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNull(str45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(options47);
        org.junit.Assert.assertNotNull(commandLine50);
        org.junit.Assert.assertNotNull(list51);
    }

    @Test
    public void test1066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1066");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options1 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList2 = options1.helpOptions();
        boolean boolean4 = options1.hasLongOption("hi!");
        org.apache.commons.cli.Options options5 = options0.addOptions(options1);
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = builder6.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("");
        org.apache.commons.cli.Option.Builder builder13 = builder9.longOpt("");
        org.apache.commons.cli.Option option14 = builder13.build();
        org.apache.commons.cli.OptionGroup optionGroup15 = options1.getOptionGroup(option14);
        boolean boolean16 = option14.hasArgs();
        option14.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder19 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder19.valueSeparator();
        org.apache.commons.cli.Option.Builder builder22 = builder19.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder24 = builder22.since("");
        org.apache.commons.cli.Option.Builder builder26 = builder22.longOpt("");
        org.apache.commons.cli.Option option27 = builder26.build();
        option27.setArgs((int) (byte) 100);
        java.lang.String str30 = option27.toString();
        option27.setRequired(false);
        option27.setArgName("");
        char char35 = option27.getValueSeparator();
        boolean boolean36 = option14.equals((java.lang.Object) char35);
        option14.setArgName("[ Option null [ARG...] :: null :: class java.lang.String ]");
        java.lang.String str39 = option14.getSince();
        java.lang.String str40 = option14.getLongOpt();
        java.lang.String str41 = option14.getArgName();
        java.lang.String str42 = option14.getKey();
        java.util.List<java.lang.String> strList43 = option14.getValuesList();
        org.junit.Assert.assertNotNull(optionList2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(options5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertNull(optionGroup15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(option27);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str30, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + 'a' + "'", char35 == 'a');
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "" + "'", str39, "");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "" + "'", str40, "");
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str41, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "" + "'", str42, "");
        org.junit.Assert.assertNotNull(strList43);
    }

    @Test
    public void test1067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1067");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder1.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder5 = builder1.hasArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder1.longOpt("hi!");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes8 = null;
        org.apache.commons.cli.Option.Builder builder9 = builder7.deprecated(deprecatedAttributes8);
        org.apache.commons.cli.Option.Builder builder11 = builder7.desc("[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test1068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1068");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder5.since("[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test1069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1069");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        java.lang.String str11 = option8.toString();
        char char12 = option8.getValueSeparator();
        java.lang.String str13 = option8.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str11, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'a' + "'", char12 == 'a');
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test1070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1070");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder2 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder0.desc("");
        org.apache.commons.cli.Option.Builder builder5 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required(false);
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder9 = builder8.required();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes10 = null;
        org.apache.commons.cli.Option.Builder builder11 = builder9.deprecated(deprecatedAttributes10);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test1071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1071");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        boolean boolean9 = option8.hasLongOpt();
        boolean boolean10 = option8.hasValueSeparator();
        java.lang.String str11 = option8.getDescription();
        java.lang.String str12 = option8.getOpt();
        boolean boolean14 = option8.equals((java.lang.Object) 1.0d);
        java.lang.String str15 = option8.getSince();
        char char16 = option8.getValueSeparator();
        boolean boolean17 = option8.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'a' + "'", char16 == 'a');
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test1072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1072");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean2 = defaultParser1.stopAtNonOption;
        java.util.List list3 = defaultParser1.expectedOpts;
        org.apache.commons.cli.DefaultParser defaultParser4 = new org.apache.commons.cli.DefaultParser();
        org.apache.commons.cli.CommandLine commandLine5 = defaultParser4.cmd;
        java.util.List list6 = defaultParser4.expectedOpts;
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction7 = org.apache.commons.cli.DefaultParser.NonOptionAction.SKIP;
        defaultParser4.nonOptionAction = nonOptionAction7;
        org.apache.commons.cli.Options options9 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList10 = options9.helpOptions();
        boolean boolean12 = options9.hasLongOption("hi!");
        java.lang.String str13 = options9.toString();
        boolean boolean15 = options9.hasShortOption("hi!");
        java.util.List<org.apache.commons.cli.Option> optionList16 = options9.helpOptions();
        java.lang.String[] strArray17 = null;
        java.util.Properties properties18 = null;
        org.apache.commons.cli.CommandLine commandLine19 = defaultParser4.parse(options9, strArray17, properties18);
        org.apache.commons.cli.DefaultParser defaultParser21 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction22 = defaultParser21.nonOptionAction;
        org.apache.commons.cli.DefaultParser defaultParser24 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean25 = defaultParser24.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser27 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction28 = defaultParser27.nonOptionAction;
        org.apache.commons.cli.Options options29 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList30 = options29.helpOptions();
        boolean boolean32 = options29.hasLongOption("hi!");
        java.lang.String[] strArray34 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties35 = null;
        org.apache.commons.cli.CommandLine commandLine37 = defaultParser27.parse(options29, strArray34, properties35, false);
        org.apache.commons.cli.DefaultParser defaultParser39 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction40 = defaultParser39.nonOptionAction;
        org.apache.commons.cli.Option option41 = defaultParser39.currentOption;
        org.apache.commons.cli.Options options42 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray48 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine49 = defaultParser39.parse(options42, strArray48);
        java.util.Properties properties50 = null;
        org.apache.commons.cli.CommandLine commandLine51 = defaultParser24.parse(options29, strArray48, properties50);
        org.apache.commons.cli.DefaultParser defaultParser53 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean54 = defaultParser53.stopAtNonOption;
        org.apache.commons.cli.DefaultParser defaultParser56 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction57 = defaultParser56.nonOptionAction;
        org.apache.commons.cli.Options options58 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList59 = options58.helpOptions();
        boolean boolean61 = options58.hasLongOption("hi!");
        java.lang.String[] strArray63 = new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" };
        java.util.Properties properties64 = null;
        org.apache.commons.cli.CommandLine commandLine66 = defaultParser56.parse(options58, strArray63, properties64, false);
        org.apache.commons.cli.DefaultParser defaultParser68 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction69 = defaultParser68.nonOptionAction;
        org.apache.commons.cli.Option option70 = defaultParser68.currentOption;
        org.apache.commons.cli.Options options71 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray77 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine78 = defaultParser68.parse(options71, strArray77);
        java.util.Properties properties79 = null;
        org.apache.commons.cli.CommandLine commandLine80 = defaultParser53.parse(options58, strArray77, properties79);
        java.util.Properties properties81 = null;
        org.apache.commons.cli.CommandLine commandLine82 = defaultParser21.parse(options29, strArray77, properties81);
        org.apache.commons.cli.CommandLine commandLine84 = defaultParser1.parse(options9, strArray77, false);
        org.apache.commons.cli.Options options85 = defaultParser1.options;
        boolean boolean86 = defaultParser1.stopAtNonOption;
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNull(list3);
        org.junit.Assert.assertNull(commandLine5);
        org.junit.Assert.assertNull(list6);
        org.junit.Assert.assertTrue("'" + nonOptionAction7 + "' != '" + org.apache.commons.cli.DefaultParser.NonOptionAction.SKIP + "'", nonOptionAction7.equals(org.apache.commons.cli.DefaultParser.NonOptionAction.SKIP));
        org.junit.Assert.assertNotNull(optionList10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str13, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(optionList16);
        org.junit.Assert.assertNotNull(commandLine19);
        org.junit.Assert.assertNull(nonOptionAction22);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNull(nonOptionAction28);
        org.junit.Assert.assertNotNull(optionList30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(strArray34);
        org.junit.Assert.assertArrayEquals(strArray34, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine37);
        org.junit.Assert.assertNull(nonOptionAction40);
        org.junit.Assert.assertNull(option41);
        org.junit.Assert.assertNotNull(strArray48);
        org.junit.Assert.assertArrayEquals(strArray48, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine49);
        org.junit.Assert.assertNotNull(commandLine51);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertNull(nonOptionAction57);
        org.junit.Assert.assertNotNull(optionList59);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertNotNull(strArray63);
        org.junit.Assert.assertArrayEquals(strArray63, new java.lang.String[] { "[ Options: [ short {} ] [ long {} ]" });
        org.junit.Assert.assertNotNull(commandLine66);
        org.junit.Assert.assertNull(nonOptionAction69);
        org.junit.Assert.assertNull(option70);
        org.junit.Assert.assertNotNull(strArray77);
        org.junit.Assert.assertArrayEquals(strArray77, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine78);
        org.junit.Assert.assertNotNull(commandLine80);
        org.junit.Assert.assertNotNull(commandLine82);
        org.junit.Assert.assertNotNull(commandLine84);
        org.junit.Assert.assertNotNull(options85);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + false + "'", boolean86 == false);
    }

    @Test
    public void test1073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1073");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        java.lang.String str11 = option8.toString();
        char char12 = option8.getValueSeparator();
        boolean boolean13 = option8.acceptsArg();
        // The following exception was thrown during execution in test generation
        try {
            int int14 = option8.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str11, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'a' + "'", char12 == 'a');
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test1074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1074");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder2 = builder0.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder2.argName("[ Option null  :: null :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.numberOfArgs((int) (short) 100);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes7 = null;
        org.apache.commons.cli.Option.Builder builder8 = builder6.deprecated(deprecatedAttributes7);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder6.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder12 = builder10.argName("[ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArgs();
        org.apache.commons.cli.Option.Builder builder15 = builder12.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder16 = builder15.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test1075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1075");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList1 = options0.helpOptions();
        boolean boolean3 = options0.hasLongOption("hi!");
        java.lang.String str4 = options0.toString();
        boolean boolean6 = options0.hasShortOption("hi!");
        org.apache.commons.cli.Option option8 = options0.getOption("hi!");
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder10 = builder9.valueSeparator();
        org.apache.commons.cli.Option.Builder builder12 = builder9.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder14 = builder12.since("");
        org.apache.commons.cli.Option.Builder builder16 = builder12.longOpt("");
        org.apache.commons.cli.Option option17 = builder16.build();
        option17.setArgs((int) (byte) 100);
        boolean boolean20 = option17.hasArgs();
        option17.setOptionalArg(false);
        boolean boolean23 = option17.hasArgs();
        boolean boolean24 = option17.isValuesEmpty();
        java.lang.String str26 = option17.getValue(0);
        boolean boolean27 = option17.acceptsArg();
        java.lang.String str28 = option17.getLongOpt();
        org.apache.commons.cli.Options options29 = options0.addOption(option17);
        option17.setArgName("[ Option null [ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(optionList1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str4, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNull(option8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
        org.junit.Assert.assertNotNull(options29);
    }

    @Test
    public void test1076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1076");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        java.util.List list3 = defaultParser1.expectedOpts;
        java.lang.String str4 = defaultParser1.currentToken;
        org.apache.commons.cli.Option option5 = null;
        defaultParser1.currentOption = option5;
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder7.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder12 = builder10.since("");
        org.apache.commons.cli.Option.Builder builder14 = builder10.longOpt("");
        org.apache.commons.cli.Option option15 = builder14.build();
        option15.setArgs((int) (byte) 100);
        boolean boolean18 = option15.hasArgs();
        option15.setOptionalArg(false);
        option15.setRequired(true);
        boolean boolean23 = option15.requiresArg();
        java.lang.Object obj24 = option15.clone();
        java.lang.String str25 = option15.getSince();
        defaultParser1.currentOption = option15;
        org.apache.commons.cli.Options options27 = defaultParser1.options;
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(list3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(obj24);
        org.junit.Assert.assertEquals(obj24.toString(), "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj24), "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj24), "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertNull(options27);
    }

    @Test
    public void test1077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest2.test1077");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        java.util.List list3 = defaultParser1.expectedOpts;
        java.lang.String str4 = defaultParser1.currentToken;
        org.apache.commons.cli.CommandLine commandLine5 = null;
        defaultParser1.cmd = commandLine5;
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction7 = defaultParser1.nonOptionAction;
        org.apache.commons.cli.Option option8 = null;
        defaultParser1.currentOption = option8;
        org.apache.commons.cli.Option.Builder builder10 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder11 = builder10.valueSeparator();
        org.apache.commons.cli.Option.Builder builder13 = builder10.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder15 = builder13.since("");
        org.apache.commons.cli.Option.Builder builder17 = builder13.longOpt("");
        org.apache.commons.cli.Option option18 = builder17.build();
        option18.setArgs((int) (byte) 100);
        java.lang.String str21 = option18.toString();
        option18.setRequired(false);
        option18.clearValues();
        java.lang.String str25 = option18.getDescription();
        boolean boolean26 = option18.isValuesEmpty();
        java.lang.String str27 = option18.getSince();
        defaultParser1.currentOption = option18;
        option18.setArgName("");
        java.lang.Object obj31 = option18.getType();
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(list3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(nonOptionAction7);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(option18);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str21, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "" + "'", str27, "");
        org.junit.Assert.assertNotNull(obj31);
        org.junit.Assert.assertEquals(obj31.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj31), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj31), "class java.lang.String");
    }
}

