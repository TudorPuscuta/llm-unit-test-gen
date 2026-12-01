package org.apache.commons.cli;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class DefaultParserRandoopTest13 {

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
    public void test6501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6501");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder1.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder5 = builder1.hasArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder1.longOpt("hi!");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes8 = null;
        org.apache.commons.cli.Option.Builder builder9 = builder7.deprecated(deprecatedAttributes8);
        org.apache.commons.cli.Option.Builder builder11 = builder7.desc("[ Options: [ short {} ] [ long {} ]");
        org.apache.commons.cli.Option.Builder builder13 = builder11.argName("[ Options: [ short {=[ Option null  :: null :: class java.lang.String ]} ] [ long {=[ Option null  :: null :: class java.lang.String ]} ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder15 = builder13.option("[ Option null [ARG...] :: null :: class org.apache.commons.cli.Option ]");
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
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test6502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6502");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer3 = null;
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder0.setDeprecatedHandler(optionConsumer3);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer5 = null;
        org.apache.commons.cli.DefaultParser.Builder builder6 = builder4.setDeprecatedHandler(optionConsumer5);
        org.apache.commons.cli.DefaultParser defaultParser7 = builder4.build();
        defaultParser7.currentToken = "[ Option null [ARG...] ::  :: class java.lang.String ]";
        defaultParser7.skipParsing = true;
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction12 = defaultParser7.nonOptionAction;
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(defaultParser7);
        org.junit.Assert.assertNull(nonOptionAction12);
    }

    @Test
    public void test6503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6503");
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
        boolean boolean15 = option8.isValuesEmpty();
        java.lang.String str16 = option8.getOpt();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter17 = option8.getConverter();
        java.lang.String str18 = option8.getValue();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(wildcardConverter17);
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test6504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6504");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        boolean boolean11 = option8.hasArgs();
        option8.setOptionalArg(false);
        java.lang.String str15 = option8.getValue((int) '#');
        java.lang.String[] strArray16 = option8.getValues();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes17 = option8.getDeprecated();
        boolean boolean18 = option8.isRequired();
        option8.setArgName("[ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ]");
        option8.setDescription("[ Option null [ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] :: null :: class java.lang.String ]");
        option8.setRequired(false);
        java.lang.String str26 = option8.getValue((int) (byte) -1);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(strArray16);
        org.junit.Assert.assertNull(deprecatedAttributes17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNull(str26);
    }

    @Test
    public void test6505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6505");
        org.apache.commons.cli.DefaultParser defaultParser0 = new org.apache.commons.cli.DefaultParser();
        org.apache.commons.cli.CommandLine commandLine1 = defaultParser0.cmd;
        java.util.List list2 = defaultParser0.expectedOpts;
        boolean boolean3 = defaultParser0.stopAtNonOption;
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList5 = options4.helpOptions();
        boolean boolean7 = options4.hasLongOption("hi!");
        java.lang.String str8 = options4.toString();
        boolean boolean10 = options4.hasShortOption("hi!");
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder12 = builder11.valueSeparator();
        org.apache.commons.cli.Option.Builder builder14 = builder11.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder16 = builder14.since("");
        org.apache.commons.cli.Option.Builder builder18 = builder14.longOpt("");
        org.apache.commons.cli.Option option19 = builder18.build();
        option19.setArgs((int) (byte) 100);
        java.lang.String str22 = option19.toString();
        org.apache.commons.cli.Options options23 = options4.addOption(option19);
        org.apache.commons.cli.DefaultParser defaultParser25 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean26 = defaultParser25.stopAtNonOption;
        org.apache.commons.cli.Options options27 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options28 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList29 = options28.helpOptions();
        boolean boolean31 = options28.hasLongOption("hi!");
        org.apache.commons.cli.Options options32 = options27.addOptions(options28);
        org.apache.commons.cli.Option.Builder builder33 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder34 = builder33.valueSeparator();
        org.apache.commons.cli.Option.Builder builder36 = builder33.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder38 = builder36.since("");
        org.apache.commons.cli.Option.Builder builder40 = builder36.longOpt("");
        org.apache.commons.cli.Option option41 = builder40.build();
        org.apache.commons.cli.OptionGroup optionGroup42 = options28.getOptionGroup(option41);
        defaultParser25.currentOption = option41;
        org.apache.commons.cli.Options options44 = new org.apache.commons.cli.Options();
        boolean boolean46 = options44.hasOption("[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DefaultParser defaultParser48 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction49 = defaultParser48.nonOptionAction;
        java.util.List list50 = defaultParser48.expectedOpts;
        java.lang.String str51 = defaultParser48.currentToken;
        org.apache.commons.cli.Option option52 = null;
        defaultParser48.currentOption = option52;
        org.apache.commons.cli.Options options54 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options55 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList56 = options55.helpOptions();
        boolean boolean58 = options55.hasLongOption("hi!");
        org.apache.commons.cli.Options options59 = options54.addOptions(options55);
        org.apache.commons.cli.DefaultParser defaultParser61 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction62 = defaultParser61.nonOptionAction;
        org.apache.commons.cli.Option option63 = defaultParser61.currentOption;
        org.apache.commons.cli.Options options64 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray70 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine71 = defaultParser61.parse(options64, strArray70);
        org.apache.commons.cli.CommandLine commandLine72 = defaultParser48.parse(options54, strArray70);
        org.apache.commons.cli.CommandLine commandLine73 = defaultParser25.parse(options44, strArray70);
        org.apache.commons.cli.CommandLine commandLine74 = defaultParser0.parse(options23, strArray70);
        org.apache.commons.cli.Options options75 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options76 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList77 = options76.helpOptions();
        boolean boolean79 = options76.hasLongOption("hi!");
        org.apache.commons.cli.Options options80 = options75.addOptions(options76);
        boolean boolean82 = options75.hasShortOption("[ Option null [ARG...] :: null :: class java.lang.String ]");
        java.util.Collection<org.apache.commons.cli.Option> optionCollection83 = options75.getOptions();
        java.lang.String[] strArray84 = null;
        org.apache.commons.cli.CommandLine commandLine86 = defaultParser0.parse(options75, strArray84, false);
        boolean boolean87 = defaultParser0.stopAtNonOption;
        defaultParser0.checkRequiredOptions();
        org.junit.Assert.assertNull(commandLine1);
        org.junit.Assert.assertNull(list2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(optionList5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[ Options: [ short {} ] [ long {} ]" + "'", str8, "[ Options: [ short {} ] [ long {} ]");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(option19);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str22, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(options23);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(optionList29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(options32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(option41);
        org.junit.Assert.assertNull(optionGroup42);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNull(nonOptionAction49);
        org.junit.Assert.assertNull(list50);
        org.junit.Assert.assertNull(str51);
        org.junit.Assert.assertNotNull(optionList56);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertNotNull(options59);
        org.junit.Assert.assertNull(nonOptionAction62);
        org.junit.Assert.assertNull(option63);
        org.junit.Assert.assertNotNull(strArray70);
        org.junit.Assert.assertArrayEquals(strArray70, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine71);
        org.junit.Assert.assertNotNull(commandLine72);
        org.junit.Assert.assertNotNull(commandLine73);
        org.junit.Assert.assertNotNull(commandLine74);
        org.junit.Assert.assertNotNull(optionList77);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertNotNull(options80);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
        org.junit.Assert.assertNotNull(optionCollection83);
        org.junit.Assert.assertNotNull(commandLine86);
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + false + "'", boolean87 == false);
    }

    @Test
    public void test6506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6506");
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
        boolean boolean15 = option8.hasArgName();
        // The following exception was thrown during execution in test generation
        try {
            int int16 = option8.getId();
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test6507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6507");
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
        java.lang.String str16 = option8.getValue("");
        boolean boolean17 = option8.hasArg();
        java.lang.String str18 = option8.getKey();
        option8.setArgName("[ Option null [ Option null  :: null :: class java.lang.String ][ARG...] :: null :: class java.lang.String ]");
        option8.clearValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str11, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char12 + "' != '" + 'a' + "'", char12 == 'a');
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test6508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6508");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null  ::  :: cl", "[ Option null [ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] :: null :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test6509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6509");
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
        org.apache.commons.cli.Options options20 = new org.apache.commons.cli.Options();
        boolean boolean22 = options20.hasOption("[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DefaultParser defaultParser24 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction25 = defaultParser24.nonOptionAction;
        java.util.List list26 = defaultParser24.expectedOpts;
        java.lang.String str27 = defaultParser24.currentToken;
        org.apache.commons.cli.Option option28 = null;
        defaultParser24.currentOption = option28;
        org.apache.commons.cli.Options options30 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options31 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList32 = options31.helpOptions();
        boolean boolean34 = options31.hasLongOption("hi!");
        org.apache.commons.cli.Options options35 = options30.addOptions(options31);
        org.apache.commons.cli.DefaultParser defaultParser37 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction38 = defaultParser37.nonOptionAction;
        org.apache.commons.cli.Option option39 = defaultParser37.currentOption;
        org.apache.commons.cli.Options options40 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray46 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine47 = defaultParser37.parse(options40, strArray46);
        org.apache.commons.cli.CommandLine commandLine48 = defaultParser24.parse(options30, strArray46);
        org.apache.commons.cli.CommandLine commandLine49 = defaultParser1.parse(options20, strArray46);
        org.apache.commons.cli.Options options50 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList51 = options50.helpOptions();
        boolean boolean53 = options50.hasLongOption("hi!");
        java.util.List<java.lang.String> strList55 = options50.getMatchingOptions("");
        org.apache.commons.cli.DefaultParser defaultParser57 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction58 = defaultParser57.nonOptionAction;
        org.apache.commons.cli.Option option59 = defaultParser57.currentOption;
        org.apache.commons.cli.Option option60 = defaultParser57.currentOption;
        org.apache.commons.cli.Options options61 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options62 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList63 = options62.helpOptions();
        boolean boolean65 = options62.hasLongOption("hi!");
        org.apache.commons.cli.Options options66 = options61.addOptions(options62);
        boolean boolean68 = options61.hasShortOption("[ Option null [ARG...] :: null :: class java.lang.String ]");
        java.lang.String[] strArray74 = new java.lang.String[] { "", "[ Option null [ARG...] :: null :: class java.lang.String ]", "[ Option null [ARG...] :: null :: class java.lang.String ]", "[ Option null [ARG...] :: null :: class java.lang.String ]", "[ Option null [ARG...] :: null :: class java.lang.String ]" };
        java.util.Properties properties75 = null;
        org.apache.commons.cli.CommandLine commandLine77 = defaultParser57.parse(options61, strArray74, properties75, true);
        org.apache.commons.cli.Options options78 = options50.addOptions(options61);
        defaultParser1.options = options78;
        defaultParser1.checkRequiredOptions();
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNull(nonOptionAction25);
        org.junit.Assert.assertNull(list26);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNotNull(optionList32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(options35);
        org.junit.Assert.assertNull(nonOptionAction38);
        org.junit.Assert.assertNull(option39);
        org.junit.Assert.assertNotNull(strArray46);
        org.junit.Assert.assertArrayEquals(strArray46, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine47);
        org.junit.Assert.assertNotNull(commandLine48);
        org.junit.Assert.assertNotNull(commandLine49);
        org.junit.Assert.assertNotNull(optionList51);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertNotNull(strList55);
        org.junit.Assert.assertNull(nonOptionAction58);
        org.junit.Assert.assertNull(option59);
        org.junit.Assert.assertNull(option60);
        org.junit.Assert.assertNotNull(optionList63);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertNotNull(options66);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertNotNull(strArray74);
        org.junit.Assert.assertArrayEquals(strArray74, new java.lang.String[] { "", "[ Option null [ARG...] :: null :: class java.lang.String ]", "[ Option null [ARG...] :: null :: class java.lang.String ]", "[ Option null [ARG...] :: null :: class java.lang.String ]", "[ Option null [ARG...] :: null :: class java.lang.String ]" });
        org.junit.Assert.assertNotNull(commandLine77);
        org.junit.Assert.assertNotNull(options78);
    }

    @Test
    public void test6510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6510");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder0.setAllowPartialMatching(false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer5 = null;
        org.apache.commons.cli.DefaultParser.Builder builder6 = builder4.setDeprecatedHandler(optionConsumer5);
        org.apache.commons.cli.DefaultParser defaultParser7 = builder6.build();
        org.apache.commons.cli.DefaultParser.Builder builder9 = builder6.setAllowPartialMatching(false);
        org.apache.commons.cli.DefaultParser.Builder builder11 = builder6.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer12 = null;
        org.apache.commons.cli.DefaultParser.Builder builder13 = builder11.setDeprecatedHandler(optionConsumer12);
        org.apache.commons.cli.DefaultParser.Builder builder15 = builder13.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        org.apache.commons.cli.DefaultParser defaultParser16 = builder13.get();
        defaultParser16.handleConcatenatedOptions("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(defaultParser7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(defaultParser16);
    }

    @Test
    public void test6511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6511");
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
        java.lang.String str30 = option17.getOpt();
        java.lang.String str32 = option17.getValue("[ Option null [ Option null  :: null :: class java.lang.String ][ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.Converter<?, ?> wildcardConverter33 = option17.getConverter();
        java.lang.String str34 = option17.getLongOpt();
        // The following exception was thrown during execution in test generation
        try {
            int int35 = option17.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "[ Option null [ Option null  :: null :: class java.lang.String ][ARG...] :: null :: class java.lang.String ]" + "'", str32, "[ Option null [ Option null  :: null :: class java.lang.String ][ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(wildcardConverter33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "" + "'", str34, "");
    }

    @Test
    public void test6512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6512");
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
        boolean boolean15 = option8.isValuesEmpty();
        java.lang.String str17 = option8.getValue(0);
        boolean boolean18 = option8.acceptsArg();
        java.lang.Object obj19 = option8.clone();
        java.lang.String str20 = option8.getArgName();
        java.lang.String str21 = option8.getValue();
        boolean boolean22 = option8.isDeprecated();
        boolean boolean23 = option8.isDeprecated();
        boolean boolean24 = option8.hasArg();
        option8.setArgs(0);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test6513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6513");
        org.apache.commons.cli.DefaultParser defaultParser1 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction2 = defaultParser1.nonOptionAction;
        org.apache.commons.cli.Option option3 = defaultParser1.currentOption;
        org.apache.commons.cli.Options options4 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine11 = defaultParser1.parse(options4, strArray10);
        org.apache.commons.cli.Options options12 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options13 = options4.addOptions(options12);
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection14 = options4.getOptionGroups();
        org.junit.Assert.assertNull(nonOptionAction2);
        org.junit.Assert.assertNull(option3);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine11);
        org.junit.Assert.assertNotNull(options13);
        org.junit.Assert.assertNotNull(optionGroupCollection14);
    }

    @Test
    public void test6514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6514");
        org.apache.commons.cli.DefaultParser defaultParser0 = new org.apache.commons.cli.DefaultParser();
        org.apache.commons.cli.Option option1 = defaultParser0.currentOption;
        java.lang.String str2 = defaultParser0.currentToken;
        org.apache.commons.cli.Option option3 = defaultParser0.currentOption;
        org.apache.commons.cli.CommandLine commandLine4 = defaultParser0.cmd;
        defaultParser0.currentToken = "[ Options: [ short {=[ Option null  :: null :: class java.lang.String ]} ] [ long {=[ Option null  :: null :: class java.lang.String ]} ]";
        org.junit.Assert.assertNull(option1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(option3);
        org.junit.Assert.assertNull(commandLine4);
    }

    @Test
    public void test6515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6515");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder4 = builder0.required(false);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = null;
        org.apache.commons.cli.Option.Builder builder6 = builder0.deprecated(deprecatedAttributes5);
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("[ Option null  :: [ Option null [ARG...] :: [ Options: [ short {=[ Option null  :: null :: class java.lang.String ]} ] [ long {=[ Option null  :: null :: class java.lang.String ]} ] :: class org.apache.commons.cli.Option ] :: class java.lang.String ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder10 = builder6.option("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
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
    public void test6516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6516");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder1 = builder0.valueSeparator();
        org.apache.commons.cli.Option.Builder builder3 = builder0.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder5 = builder3.since("");
        org.apache.commons.cli.Option.Builder builder7 = builder3.longOpt("");
        org.apache.commons.cli.Option option8 = builder7.build();
        option8.setArgs((int) (byte) 100);
        org.apache.commons.cli.Converter<?, ?> wildcardConverter11 = option8.getConverter();
        boolean boolean12 = option8.hasOptionalArg();
        java.lang.Object obj13 = option8.getType();
        boolean boolean14 = option8.hasArg();
        java.lang.String str15 = option8.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertNotNull(wildcardConverter11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(obj13);
        org.junit.Assert.assertEquals(obj13.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj13), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj13), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test6517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6517");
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
        boolean boolean20 = option17.hasArgs();
        option17.setDescription("[ Option null  ::  :: class java.lang.String ]");
        option17.setOptionalArg(false);
        option17.setLongOpt("[ Option null [ Option null  :: null :: cl");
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
    }

    @Test
    public void test6518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6518");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder0.setAllowPartialMatching(false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer5 = null;
        org.apache.commons.cli.DefaultParser.Builder builder6 = builder4.setDeprecatedHandler(optionConsumer5);
        org.apache.commons.cli.DefaultParser defaultParser7 = builder6.build();
        org.apache.commons.cli.DefaultParser.Builder builder9 = builder6.setAllowPartialMatching(false);
        org.apache.commons.cli.DefaultParser.Builder builder11 = builder6.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer12 = null;
        org.apache.commons.cli.DefaultParser.Builder builder13 = builder11.setDeprecatedHandler(optionConsumer12);
        org.apache.commons.cli.DefaultParser.Builder builder15 = builder13.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        org.apache.commons.cli.DefaultParser.Builder builder17 = builder15.setAllowPartialMatching(true);
        org.apache.commons.cli.DefaultParser.Builder builder19 = builder15.setAllowPartialMatching(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(defaultParser7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
    }

    @Test
    public void test6519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6519");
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
        org.apache.commons.cli.Options options74 = defaultParser0.options;
        defaultParser0.checkRequiredOptions();
        defaultParser0.skipParsing = true;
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
        org.junit.Assert.assertNotNull(options74);
    }

    @Test
    public void test6520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6520");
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
        defaultParser1.handleConcatenatedOptions("[ Option null [ARG...] :: null :: class java.lang.String ]");
        defaultParser1.handleConcatenatedOptions("[ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Options options58 = defaultParser1.options;
        java.util.Collection<org.apache.commons.cli.OptionGroup> optionGroupCollection59 = options58.getOptionGroups();
        org.apache.commons.cli.Option.Builder builder60 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder61 = builder60.valueSeparator();
        org.apache.commons.cli.Option.Builder builder63 = builder60.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder65 = builder63.since("");
        org.apache.commons.cli.Option.Builder builder67 = builder63.longOpt("");
        org.apache.commons.cli.Option option68 = builder67.build();
        option68.setArgs((int) (byte) 100);
        boolean boolean71 = option68.hasArgs();
        option68.setOptionalArg(false);
        java.lang.String[] strArray74 = option68.getValues();
        option68.setArgs((int) (byte) 1);
        boolean boolean77 = option68.isDeprecated();
        org.apache.commons.cli.Options options78 = options58.addOption(option68);
        boolean boolean80 = options58.hasShortOption("[ Option null  :: null :: class org.apache.commons.cli.Option$Builder ]");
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
        org.junit.Assert.assertNotNull(options58);
        org.junit.Assert.assertNotNull(optionGroupCollection59);
        org.junit.Assert.assertNotNull(builder60);
        org.junit.Assert.assertNotNull(builder61);
        org.junit.Assert.assertNotNull(builder63);
        org.junit.Assert.assertNotNull(builder65);
        org.junit.Assert.assertNotNull(builder67);
        org.junit.Assert.assertNotNull(option68);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + true + "'", boolean71 == true);
        org.junit.Assert.assertNull(strArray74);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertNotNull(options78);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
    }

    @Test
    public void test6521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6521");
        org.apache.commons.cli.Options options0 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList1 = options0.helpOptions();
        org.apache.commons.cli.DefaultParser defaultParser3 = new org.apache.commons.cli.DefaultParser(false);
        boolean boolean4 = defaultParser3.stopAtNonOption;
        org.apache.commons.cli.Options options5 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options6 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList7 = options6.helpOptions();
        boolean boolean9 = options6.hasLongOption("hi!");
        org.apache.commons.cli.Options options10 = options5.addOptions(options6);
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder12 = builder11.valueSeparator();
        org.apache.commons.cli.Option.Builder builder14 = builder11.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder16 = builder14.since("");
        org.apache.commons.cli.Option.Builder builder18 = builder14.longOpt("");
        org.apache.commons.cli.Option option19 = builder18.build();
        org.apache.commons.cli.OptionGroup optionGroup20 = options6.getOptionGroup(option19);
        defaultParser3.currentOption = option19;
        org.apache.commons.cli.Options options22 = new org.apache.commons.cli.Options();
        boolean boolean24 = options22.hasOption("[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.apache.commons.cli.DefaultParser defaultParser26 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction27 = defaultParser26.nonOptionAction;
        java.util.List list28 = defaultParser26.expectedOpts;
        java.lang.String str29 = defaultParser26.currentToken;
        org.apache.commons.cli.Option option30 = null;
        defaultParser26.currentOption = option30;
        org.apache.commons.cli.Options options32 = new org.apache.commons.cli.Options();
        org.apache.commons.cli.Options options33 = new org.apache.commons.cli.Options();
        java.util.List<org.apache.commons.cli.Option> optionList34 = options33.helpOptions();
        boolean boolean36 = options33.hasLongOption("hi!");
        org.apache.commons.cli.Options options37 = options32.addOptions(options33);
        org.apache.commons.cli.DefaultParser defaultParser39 = new org.apache.commons.cli.DefaultParser(false);
        org.apache.commons.cli.DefaultParser.NonOptionAction nonOptionAction40 = defaultParser39.nonOptionAction;
        org.apache.commons.cli.Option option41 = defaultParser39.currentOption;
        org.apache.commons.cli.Options options42 = new org.apache.commons.cli.Options();
        java.lang.String[] strArray48 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" };
        org.apache.commons.cli.CommandLine commandLine49 = defaultParser39.parse(options42, strArray48);
        org.apache.commons.cli.CommandLine commandLine50 = defaultParser26.parse(options32, strArray48);
        org.apache.commons.cli.CommandLine commandLine51 = defaultParser3.parse(options22, strArray48);
        org.apache.commons.cli.Options options52 = options0.addOptions(options22);
        boolean boolean54 = options22.hasLongOption("[ Options: [ short {} ] [ long {} ]");
        boolean boolean56 = options22.hasShortOption("[ Options: [ short {=[ Option null [ARG...] :: null :: class java.lang.String ]} ] [ long {=[ Option null [ARG...] :: null :: class java.lang.String ]} ]");
        org.apache.commons.cli.Option.Builder builder57 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder58 = builder57.valueSeparator();
        org.apache.commons.cli.Option.Builder builder60 = builder57.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder62 = builder60.since("");
        org.apache.commons.cli.Option.Builder builder64 = builder60.longOpt("");
        org.apache.commons.cli.Option option65 = builder64.build();
        boolean boolean66 = option65.hasLongOpt();
        boolean boolean67 = option65.hasValueSeparator();
        boolean boolean68 = option65.requiresArg();
        option65.setValueSeparator('4');
        option65.clearValues();
        java.util.List<java.lang.String> strList72 = option65.getValuesList();
        java.lang.String str73 = option65.getValue();
        int int74 = option65.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup75 = options22.getOptionGroup(option65);
        org.apache.commons.cli.Converter<?, ?> wildcardConverter76 = option65.getConverter();
        org.junit.Assert.assertNotNull(optionList1);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(optionList7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(options10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(option19);
        org.junit.Assert.assertNull(optionGroup20);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNull(nonOptionAction27);
        org.junit.Assert.assertNull(list28);
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNotNull(optionList34);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(options37);
        org.junit.Assert.assertNull(nonOptionAction40);
        org.junit.Assert.assertNull(option41);
        org.junit.Assert.assertNotNull(strArray48);
        org.junit.Assert.assertArrayEquals(strArray48, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertNotNull(commandLine49);
        org.junit.Assert.assertNotNull(commandLine50);
        org.junit.Assert.assertNotNull(commandLine51);
        org.junit.Assert.assertNotNull(options52);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNotNull(builder57);
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertNotNull(builder60);
        org.junit.Assert.assertNotNull(builder62);
        org.junit.Assert.assertNotNull(builder64);
        org.junit.Assert.assertNotNull(option65);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + true + "'", boolean67 == true);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertNotNull(strList72);
        org.junit.Assert.assertNull(str73);
        org.junit.Assert.assertTrue("'" + int74 + "' != '" + (-1) + "'", int74 == (-1));
        org.junit.Assert.assertNull(optionGroup75);
        org.junit.Assert.assertNotNull(wildcardConverter76);
    }

    @Test
    public void test6522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6522");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer3 = null;
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder2.setDeprecatedHandler(optionConsumer3);
        org.apache.commons.cli.DefaultParser.Builder builder6 = builder2.setAllowPartialMatching(false);
        org.apache.commons.cli.DefaultParser defaultParser7 = builder6.build();
        org.apache.commons.cli.DefaultParser.Builder builder9 = builder6.setStripLeadingAndTrailingQuotes((java.lang.Boolean) true);
        org.apache.commons.cli.DefaultParser.Builder builder11 = builder9.setAllowPartialMatching(false);
        org.apache.commons.cli.DefaultParser defaultParser12 = builder9.get();
        org.apache.commons.cli.CommandLine commandLine13 = defaultParser12.cmd;
        defaultParser12.currentToken = "[ Option null  :: [ Option null [ARG...] :: [ Options: [ short {=[ Option null  :: null :: class java.lang.String ]} ] [ long {=[ Option null  :: null :: class java.lang.String ]} ] :: class org.apache.commons.cli.Option ] :: class java.lang.String ]";
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(defaultParser7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(defaultParser12);
        org.junit.Assert.assertNull(commandLine13);
    }

    @Test
    public void test6523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6523");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer3 = null;
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder2.setDeprecatedHandler(optionConsumer3);
        org.apache.commons.cli.DefaultParser defaultParser5 = builder4.build();
        org.apache.commons.cli.DefaultParser defaultParser6 = builder4.build();
        org.apache.commons.cli.CommandLine commandLine7 = defaultParser6.cmd;
        defaultParser6.currentToken = "";
        defaultParser6.currentToken = "[ Option null  ::  :: class java.lang.String ]";
        defaultParser6.currentToken = "[ Option null [ARG...] :: [ Option null [ARG...] :: null :: class java.lang.String ] :: class java.lang.String ]";
        java.util.List list14 = null;
        defaultParser6.expectedOpts = list14;
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(defaultParser5);
        org.junit.Assert.assertNotNull(defaultParser6);
        org.junit.Assert.assertNull(commandLine7);
    }

    @Test
    public void test6524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6524");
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
        defaultParser1.checkRequiredOptions();
        defaultParser1.checkRequiredOptions();
        defaultParser1.skipParsing = true;
        org.apache.commons.cli.Option.Builder builder58 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder59 = builder58.valueSeparator();
        org.apache.commons.cli.Option.Builder builder61 = builder58.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder63 = builder61.since("");
        org.apache.commons.cli.Option.Builder builder65 = builder61.longOpt("");
        org.apache.commons.cli.Option option66 = builder65.build();
        option66.setArgs((int) (byte) 100);
        org.apache.commons.cli.Converter<?, ?> wildcardConverter69 = option66.getConverter();
        defaultParser1.currentOption = option66;
        java.lang.String str71 = option66.getLongOpt();
        option66.processValue("[ Option null [ Option null [ARG...] :: null :: class java.lang.String ][ARG...] :: null :: class java.lang.String ]");
        java.lang.String str74 = option66.getSince();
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
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertNotNull(builder59);
        org.junit.Assert.assertNotNull(builder61);
        org.junit.Assert.assertNotNull(builder63);
        org.junit.Assert.assertNotNull(builder65);
        org.junit.Assert.assertNotNull(option66);
        org.junit.Assert.assertNotNull(wildcardConverter69);
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "" + "'", str71, "");
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "" + "'", str74, "");
    }

    @Test
    public void test6525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6525");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer3 = null;
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder2.setDeprecatedHandler(optionConsumer3);
        org.apache.commons.cli.DefaultParser.Builder builder6 = builder2.setAllowPartialMatching(false);
        org.apache.commons.cli.DefaultParser defaultParser7 = builder6.build();
        org.apache.commons.cli.DefaultParser.Builder builder9 = builder6.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer10 = null;
        org.apache.commons.cli.DefaultParser.Builder builder11 = builder9.setDeprecatedHandler(optionConsumer10);
        org.apache.commons.cli.DefaultParser.Builder builder13 = builder11.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        org.apache.commons.cli.DefaultParser defaultParser14 = builder13.get();
        defaultParser14.currentToken = "[ Option null  :: [ Option null [ARG...] :: [ Options: [ short {=[ Option null  :: null :: class java.lang.String ]} ] [ long {=[ Option null  :: null :: class java.lang.String ]} ] :: class org.apache.commons.cli.Option ] :: class java.lang.String ]";
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(defaultParser7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(defaultParser14);
    }

    @Test
    public void test6526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6526");
        org.apache.commons.cli.DefaultParser.Builder builder0 = org.apache.commons.cli.DefaultParser.builder();
        org.apache.commons.cli.DefaultParser.Builder builder2 = builder0.setStripLeadingAndTrailingQuotes((java.lang.Boolean) false);
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer3 = null;
        org.apache.commons.cli.DefaultParser.Builder builder4 = builder0.setDeprecatedHandler(optionConsumer3);
        org.apache.commons.cli.DefaultParser defaultParser5 = builder4.get();
        java.util.function.Consumer<org.apache.commons.cli.Option> optionConsumer6 = null;
        org.apache.commons.cli.DefaultParser.Builder builder7 = builder4.setDeprecatedHandler(optionConsumer6);
        org.apache.commons.cli.DefaultParser defaultParser8 = builder4.build();
        org.apache.commons.cli.DefaultParser defaultParser9 = builder4.get();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(defaultParser5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(defaultParser8);
        org.junit.Assert.assertNotNull(defaultParser9);
    }

    @Test
    public void test6527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultParserRandoopTest13.test6527");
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
        java.lang.String str18 = option8.getValue((int) (byte) 1);
        option8.setOptionalArg(true);
        boolean boolean21 = option8.hasValueSeparator();
        java.lang.String str22 = option8.getArgName();
        java.lang.String str23 = option8.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(option8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[ Option null [ARG...] :: null :: class java.lang.String ]" + "'", str11, "[ Option null [ARG...] :: null :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + 'a' + "'", char16 == 'a');
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
    }
}

