package org.apache.commons.cli;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class OptionGroupRandoopTest2 {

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
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1001");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        boolean boolean6 = optionGroup0.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        boolean boolean8 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        java.util.Collection<java.lang.String> strCollection11 = optionGroup0.getNames();
        boolean boolean12 = optionGroup0.isRequired();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(strCollection11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test1002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1002");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder8 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder8.since("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder11.desc("[]");
        org.apache.commons.cli.Option.Builder builder14 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder16 = builder13.argName("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder13.required();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("hi!");
        org.apache.commons.cli.Option option20 = builder19.get();
        int int21 = option20.getArgs();
        java.lang.String str22 = option20.getArgName();
        option20.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes25 = option20.getDeprecated();
        option20.setLongOpt("");
        option20.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        option20.setDescription("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str32 = option20.getKey();
        option20.setRequired(false);
        java.lang.String str36 = option20.getValue("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes37 = option20.getDeprecated();
        org.apache.commons.cli.Option.Builder builder38 = builder10.deprecated(deprecatedAttributes37);
        org.apache.commons.cli.Option.Builder builder40 = builder38.hasArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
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
        org.junit.Assert.assertNotNull(deprecatedAttributes25);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "" + "'", str32, "");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "" + "'", str36, "");
        org.junit.Assert.assertNotNull(deprecatedAttributes37);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
    }

    @Test
    public void test1003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1003");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]", "[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1004");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.desc("");
        org.apache.commons.cli.Option.Builder builder8 = builder2.hasArg();
        org.apache.commons.cli.Option.Builder builder9 = builder2.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = builder2.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test1005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1005");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isSelected();
        boolean boolean7 = optionGroup0.isRequired();
        java.lang.String str8 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(optionCollection9);
    }

    @Test
    public void test1006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1006");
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
        java.lang.String str17 = option9.getOpt();
        java.lang.Object obj18 = option9.clone();
        boolean boolean19 = option9.acceptsArg();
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
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNotNull(obj18);
        org.junit.Assert.assertEquals(obj18.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj18), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj18), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test1007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1007");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("Option 'null''hi!': Deprecated", "[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''hi!': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1008");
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
        boolean boolean16 = option9.hasArg();
        option9.setOptionalArg(false);
        boolean boolean19 = option9.hasLongOpt();
        boolean boolean20 = option9.hasLongOpt();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test1009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1009");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(false);
        org.apache.commons.cli.Option.Builder builder6 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder6.required();
        org.apache.commons.cli.Option.Builder builder9 = builder6.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder11 = builder9.valueSeparator('\000');
        org.apache.commons.cli.Option.Builder builder13 = builder9.hasArg(true);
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
    public void test1010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1010");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option option3 = null;
        optionGroup0.setSelected(option3);
        optionGroup0.setRequired(true);
    }

    @Test
    public void test1011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1011");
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
        option9.setArgs(104);
        option9.setValueSeparator('a');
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
    }

    @Test
    public void test1012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1012");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: hi! :: class java.lang.String ]", "[--hi! []]", false, "[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1013");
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
        option9.setValueSeparator('4');
        boolean boolean16 = option9.hasArg();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test1014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1014");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        optionGroup0.setRequired(true);
        boolean boolean9 = optionGroup0.isSelected();
        optionGroup0.setRequired(true);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test1015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1015");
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
        java.util.Collection<org.apache.commons.cli.Option> optionCollection14 = optionGroup10.getOptions();
        org.apache.commons.cli.OptionGroup optionGroup15 = new org.apache.commons.cli.OptionGroup();
        optionGroup15.setRequired(false);
        optionGroup15.setRequired(true);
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
        boolean boolean34 = option29.requiresArg();
        optionGroup15.setSelected(option29);
        java.lang.String str36 = option29.getDescription();
        boolean boolean37 = option29.isRequired();
        option29.setValueSeparator(' ');
        org.apache.commons.cli.OptionGroup optionGroup40 = new org.apache.commons.cli.OptionGroup();
        optionGroup40.setRequired(false);
        boolean boolean43 = optionGroup40.isSelected();
        org.apache.commons.cli.Option.Builder builder44 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder46 = builder44.desc("[]");
        org.apache.commons.cli.Option.Builder builder47 = builder46.deprecated();
        org.apache.commons.cli.Option.Builder builder49 = builder46.argName("[]");
        org.apache.commons.cli.Option.Builder builder50 = builder46.required();
        org.apache.commons.cli.Option.Builder builder52 = builder50.longOpt("hi!");
        org.apache.commons.cli.Option option53 = builder52.get();
        org.apache.commons.cli.OptionGroup optionGroup54 = new org.apache.commons.cli.OptionGroup();
        boolean boolean55 = optionGroup54.isSelected();
        boolean boolean56 = optionGroup54.isSelected();
        boolean boolean57 = option53.equals((java.lang.Object) optionGroup54);
        java.lang.String str58 = option53.getDescription();
        optionGroup40.setSelected(option53);
        char char60 = option53.getValueSeparator();
        java.lang.String str61 = option53.getKey();
        boolean boolean62 = option29.equals((java.lang.Object) str61);
        optionGroup10.setSelected(option29);
        char char64 = option29.getValueSeparator();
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
        org.junit.Assert.assertNotNull(optionCollection14);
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
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "[]" + "'", str36, "[]");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(option53);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "[]" + "'", str58, "[]");
        org.junit.Assert.assertTrue("'" + char60 + "' != '" + '\000' + "'", char60 == '\000');
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "hi!" + "'", str61, "hi!");
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + char64 + "' != '" + ' ' + "'", char64 == ' ');
    }

    @Test
    public void test1016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1016");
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
        java.lang.String str14 = optionGroup10.toString();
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
    }

    @Test
    public void test1017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1017");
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
        char char17 = option9.getValueSeparator();
        boolean boolean18 = option9.isValuesEmpty();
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
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '\000' + "'", char17 == '\000');
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test1018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1018");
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
        boolean boolean14 = option9.hasValueSeparator();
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test1019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1019");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder2.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder11 = builder9.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder13 = builder11.numberOfArgs(1);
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
    public void test1020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1020");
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
        boolean boolean14 = option9.hasOptionalArg();
        java.lang.String[] strArray15 = option9.getValues();
        char char16 = option9.getValueSeparator();
        option9.setDescription("Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNull(strArray15);
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + ' ' + "'", char16 == ' ');
    }

    @Test
    public void test1021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1021");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.lang.String str6 = optionGroup0.toString();
        java.lang.String str7 = optionGroup0.getSelected();
        java.lang.String str8 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(optionCollection9);
    }

    @Test
    public void test1022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1022");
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
        java.lang.String str18 = option9.getValue("hi!");
        boolean boolean19 = option9.hasOptionalArg();
        java.lang.String str20 = option9.getLongOpt();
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
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
    }

    @Test
    public void test1023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1023");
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
        java.lang.String str16 = option9.getValue();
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
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test1024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1024");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        option9.setValueSeparator('4');
        boolean boolean13 = option9.acceptsArg();
        java.util.List<java.lang.String> strList14 = option9.getValuesList();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(strList14);
    }

    @Test
    public void test1025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1025");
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
        option9.setRequired(true);
        int int16 = option9.getArgs();
        boolean boolean17 = option9.hasLongOpt();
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
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test1026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1026");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("");
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArg(true);
        org.apache.commons.cli.Option option12 = builder11.get();
        option12.setArgName("[]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(option12);
    }

    @Test
    public void test1027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1027");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        java.lang.String str8 = optionGroup0.toString();
        java.lang.String str9 = optionGroup0.toString();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "[]" + "'", str9, "[]");
    }

    @Test
    public void test1028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1028");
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
        option9.setArgName("hi!");
        java.lang.String str23 = option9.getOpt();
        boolean boolean24 = option9.isDeprecated();
        java.lang.String str25 = option9.getOpt();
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
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNull(str25);
    }

    @Test
    public void test1029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1029");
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
        boolean boolean22 = option9.isValuesEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(obj21);
        org.junit.Assert.assertEquals(obj21.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj21), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj21), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test1030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1030");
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
        option9.setArgName("[--hi! []]");
        boolean boolean20 = option9.isValuesEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test1031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1031");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter11 = option9.getConverter();
        java.lang.String str13 = option9.getValue("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(wildcardConverter11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test1032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1032");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        java.lang.String str6 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection8 = optionGroup0.getNames();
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
        option18.setDescription("hi!");
        java.lang.String str33 = option18.toDeprecatedString();
        org.apache.commons.cli.OptionGroup optionGroup34 = optionGroup0.addOption(option18);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertNotNull(strCollection8);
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str33, "Option 'null''hi!': Deprecated");
        org.junit.Assert.assertNotNull(optionGroup34);
    }

    @Test
    public void test1033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1033");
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
        boolean boolean14 = option9.hasOptionalArg();
        java.lang.String str15 = option9.getArgName();
        boolean boolean16 = option9.hasArg();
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
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[]" + "'", str15, "[]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test1034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1034");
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
        option9.setDescription("");
        option9.setLongOpt("[ Option null hi! Deprecated :: hi! :: class java.lang.String ]");
        boolean boolean35 = option9.hasOptionalArg();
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
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test1035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1035");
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
        boolean boolean23 = option9.hasArg();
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
    public void test1036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1036");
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
        option9.setArgName("[ Option null  Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ]");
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
    public void test1037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1037");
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
        option9.setArgName("");
        java.lang.String str16 = option9.getKey();
        boolean boolean17 = option9.hasArgName();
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test1038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1038");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: hi! :: class java.lang.String ]", "[--hi! []]", true, "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1039");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder2.numberOfArgs((int) (short) -1);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder8.valueSeparator('a');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder12 = builder8.option("[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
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
    public void test1040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1040");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder2.numberOfArgs((int) (short) -1);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder2.hasArg();
        org.apache.commons.cli.Option.Builder builder9 = builder2.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = builder2.since("[]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test1041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1041");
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
        java.util.List<java.lang.String> strList23 = option14.getValuesList();
        boolean boolean24 = option14.isDeprecated();
        java.lang.String str25 = option14.getArgName();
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
        org.junit.Assert.assertNotNull(strList23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
    }

    @Test
    public void test1042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1042");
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
        java.lang.String str16 = option9.getDescription();
        boolean boolean17 = option9.isDeprecated();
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test1043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1043");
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
        java.lang.String[] strArray25 = option9.getValues();
        java.lang.String str26 = option9.getSince();
        boolean boolean27 = option9.hasArg();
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
        org.junit.Assert.assertNull(strArray25);
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test1044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1044");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        optionGroup0.setRequired(true);
        java.lang.String str7 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection8 = optionGroup0.getOptions();
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(optionCollection8);
    }

    @Test
    public void test1045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1045");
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
        option9.setLongOpt("");
        boolean boolean24 = option9.isValuesEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test1046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1046");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder7.numberOfArgs((int) ' ');
        org.apache.commons.cli.Option.Builder builder11 = builder7.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test1047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1047");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder4 = builder0.desc("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = null;
        org.apache.commons.cli.Option.Builder builder6 = builder4.deprecated(deprecatedAttributes5);
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder9 = builder6.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test1048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1048");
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
        option9.clearValues();
        java.lang.String str18 = option9.getKey();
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
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
    }

    @Test
    public void test1049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1049");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder11 = builder7.since("[]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test1050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1050");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        boolean boolean8 = optionGroup0.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection10 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection11 = optionGroup0.getNames();
        boolean boolean12 = optionGroup0.isSelected();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertNotNull(optionCollection10);
        org.junit.Assert.assertNotNull(strCollection11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test1051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1051");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option option3 = null;
        optionGroup0.setSelected(option3);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder9.argName("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder9.required();
        org.apache.commons.cli.Option.Builder builder15 = builder13.longOpt("hi!");
        org.apache.commons.cli.Option option16 = builder15.get();
        org.apache.commons.cli.OptionGroup optionGroup17 = new org.apache.commons.cli.OptionGroup();
        boolean boolean18 = optionGroup17.isSelected();
        boolean boolean19 = optionGroup17.isSelected();
        boolean boolean20 = option16.equals((java.lang.Object) optionGroup17);
        java.lang.String str21 = option16.getDescription();
        java.lang.String str23 = option16.getValue((int) 'a');
        java.lang.String str24 = option16.getArgName();
        org.apache.commons.cli.OptionGroup optionGroup25 = optionGroup0.addOption(option16);
        java.lang.String str26 = optionGroup0.getSelected();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(strCollection6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(option16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[]" + "'", str24, "[]");
        org.junit.Assert.assertNotNull(optionGroup25);
        org.junit.Assert.assertNull(str26);
    }

    @Test
    public void test1052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1052");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder11 = builder5.valueSeparator();
        org.apache.commons.cli.Option.Builder builder12 = builder11.required();
        org.apache.commons.cli.Option.Builder builder14 = builder11.since("Option 'null''': Deprecated");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder16 = builder14.option("[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]");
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
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test1053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1053");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("Option 'null''hi!': Deprecated", "Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''hi!': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1054");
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
        boolean boolean22 = option14.isRequired();
        boolean boolean23 = option14.isRequired();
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test1055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1055");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        option9.setValueSeparator('4');
        boolean boolean13 = option9.hasValueSeparator();
        java.lang.String str14 = option9.getArgName();
        boolean boolean15 = option9.isRequired();
        boolean boolean16 = option9.acceptsArg();
        char char17 = option9.getValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '4' + "'", char17 == '4');
    }

    @Test
    public void test1056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1056");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isSelected();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder9.argName("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder9.required();
        org.apache.commons.cli.Option.Builder builder15 = builder13.longOpt("hi!");
        org.apache.commons.cli.Option option16 = builder15.get();
        boolean boolean17 = option16.acceptsArg();
        java.lang.String str19 = option16.getValue("");
        java.lang.String str20 = option16.toString();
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
        option16.setType((java.lang.Object) str34);
        java.lang.String str36 = option16.getArgName();
        java.lang.String str37 = option16.getKey();
        java.lang.Object obj38 = option16.clone();
        optionGroup0.setSelected(option16);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(strCollection6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(option16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str20, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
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
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "[]" + "'", str36, "[]");
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "hi!" + "'", str37, "hi!");
        org.junit.Assert.assertNotNull(obj38);
        org.junit.Assert.assertEquals(obj38.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj38), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj38), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test1057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1057");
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
        boolean boolean16 = option9.hasArgName();
        java.lang.String str17 = option9.toString();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str17, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test1058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1058");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        option9.setValueSeparator('4');
        boolean boolean13 = option9.hasValueSeparator();
        java.lang.String str14 = option9.getArgName();
        boolean boolean15 = option9.isRequired();
        boolean boolean16 = option9.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test1059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1059");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.lang.String str5 = optionGroup0.toString();
        java.lang.String str6 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[]" + "'", str5, "[]");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(optionCollection7);
    }

    @Test
    public void test1060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1060");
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
        option9.clearValues();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter17 = option9.getConverter();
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
        org.junit.Assert.assertNotNull(wildcardConverter17);
    }

    @Test
    public void test1061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1061");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        option9.setValueSeparator(' ');
        option9.setLongOpt("Option 'null''hi!': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
    }

    @Test
    public void test1062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1062");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasOptionalArg();
        option9.setArgName("Option 'null''hi!': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test1063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1063");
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
        java.lang.String str30 = option9.getKey();
        java.lang.Object obj31 = option9.clone();
        java.lang.String str33 = option9.getValue(0);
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
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "[]" + "'", str29, "[]");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "hi!" + "'", str30, "hi!");
        org.junit.Assert.assertNotNull(obj31);
        org.junit.Assert.assertEquals(obj31.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj31), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj31), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNull(str33);
    }

    @Test
    public void test1064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1064");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = option9.addValue("hi!");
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
    }

    @Test
    public void test1065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1065");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = builder6.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder10 = builder6.required();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder12 = builder6.option("[]");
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
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test1066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1066");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.toString();
        boolean boolean7 = optionGroup0.isRequired();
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
        java.lang.String str26 = option17.getValue("");
        java.util.List<java.lang.String> strList27 = option17.getValuesList();
        optionGroup0.setSelected(option17);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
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
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertNotNull(strList27);
    }

    @Test
    public void test1067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1067");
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test1068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1068");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[]", "", true, "[ Option null hi! Deprecated :: hi! :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1069");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isSelected();
        org.apache.commons.cli.OptionGroup optionGroup2 = new org.apache.commons.cli.OptionGroup();
        optionGroup2.setRequired(false);
        boolean boolean5 = optionGroup2.isRequired();
        java.lang.String str6 = optionGroup2.toString();
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder9.argName("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder9.required();
        org.apache.commons.cli.Option.Builder builder15 = builder13.longOpt("hi!");
        org.apache.commons.cli.Option option16 = builder15.get();
        org.apache.commons.cli.OptionGroup optionGroup17 = new org.apache.commons.cli.OptionGroup();
        boolean boolean18 = optionGroup17.isSelected();
        boolean boolean19 = optionGroup17.isSelected();
        boolean boolean20 = option16.equals((java.lang.Object) optionGroup17);
        boolean boolean21 = option16.hasArg();
        org.apache.commons.cli.OptionGroup optionGroup22 = optionGroup2.addOption(option16);
        org.apache.commons.cli.OptionGroup optionGroup23 = optionGroup0.addOption(option16);
        org.apache.commons.cli.Option.Builder builder24 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder26 = builder24.desc("[]");
        org.apache.commons.cli.Option.Builder builder27 = builder26.deprecated();
        org.apache.commons.cli.Option.Builder builder29 = builder26.argName("[]");
        org.apache.commons.cli.Option.Builder builder30 = builder26.required();
        org.apache.commons.cli.Option.Builder builder32 = builder30.longOpt("hi!");
        org.apache.commons.cli.Option option33 = builder32.get();
        int int34 = option33.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup35 = new org.apache.commons.cli.OptionGroup();
        optionGroup35.setRequired(false);
        java.lang.String str38 = optionGroup35.getSelected();
        boolean boolean39 = optionGroup35.isRequired();
        boolean boolean40 = optionGroup35.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection41 = optionGroup35.getOptions();
        java.util.Collection<java.lang.String> strCollection42 = optionGroup35.getNames();
        boolean boolean43 = option33.equals((java.lang.Object) strCollection42);
        option33.clearValues();
        int int45 = option33.getArgs();
        optionGroup0.setSelected(option33);
        java.lang.String str47 = optionGroup0.getSelected();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(option16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(optionGroup22);
        org.junit.Assert.assertNotNull(optionGroup23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(option33);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + (-1) + "'", int34 == (-1));
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(optionCollection41);
        org.junit.Assert.assertNotNull(strCollection42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + (-1) + "'", int45 == (-1));
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "hi!" + "'", str47, "hi!");
    }

    @Test
    public void test1070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1070");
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
        java.lang.String str15 = option12.getValue("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.util.List<java.lang.String> strList16 = option12.getValuesList();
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
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str15, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(strList16);
    }

    @Test
    public void test1071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1071");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = option9.addValue("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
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
    }

    @Test
    public void test1072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1072");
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
        int int24 = option14.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup25 = new org.apache.commons.cli.OptionGroup();
        optionGroup25.setRequired(false);
        optionGroup25.setRequired(false);
        java.lang.String str30 = optionGroup25.getSelected();
        java.lang.String str31 = optionGroup25.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection32 = optionGroup25.getOptions();
        boolean boolean33 = optionGroup25.isSelected();
        boolean boolean34 = option14.equals((java.lang.Object) boolean33);
        java.lang.String[] strArray35 = option14.getValues();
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
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNotNull(optionCollection32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNull(strArray35);
    }

    @Test
    public void test1073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1073");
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
        option9.setArgs((int) (short) 1);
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
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test1074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1074");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]", false, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1075");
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
        java.lang.String str31 = option9.getSince();
        option9.setArgName("[]");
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
        org.junit.Assert.assertNull(str31);
    }

    @Test
    public void test1076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1076");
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
        boolean boolean13 = option9.hasArgName();
        option9.setArgName("");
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
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test1077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1077");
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
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test1078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1078");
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
        java.lang.Object obj18 = option9.clone();
        java.lang.String str20 = option9.getValue((int) (short) 100);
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
        org.junit.Assert.assertNotNull(obj18);
        org.junit.Assert.assertEquals(obj18.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj18), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj18), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNull(str20);
    }

    @Test
    public void test1079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1079");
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
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.desc("[]");
        org.apache.commons.cli.Option.Builder builder16 = builder13.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder13.hasArgs();
        boolean boolean18 = option9.equals((java.lang.Object) builder13);
        org.apache.commons.cli.OptionGroup optionGroup19 = new org.apache.commons.cli.OptionGroup();
        optionGroup19.setRequired(false);
        boolean boolean22 = optionGroup19.isSelected();
        org.apache.commons.cli.Option.Builder builder23 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder25 = builder23.desc("[]");
        org.apache.commons.cli.Option.Builder builder26 = builder25.deprecated();
        org.apache.commons.cli.Option.Builder builder28 = builder25.argName("[]");
        org.apache.commons.cli.Option.Builder builder29 = builder25.required();
        org.apache.commons.cli.Option.Builder builder31 = builder29.longOpt("hi!");
        org.apache.commons.cli.Option option32 = builder31.get();
        org.apache.commons.cli.OptionGroup optionGroup33 = new org.apache.commons.cli.OptionGroup();
        boolean boolean34 = optionGroup33.isSelected();
        boolean boolean35 = optionGroup33.isSelected();
        boolean boolean36 = option32.equals((java.lang.Object) optionGroup33);
        java.lang.String str37 = option32.getDescription();
        optionGroup19.setSelected(option32);
        option32.setRequired(true);
        int int41 = option32.getId();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter42 = option32.getConverter();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter43 = option32.getConverter();
        boolean boolean44 = option32.acceptsArg();
        java.lang.String[] strArray45 = option32.getValues();
        boolean boolean46 = option32.isDeprecated();
        boolean boolean47 = option32.acceptsArg();
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) boolean47);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class java.lang.Class (java.lang.Boolean and java.lang.Class are in module java.base of loader 'bootstrap')");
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
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(option32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "[]" + "'", str37, "[]");
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 104 + "'", int41 == 104);
        org.junit.Assert.assertNotNull(wildcardConverter42);
        org.junit.Assert.assertNotNull(wildcardConverter43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNull(strArray45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
    }

    @Test
    public void test1080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1080");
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
        java.lang.String str14 = option9.getSince();
        option9.clearValues();
        option9.setDescription("Option 'null''hi!': Deprecated");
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
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test1081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1081");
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
        java.lang.String str18 = option9.getValue(104);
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
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test1082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1082");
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
        org.apache.commons.cli.Option.Builder builder13 = builder11.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder11.deprecated();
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
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test1083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1083");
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
        boolean boolean26 = optionGroup0.isRequired();
        java.lang.String str27 = optionGroup0.getSelected();
        java.lang.String str28 = optionGroup0.getSelected();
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
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "hi!" + "'", str27, "hi!");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "hi!" + "'", str28, "hi!");
    }

    @Test
    public void test1084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1084");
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
        boolean boolean15 = option9.hasArgs();
        java.lang.String str17 = option9.getValue("Option 'null''hi!': Deprecated");
        int int18 = option9.getArgs();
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str17, "Option 'null''hi!': Deprecated");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
    }

    @Test
    public void test1085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1085");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes28 = option9.getDeprecated();
        java.lang.String[] strArray29 = option9.getValues();
        option9.setOptionalArg(false);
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
        org.junit.Assert.assertNotNull(deprecatedAttributes28);
        org.junit.Assert.assertNull(strArray29);
    }

    @Test
    public void test1086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1086");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        optionGroup0.setRequired(true);
        boolean boolean9 = optionGroup0.isSelected();
        java.lang.String str10 = optionGroup0.getSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test1087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1087");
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
        boolean boolean14 = option9.hasOptionalArg();
        java.lang.String[] strArray15 = option9.getValues();
        option9.setRequired(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNull(strArray15);
    }

    @Test
    public void test1088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1088");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder2.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("Option 'null''': Deprecated");
        org.apache.commons.cli.Option.Builder builder13 = builder9.argName("Option 'null''': Deprecated");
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
    public void test1089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1089");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes28 = option9.getDeprecated();
        java.lang.String str29 = option9.getValue();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes28);
        org.junit.Assert.assertNull(str29);
    }

    @Test
    public void test1090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1090");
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
        boolean boolean30 = option9.acceptsArg();
        boolean boolean31 = option9.isValuesEmpty();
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
    public void test1091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1091");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("", false, "[ Option null  Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1092");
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
        org.apache.commons.cli.Converter<?, ?> wildcardConverter44 = option9.getConverter();
        java.lang.String[] strArray45 = option9.getValues();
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
        org.junit.Assert.assertNotNull(wildcardConverter44);
        org.junit.Assert.assertNull(strArray45);
    }

    @Test
    public void test1093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1093");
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
        java.lang.String str15 = option9.getKey();
        option9.setRequired(true);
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
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
    }

    @Test
    public void test1094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1094");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isSelected();
        java.lang.Class<?> wildcardClass2 = optionGroup0.getClass();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test1095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1095");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]", "[ Option null  Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ]", true, "[ Option null hi! Deprecated :: hi! :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1096");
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
        int int14 = option9.getId();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes15 = option9.getDeprecated();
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
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 104 + "'", int14 == 104);
        org.junit.Assert.assertNotNull(deprecatedAttributes15);
    }

    @Test
    public void test1097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1097");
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
        java.lang.Object obj18 = option9.clone();
        java.lang.String[] strArray19 = option9.getValues();
        org.apache.commons.cli.Option.Builder builder20 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder22 = builder20.desc("[]");
        org.apache.commons.cli.Option.Builder builder23 = builder22.deprecated();
        org.apache.commons.cli.Option.Builder builder25 = builder22.argName("[]");
        org.apache.commons.cli.Option.Builder builder26 = builder22.required();
        org.apache.commons.cli.Option.Builder builder28 = builder26.longOpt("hi!");
        org.apache.commons.cli.Option option29 = builder28.get();
        org.apache.commons.cli.OptionGroup optionGroup30 = new org.apache.commons.cli.OptionGroup();
        boolean boolean31 = optionGroup30.isSelected();
        boolean boolean32 = optionGroup30.isSelected();
        boolean boolean33 = option29.equals((java.lang.Object) optionGroup30);
        java.lang.String str34 = option29.getDescription();
        java.lang.String str36 = option29.getValue((int) 'a');
        option29.clearValues();
        option29.clearValues();
        java.lang.String str40 = option29.getValue((int) ' ');
        java.lang.String str41 = option29.getArgName();
        java.lang.String str42 = option29.getDescription();
        boolean boolean43 = option29.hasArgName();
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) option29);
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
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj18);
        org.junit.Assert.assertEquals(obj18.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj18), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj18), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNull(strArray19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(option29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "[]" + "'", str34, "[]");
        org.junit.Assert.assertNull(str36);
        org.junit.Assert.assertNull(str40);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "[]" + "'", str41, "[]");
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "[]" + "'", str42, "[]");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
    }

    @Test
    public void test1098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1098");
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
        java.lang.String str31 = option9.getOpt();
        java.lang.String str32 = option9.toDeprecatedString();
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
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str32, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test1099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1099");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        optionGroup0.setRequired(true);
        boolean boolean9 = optionGroup0.isSelected();
        boolean boolean10 = optionGroup0.isSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test1100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1100");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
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
    public void test1101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1101");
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
        boolean boolean14 = option9.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes15 = option9.getDeprecated();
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes15);
    }

    @Test
    public void test1102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1102");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        optionGroup0.setRequired(false);
        boolean boolean7 = optionGroup0.isRequired();
        java.lang.String str8 = optionGroup0.toString();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
    }

    @Test
    public void test1103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1103");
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
        option14.setRequired(false);
        java.lang.String str25 = option14.getValue();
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
        org.junit.Assert.assertNull(str25);
    }

    @Test
    public void test1104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1104");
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
        boolean boolean23 = option9.isDeprecated();
        boolean boolean24 = option9.isRequired();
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
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test1105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1105");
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
        java.lang.String str26 = option9.getValue((int) (short) 100);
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
        org.junit.Assert.assertNull(str26);
    }

    @Test
    public void test1106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1106");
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
        java.util.List<java.lang.String> strList17 = option9.getValuesList();
        option9.setRequired(false);
        option9.setLongOpt("[]");
        option9.setRequired(false);
        option9.setArgName("hi!");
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
        org.junit.Assert.assertNotNull(strList17);
    }

    @Test
    public void test1107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1107");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.lang.String str6 = optionGroup0.toString();
        boolean boolean7 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection8 = optionGroup0.getNames();
        java.lang.String str9 = optionGroup0.toString();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strCollection8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "[]" + "'", str9, "[]");
    }

    @Test
    public void test1108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1108");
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
        java.lang.String str23 = option9.getDescription();
        boolean boolean24 = option9.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes25 = option9.getDeprecated();
        char char26 = option9.getValueSeparator();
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
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes25);
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '\000' + "'", char26 == '\000');
    }

    @Test
    public void test1109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1109");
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
        java.lang.String str23 = option9.getDescription();
        boolean boolean24 = option9.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes25 = option9.getDeprecated();
        boolean boolean26 = option9.isDeprecated();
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
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
    }

    @Test
    public void test1110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1110");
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
        int int13 = option9.getArgs();
        java.lang.Object obj14 = option9.getType();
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
        org.junit.Assert.assertNotNull(obj14);
        org.junit.Assert.assertEquals(obj14.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj14), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj14), "class java.lang.String");
    }

    @Test
    public void test1111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1111");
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
        option9.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str17 = option9.getValue();
        java.lang.String str18 = option9.getLongOpt();
        java.lang.String str19 = option9.getOpt();
        java.lang.Class<?> wildcardClass20 = option9.getClass();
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
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertNotNull(wildcardClass20);
    }

    @Test
    public void test1112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1112");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        int int11 = option9.getId();
        boolean boolean12 = option9.hasValueSeparator();
        java.lang.Object obj13 = option9.getType();
        option9.setDescription("Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 104 + "'", int11 == 104);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(obj13);
        org.junit.Assert.assertEquals(obj13.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj13), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj13), "class java.lang.String");
    }

    @Test
    public void test1113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1113");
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
        option9.setArgName("Option 'null''': Deprecated");
        java.lang.String str19 = option9.toString();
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
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Option null hi! Deprecated :: hi! :: class java.lang.String ]" + "'", str19, "[ Option null hi! Deprecated :: hi! :: class java.lang.String ]");
    }

    @Test
    public void test1114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1114");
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
        java.lang.String str17 = option9.toString();
        boolean boolean18 = option9.hasArg();
        option9.setLongOpt("Option 'null''hi!': Deprecated");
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
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str17, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test1115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1115");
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
        java.util.List<java.lang.String> strList17 = option9.getValuesList();
        java.lang.String[] strArray18 = option9.getValues();
        boolean boolean19 = option9.isDeprecated();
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
        org.junit.Assert.assertNotNull(strList17);
        org.junit.Assert.assertNull(strArray18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test1116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1116");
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
        boolean boolean15 = option9.hasArgs();
        java.lang.String str16 = option9.getKey();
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
    }

    @Test
    public void test1117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1117");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        org.apache.commons.cli.Option option6 = null;
        optionGroup0.setSelected(option6);
        boolean boolean8 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection9 = optionGroup0.getNames();
        optionGroup0.setRequired(true);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(strCollection9);
    }

    @Test
    public void test1118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1118");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.argName("hi!");
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder11.argName("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder11.required();
        org.apache.commons.cli.Option.Builder builder17 = builder15.longOpt("hi!");
        org.apache.commons.cli.Option option18 = builder17.get();
        int int19 = option18.getArgs();
        java.lang.String str20 = option18.getArgName();
        java.util.List<java.lang.String> strList21 = option18.getValuesList();
        java.lang.String str22 = option18.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes23 = option18.getDeprecated();
        boolean boolean24 = option18.hasOptionalArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes25 = option18.getDeprecated();
        org.apache.commons.cli.Option.Builder builder26 = builder6.deprecated(deprecatedAttributes25);
        org.apache.commons.cli.Option.Builder builder27 = builder26.hasArgs();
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
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(option18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[]" + "'", str20, "[]");
        org.junit.Assert.assertNotNull(strList21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNotNull(deprecatedAttributes23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
    }

    @Test
    public void test1119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1119");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.desc("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder10 = builder8.since("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder11 = builder8.required();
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
    public void test1120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1120");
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
        option9.setArgs((int) '#');
        int int18 = option9.getId();
        option9.setDescription("[]");
        option9.setValueSeparator('4');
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
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 104 + "'", int18 == 104);
    }

    @Test
    public void test1121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1121");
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
        option13.setLongOpt("[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]");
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
    public void test1122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1122");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option.Builder builder10 = builder6.numberOfArgs((int) (short) 1);
        org.apache.commons.cli.Option.Builder builder11 = builder6.required();
        org.apache.commons.cli.Option.Builder builder13 = builder6.numberOfArgs((int) (byte) 10);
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
    public void test1123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1123");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes1 = null;
        org.apache.commons.cli.Option.Builder builder2 = builder0.deprecated(deprecatedAttributes1);
        org.apache.commons.cli.Option.Builder builder3 = builder2.required();
        org.apache.commons.cli.Option.Builder builder5 = builder2.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test1124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1124");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(false);
        org.apache.commons.cli.Option.Builder builder6 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder9.argName("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder9.required();
        org.apache.commons.cli.Option.Builder builder15 = builder13.longOpt("hi!");
        org.apache.commons.cli.Option option16 = builder15.get();
        int int17 = option16.getArgs();
        java.lang.String str18 = option16.getArgName();
        java.util.List<java.lang.String> strList19 = option16.getValuesList();
        java.lang.String str20 = option16.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes21 = option16.getDeprecated();
        boolean boolean22 = option16.hasOptionalArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes23 = option16.getDeprecated();
        org.apache.commons.cli.Option.Builder builder24 = builder2.deprecated(deprecatedAttributes23);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(option16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
        org.junit.Assert.assertNotNull(strList19);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNotNull(deprecatedAttributes21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes23);
        org.junit.Assert.assertNotNull(builder24);
    }

    @Test
    public void test1125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1125");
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
        java.lang.String str17 = option9.toString();
        boolean boolean18 = option9.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes19 = option9.getDeprecated();
        java.lang.String[] strArray20 = option9.getValues();
        java.lang.String str21 = option9.getOpt();
        int int22 = option9.getArgs();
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
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str17, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes19);
        org.junit.Assert.assertNull(strArray20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
    }

    @Test
    public void test1126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1126");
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
        java.lang.String str13 = option9.getSince();
        java.lang.Object obj14 = option9.getType();
        java.lang.String str15 = option9.getArgName();
        java.lang.Object obj16 = option9.clone();
        java.lang.Object obj17 = option9.clone();
        java.lang.String str18 = option9.getSince();
        java.lang.String str20 = option9.getValue("[ Option null hi! Deprecated :: hi! :: class java.lang.String ]");
        java.lang.String str21 = option9.getValue();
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
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(obj14);
        org.junit.Assert.assertEquals(obj14.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj14), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj14), "class java.lang.String");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[]" + "'", str15, "[]");
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[ Option null hi! Deprecated :: hi! :: class java.lang.String ]" + "'", str20, "[ Option null hi! Deprecated :: hi! :: class java.lang.String ]");
        org.junit.Assert.assertNull(str21);
    }

    @Test
    public void test1127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1127");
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
        java.lang.String str18 = option9.getValue("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
        java.lang.String str19 = option9.getArgName();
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
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]" + "'", str18, "[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[]" + "'", str19, "[]");
    }

    @Test
    public void test1128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1128");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.since("Option 'null''': Deprecated");
        org.apache.commons.cli.Option.Builder builder11 = builder9.required(true);
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test1129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1129");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder5.required();
        org.apache.commons.cli.Option.Builder builder11 = builder10.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test1130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1130");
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
        java.lang.String[] strArray13 = option9.getValues();
        boolean boolean14 = option9.requiresArg();
        option9.clearValues();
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
        org.junit.Assert.assertNull(strArray13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test1131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1131");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        boolean boolean6 = optionGroup0.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        boolean boolean8 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        java.lang.String str11 = optionGroup0.getSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test1132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1132");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder8.hasArg(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder12 = builder8.option("[ Option null  Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ]");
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
    }

    @Test
    public void test1133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1133");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("hi!", "[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1134");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.toString();
        org.apache.commons.cli.Option option7 = null;
        optionGroup0.setSelected(option7);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection10 = optionGroup0.getOptions();
        boolean boolean11 = optionGroup0.isSelected();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertNotNull(optionCollection10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test1135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1135");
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
        java.lang.String str14 = option9.getValue();
        java.lang.String str15 = option9.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str15, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test1136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1136");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder9.required();
        org.apache.commons.cli.Option option13 = builder12.get();
        java.lang.Object obj14 = option13.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(option13);
        org.junit.Assert.assertNotNull(obj14);
        org.junit.Assert.assertEquals(obj14.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj14), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj14), "class java.lang.String");
    }

    @Test
    public void test1137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1137");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getOpt();
        option9.setArgs(0);
        int int14 = option9.getArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test1138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1138");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder0.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
    }

    @Test
    public void test1139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1139");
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
        java.lang.String str24 = option9.toDeprecatedString();
        option9.setArgs((int) (byte) 1);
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
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str24, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test1140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1140");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option option3 = null;
        optionGroup0.setSelected(option3);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        boolean boolean6 = optionGroup0.isSelected();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1141");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("hi!");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes10 = null;
        org.apache.commons.cli.Option.Builder builder11 = builder9.deprecated(deprecatedAttributes10);
        org.apache.commons.cli.Option.Builder builder13 = builder9.longOpt("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option option14 = builder9.get();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
    }

    @Test
    public void test1142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1142");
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
        java.lang.String str34 = option9.getSince();
        java.lang.String str36 = option9.getValue((int) (short) 0);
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
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNull(str36);
    }

    @Test
    public void test1143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1143");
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
        boolean boolean24 = option9.requiresArg();
        int int25 = option9.getArgs();
        java.lang.String str27 = option9.getValue("[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]");
        char char28 = option9.getValueSeparator();
        option9.setRequired(true);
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
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]" + "'", str27, "[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '\000' + "'", char28 == '\000');
    }

    @Test
    public void test1144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1144");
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
        org.apache.commons.cli.Converter<?, ?> wildcardConverter24 = option9.getConverter();
        java.lang.String str25 = option9.toString();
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
        org.junit.Assert.assertNotNull(wildcardConverter24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[ Option null  Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ]" + "'", str25, "[ Option null  Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ]");
    }

    @Test
    public void test1145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1145");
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
        boolean boolean14 = option9.hasArg();
        boolean boolean15 = option9.acceptsArg();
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test1146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1146");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        boolean boolean5 = optionGroup0.isSelected();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1147");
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
        boolean boolean14 = option9.hasArgName();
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test1148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1148");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("[]");
        option9.setLongOpt("[--hi! []]");
        int int15 = option9.getId();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 91 + "'", int15 == 91);
    }

    @Test
    public void test1149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1149");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        java.lang.String str5 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        java.lang.String str7 = optionGroup0.getSelected();
        optionGroup0.setRequired(true);
        java.lang.String str10 = optionGroup0.toString();
        optionGroup0.setRequired(true);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(strCollection6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "[]" + "'", str10, "[]");
    }

    @Test
    public void test1150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1150");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes23 = option9.getDeprecated();
        java.lang.String str24 = option9.toDeprecatedString();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str24, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test1151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1151");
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
        option9.setArgs((int) '#');
        int int18 = option9.getId();
        java.lang.String str19 = option9.getArgName();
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
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 104 + "'", int18 == 104);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[]" + "'", str19, "[]");
    }

    @Test
    public void test1152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1152");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toDeprecatedString();
        java.lang.String str14 = option9.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str13, "Option 'null''hi!': Deprecated");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
    }

    @Test
    public void test1153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1153");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasValueSeparator();
        boolean boolean12 = option9.isRequired();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test1154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1154");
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
        java.lang.Object obj14 = option9.getType();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertNotNull(obj13);
        org.junit.Assert.assertEquals(obj13.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj13), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj13), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj14);
        org.junit.Assert.assertEquals(obj14.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj14), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj14), "class java.lang.String");
    }

    @Test
    public void test1155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1155");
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
        java.lang.String str24 = option9.getArgName();
        option9.setArgs((int) '=');
        boolean boolean27 = option9.requiresArg();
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
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[]" + "'", str24, "[]");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
    }

    @Test
    public void test1156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1156");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]", "[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1157");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isSelected();
        boolean boolean7 = optionGroup0.isSelected();
        optionGroup0.setRequired(true);
        java.util.Collection<java.lang.String> strCollection10 = optionGroup0.getNames();
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strCollection10);
    }

    @Test
    public void test1158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1158");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.lang.String str6 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        optionGroup0.setRequired(true);
        java.util.Collection<java.lang.String> strCollection10 = optionGroup0.getNames();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertNotNull(strCollection10);
    }

    @Test
    public void test1159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1159");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder12 = builder10.desc("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder15 = builder12.required(false);
        org.apache.commons.cli.Option.Builder builder17 = builder12.hasArg(false);
        org.apache.commons.cli.Option.Builder builder19 = builder17.since("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder20 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder22 = builder20.desc("[]");
        org.apache.commons.cli.Option.Builder builder23 = builder22.deprecated();
        org.apache.commons.cli.Option.Builder builder25 = builder22.argName("[]");
        org.apache.commons.cli.Option.Builder builder26 = builder22.required();
        org.apache.commons.cli.Option.Builder builder28 = builder26.longOpt("hi!");
        org.apache.commons.cli.Option option29 = builder28.get();
        int int30 = option29.getArgs();
        java.lang.String str31 = option29.getArgName();
        option29.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder34 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder36 = builder34.desc("[]");
        org.apache.commons.cli.Option.Builder builder37 = builder36.deprecated();
        org.apache.commons.cli.Option.Builder builder39 = builder36.argName("[]");
        org.apache.commons.cli.Option.Builder builder40 = builder36.required();
        org.apache.commons.cli.Option.Builder builder42 = builder40.longOpt("hi!");
        org.apache.commons.cli.Option option43 = builder42.get();
        int int44 = option43.getArgs();
        java.lang.String[] strArray45 = option43.getValues();
        boolean boolean46 = option29.equals((java.lang.Object) strArray45);
        java.util.List<java.lang.String> strList47 = option29.getValuesList();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes48 = option29.getDeprecated();
        org.apache.commons.cli.Option.Builder builder49 = builder17.deprecated(deprecatedAttributes48);
        org.apache.commons.cli.Option.Builder builder50 = builder9.deprecated(deprecatedAttributes48);
        org.apache.commons.cli.Option.Builder builder51 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder52 = builder9.hasArg();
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
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(option29);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "[]" + "'", str31, "[]");
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(option43);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + (-1) + "'", int44 == (-1));
        org.junit.Assert.assertNull(strArray45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(strList47);
        org.junit.Assert.assertNotNull(deprecatedAttributes48);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertNotNull(builder52);
    }

    @Test
    public void test1160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1160");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder9.hasArg(false);
        org.apache.commons.cli.Option.Builder builder14 = builder13.required();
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
    public void test1161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1161");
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
        java.lang.String str16 = option9.getOpt();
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
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test1162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1162");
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
        org.apache.commons.cli.Option.Builder builder17 = builder11.argName("Option 'null''hi!': Deprecated");
        org.apache.commons.cli.Option.Builder builder18 = builder17.valueSeparator();
        org.apache.commons.cli.Option.Builder builder20 = builder17.required(false);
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
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
    }

    @Test
    public void test1163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1163");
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
        java.lang.Object obj21 = option9.clone();
        boolean boolean22 = option9.hasArgs();
        option9.setLongOpt("[--hi! []]");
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
        org.junit.Assert.assertNotNull(obj21);
        org.junit.Assert.assertEquals(obj21.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj21), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj21), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test1164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1164");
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
        option9.setArgName("Option 'null''hi!': Deprecated");
        option9.setRequired(true);
        java.lang.String str18 = option9.getDescription();
        boolean boolean19 = option9.requiresArg();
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
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test1165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1165");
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
        option9.setArgs((int) '#');
        boolean boolean18 = option9.hasArgName();
        java.lang.String str19 = option9.getSince();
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test1166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1166");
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
        boolean boolean21 = option14.hasArg();
        boolean boolean22 = option14.hasValueSeparator();
        java.lang.String str23 = option14.getDescription();
        boolean boolean24 = option14.isRequired();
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test1167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1167");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes1 = null;
        org.apache.commons.cli.Option.Builder builder2 = builder0.deprecated(deprecatedAttributes1);
        org.apache.commons.cli.Option.Builder builder3 = builder2.required();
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
    public void test1168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1168");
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
        option14.setRequired(false);
        java.lang.String str25 = option14.getOpt();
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
        org.junit.Assert.assertNull(str25);
    }

    @Test
    public void test1169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1169");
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
        boolean boolean16 = option9.isDeprecated();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test1170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1170");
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
        org.apache.commons.cli.Option.Builder builder18 = builder17.required();
        org.apache.commons.cli.Option.Builder builder20 = builder17.optionalArg(false);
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
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
    }

    @Test
    public void test1171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1171");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs((int) (short) 0);
        org.apache.commons.cli.OptionGroup optionGroup12 = new org.apache.commons.cli.OptionGroup();
        optionGroup12.setRequired(false);
        optionGroup12.setRequired(true);
        org.apache.commons.cli.Option.Builder builder17 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder19 = builder17.desc("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder19.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder19.argName("[]");
        org.apache.commons.cli.Option.Builder builder23 = builder19.required();
        org.apache.commons.cli.Option.Builder builder25 = builder23.longOpt("hi!");
        org.apache.commons.cli.Option option26 = builder25.get();
        int int27 = option26.getArgs();
        java.lang.String str28 = option26.getArgName();
        java.util.List<java.lang.String> strList29 = option26.getValuesList();
        java.lang.String str30 = option26.getValue();
        boolean boolean31 = option26.requiresArg();
        optionGroup12.setSelected(option26);
        boolean boolean33 = option26.isRequired();
        java.util.List<java.lang.String> strList34 = option26.getValuesList();
        java.lang.String str35 = option26.getLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes36 = option26.getDeprecated();
        org.apache.commons.cli.Option.Builder builder37 = builder11.deprecated(deprecatedAttributes36);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(option26);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + (-1) + "'", int27 == (-1));
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "[]" + "'", str28, "[]");
        org.junit.Assert.assertNotNull(strList29);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(strList34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "hi!" + "'", str35, "hi!");
        org.junit.Assert.assertNotNull(deprecatedAttributes36);
        org.junit.Assert.assertNotNull(builder37);
    }

    @Test
    public void test1172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1172");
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
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.longOpt("");
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArgs();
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
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
    }

    @Test
    public void test1173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1173");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        java.lang.String str6 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection8 = optionGroup0.getNames();
        boolean boolean9 = optionGroup0.isSelected();
        boolean boolean10 = optionGroup0.isSelected();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertNotNull(strCollection8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test1174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1174");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.toString();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[]" + "'", str5, "[]");
    }

    @Test
    public void test1175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1175");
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
        boolean boolean13 = option9.hasArgName();
        option9.setDescription("Option 'null''': Deprecated");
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
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test1176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1176");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder11 = builder9.required(false);
        org.apache.commons.cli.Option.Builder builder13 = builder9.valueSeparator(' ');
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes28 = option23.getDeprecated();
        org.apache.commons.cli.Option.Builder builder29 = builder9.deprecated(deprecatedAttributes28);
        org.apache.commons.cli.Option.Builder builder31 = builder9.desc("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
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
        org.junit.Assert.assertNotNull(deprecatedAttributes28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
    }

    @Test
    public void test1177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1177");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes1 = null;
        org.apache.commons.cli.Option.Builder builder2 = builder0.deprecated(deprecatedAttributes1);
        org.apache.commons.cli.Option.Builder builder3 = builder2.required();
        org.apache.commons.cli.Option.Builder builder5 = builder3.desc("Option 'null''hi!': Deprecated");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder5.desc("[--hi! []]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test1178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1178");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder3.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder7 = builder5.valueSeparator('4');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test1179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1179");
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
        option13.setArgs(1);
        int int27 = option13.getArgs();
        java.lang.String str28 = option13.toDeprecatedString();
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
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 1 + "'", int27 == 1);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str28, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test1180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1180");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.argName("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder11.numberOfArgs(0);
        org.apache.commons.cli.Option.Builder builder16 = builder11.valueSeparator('a');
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
    public void test1181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1181");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        optionGroup0.setRequired(true);
        boolean boolean7 = optionGroup0.isSelected();
        boolean boolean8 = optionGroup0.isRequired();
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test1182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1182");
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
        boolean boolean23 = option9.hasLongOpt();
        boolean boolean24 = option9.isDeprecated();
        java.lang.Object obj25 = option9.clone();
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
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(obj25);
        org.junit.Assert.assertEquals(obj25.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj25), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj25), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test1183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1183");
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
        boolean boolean13 = option9.hasArg();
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
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str14, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test1184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1184");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.lang.String str5 = optionGroup0.toString();
        boolean boolean6 = optionGroup0.isSelected();
        boolean boolean7 = optionGroup0.isRequired();
        boolean boolean8 = optionGroup0.isSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[]" + "'", str5, "[]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test1185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1185");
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
        java.lang.String str17 = option9.toString();
        boolean boolean18 = option9.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes19 = option9.getDeprecated();
        java.lang.String[] strArray20 = option9.getValues();
        option9.setDescription("hi!");
        option9.clearValues();
        option9.setDescription("[--hi! []]");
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
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str17, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes19);
        org.junit.Assert.assertNull(strArray20);
    }

    @Test
    public void test1186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1186");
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
        option9.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        int int17 = option9.getArgs();
        java.lang.String str19 = option9.getValue((int) (short) 100);
        char char20 = option9.getValueSeparator();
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
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '\000' + "'", char20 == '\000');
    }

    @Test
    public void test1187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1187");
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
        char char17 = option9.getValueSeparator();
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
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '\000' + "'", char17 == '\000');
    }

    @Test
    public void test1188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1188");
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
        option9.clearValues();
        java.lang.String[] strArray23 = option9.getValues();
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
        org.junit.Assert.assertNull(strArray23);
    }

    @Test
    public void test1189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1189");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        optionGroup0.setRequired(false);
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test1190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1190");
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
        int int14 = option9.getId();
        option9.setDescription("Option 'null''hi!': Deprecated");
        boolean boolean17 = option9.hasValueSeparator();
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
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 104 + "'", int14 == 104);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 104 + "'", int18 == 104);
    }

    @Test
    public void test1191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1191");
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
        boolean boolean16 = option9.hasArgName();
        option9.setArgName("Option 'null''hi!': Deprecated");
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test1192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1192");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]", "[ Option null hi! Deprecated :: [] :: class java.lang.String ]", false, "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1193");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("");
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArg(true);
        org.apache.commons.cli.Option option12 = builder11.get();
        int int13 = option12.getArgs();
        java.lang.String str14 = option12.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(option12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 1 + "'", int13 == 1);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test1194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1194");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArg();
        org.apache.commons.cli.Option.Builder builder12 = builder10.valueSeparator('\000');
        org.apache.commons.cli.Option.Builder builder14 = builder12.numberOfArgs((int) '=');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test1195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1195");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder9 = builder5.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test1196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1196");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder4 = builder0.desc("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = null;
        org.apache.commons.cli.Option.Builder builder6 = builder4.deprecated(deprecatedAttributes5);
        org.apache.commons.cli.Option.Builder builder8 = builder4.desc("Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test1197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1197");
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
        java.lang.String str14 = option9.getValue();
        boolean boolean15 = option9.isDeprecated();
        boolean boolean16 = option9.isDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test1198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1198");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        option9.setValueSeparator(' ');
        boolean boolean13 = option9.isRequired();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test1199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1199");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        optionGroup0.setRequired(false);
        boolean boolean9 = optionGroup0.isSelected();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test1200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1200");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        optionGroup0.setRequired(true);
        boolean boolean7 = optionGroup0.isSelected();
        java.lang.String str8 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection9 = optionGroup0.getNames();
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(strCollection9);
    }

    @Test
    public void test1201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1201");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder7 = builder6.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test1202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1202");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes16 = option9.getDeprecated();
        option9.setValueSeparator('#');
        int int19 = option9.getId();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes16);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 104 + "'", int19 == 104);
    }

    @Test
    public void test1203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1203");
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
        java.lang.String str16 = option9.getArgName();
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
    }

    @Test
    public void test1204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1204");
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
        java.lang.String str30 = option9.getKey();
        java.lang.String str31 = option9.getKey();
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
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "hi!" + "'", str30, "hi!");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi!" + "'", str31, "hi!");
    }

    @Test
    public void test1205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1205");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        boolean boolean7 = optionGroup0.isSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1206");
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
        java.lang.String str22 = option14.getKey();
        int int23 = option14.getArgs();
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
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
    }

    @Test
    public void test1207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1207");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes23 = option9.getDeprecated();
        java.lang.String str24 = option9.toString();
        option9.setRequired(true);
        boolean boolean27 = option9.hasArg();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str24, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test1208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1208");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes16 = option9.getDeprecated();
        boolean boolean17 = option9.isValuesEmpty();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test1209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1209");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder7.valueSeparator('4');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test1210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1210");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("Option 'null''hi!': Deprecated", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''hi!': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1211");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder11 = builder5.valueSeparator();
        org.apache.commons.cli.Option.Builder builder12 = builder5.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option13 = builder12.build();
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
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test1212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1212");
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
        boolean boolean15 = option9.hasValueSeparator();
        boolean boolean16 = option9.hasLongOpt();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[]" + "'", str17, "[]");
    }

    @Test
    public void test1213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1213");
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
        java.util.List<java.lang.String> strList23 = option9.getValuesList();
        java.lang.String str24 = option9.getOpt();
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
        org.junit.Assert.assertNotNull(strList23);
        org.junit.Assert.assertNull(str24);
    }

    @Test
    public void test1214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1214");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder2.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder11 = builder9.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder13 = builder9.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder14 = builder13.valueSeparator();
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
    public void test1215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1215");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder9 = builder5.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test1216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1216");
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
        java.lang.String str14 = option9.getDescription();
        java.lang.String[] strArray15 = option9.getValues();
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
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(strArray15);
    }

    @Test
    public void test1217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1217");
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
        boolean boolean20 = option9.hasArgName();
        option9.setArgName("[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]");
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test1218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1218");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: hi! :: class java.lang.String ]", true, "[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1219");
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
        java.lang.String[] strArray22 = option14.getValues();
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
        org.junit.Assert.assertNull(strArray22);
    }

    @Test
    public void test1220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1220");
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
        org.apache.commons.cli.Option.Builder builder16 = builder14.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder18 = builder14.numberOfArgs(0);
        org.apache.commons.cli.Option.Builder builder20 = builder14.required(false);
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
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
    }

    @Test
    public void test1221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1221");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("");
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArg(true);
        org.apache.commons.cli.Option option12 = builder11.get();
        org.apache.commons.cli.Option.Builder builder14 = builder11.since("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(option12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test1222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1222");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder6.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder10 = builder8.desc("hi!");
        org.apache.commons.cli.Option.Builder builder12 = builder8.valueSeparator('\000');
        org.apache.commons.cli.Option.Builder builder14 = builder12.since("[ Option null  Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ]");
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
    public void test1223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1223");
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
        option9.setArgName("hi!");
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
    }

    @Test
    public void test1224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1224");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        java.lang.Class<?> wildcardClass6 = builder4.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1225");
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
        option9.setLongOpt("[ Option null hi! Deprecated :: hi! :: class java.lang.String ]");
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
    public void test1226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1226");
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
        char char28 = option9.getValueSeparator();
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
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '#' + "'", char28 == '#');
    }

    @Test
    public void test1227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1227");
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
        java.lang.String str15 = option9.toString();
        option9.setRequired(true);
        java.lang.String str18 = option9.getArgName();
        int int19 = option9.getId();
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
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str15, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 104 + "'", int19 == 104);
    }

    @Test
    public void test1228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1228");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.toString();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection8 = optionGroup0.getNames();
        boolean boolean9 = optionGroup0.isSelected();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertNotNull(strCollection8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test1229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1229");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder5.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder12 = builder5.desc("hi!");
        org.apache.commons.cli.Option.Builder builder14 = builder5.desc("Option 'null''hi!': Deprecated");
        org.apache.commons.cli.Option.Builder builder15 = builder5.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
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
    public void test1230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1230");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder5.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder9 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder5.argName("hi!");
        org.apache.commons.cli.Option.Builder builder13 = builder5.since("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder15 = builder13.since("");
        org.apache.commons.cli.Option.Builder builder16 = builder13.hasArgs();
        org.apache.commons.cli.Option.Builder builder17 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = builder17.required(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
    }

    @Test
    public void test1231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1231");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasValueSeparator();
        int int12 = option9.getArgs();
        java.lang.String str13 = option9.getLongOpt();
        java.lang.String str14 = option9.getOpt();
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
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test1232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1232");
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
        java.lang.String[] strArray13 = option9.getValues();
        boolean boolean14 = option9.hasLongOpt();
        java.lang.String str15 = option9.getDescription();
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
        org.junit.Assert.assertNull(strArray13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[]" + "'", str15, "[]");
    }

    @Test
    public void test1233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1233");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        int int11 = option9.getId();
        boolean boolean12 = option9.hasValueSeparator();
        option9.setValueSeparator('a');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes15 = option9.getDeprecated();
        option9.setDescription("[ Option null hi! Deprecated :: hi! :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 104 + "'", int11 == 104);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes15);
    }

    @Test
    public void test1234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1234");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]", "[--hi! []]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1235");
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
        java.lang.String str41 = option19.getValue("[]");
        option19.setOptionalArg(true);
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
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "[]" + "'", str41, "[]");
    }

    @Test
    public void test1236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1236");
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(obj21);
        org.junit.Assert.assertEquals(obj21.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj21), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj21), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
    }

    @Test
    public void test1237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1237");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1238");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder5.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder9 = builder5.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder11 = builder5.option("hi!");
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
    public void test1239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1239");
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
        java.lang.String str21 = option9.toString();
        java.lang.String str22 = option9.getDescription();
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str21, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[]" + "'", str22, "[]");
    }

    @Test
    public void test1240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1240");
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
        int int24 = option14.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup25 = new org.apache.commons.cli.OptionGroup();
        optionGroup25.setRequired(false);
        optionGroup25.setRequired(false);
        java.lang.String str30 = optionGroup25.getSelected();
        java.lang.String str31 = optionGroup25.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection32 = optionGroup25.getOptions();
        boolean boolean33 = optionGroup25.isSelected();
        boolean boolean34 = option14.equals((java.lang.Object) boolean33);
        boolean boolean35 = option14.hasLongOpt();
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
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNotNull(optionCollection32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
    }

    @Test
    public void test1241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1241");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isSelected();
        boolean boolean7 = optionGroup0.isSelected();
        java.lang.String str8 = optionGroup0.toString();
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
    }

    @Test
    public void test1242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1242");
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
        java.lang.String[] strArray13 = option9.getValues();
        boolean boolean14 = option9.requiresArg();
        java.lang.String str15 = option9.getValue();
        java.lang.String[] strArray16 = option9.getValues();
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
        org.junit.Assert.assertNull(strArray13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(strArray16);
    }

    @Test
    public void test1243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1243");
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
        java.lang.String str21 = option9.getLongOpt();
        option9.setArgName("Option 'null''hi!': Deprecated");
        java.lang.String str25 = option9.getValue("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str25, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test1244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1244");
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
        org.apache.commons.cli.Option.Builder builder24 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder26 = builder24.desc("[]");
        org.apache.commons.cli.Option.Builder builder27 = builder26.deprecated();
        org.apache.commons.cli.Option.Builder builder29 = builder26.argName("[]");
        org.apache.commons.cli.Option.Builder builder30 = builder26.required();
        org.apache.commons.cli.Option.Builder builder32 = builder30.longOpt("hi!");
        org.apache.commons.cli.Option option33 = builder32.get();
        int int34 = option33.getArgs();
        java.lang.String str35 = option33.getArgName();
        option33.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes38 = option33.getDeprecated();
        option33.setLongOpt("");
        option33.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        option33.setDescription("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str45 = option33.getKey();
        option33.setRequired(false);
        java.lang.String str48 = option33.toString();
        option33.setLongOpt("hi!");
        // The following exception was thrown during execution in test generation
        try {
            option14.setType((java.lang.Object) option33);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option cannot be cast to class java.lang.Class (org.apache.commons.cli.Option is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(option33);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + (-1) + "'", int34 == (-1));
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "[]" + "'", str35, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes38);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "" + "'", str45, "");
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "[ Option null  Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ]" + "'", str48, "[ Option null  Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ]");
    }

    @Test
    public void test1245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1245");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]", "[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1246");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder9.valueSeparator('=');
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
    public void test1247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1247");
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
        option9.setRequired(true);
        java.lang.String str24 = option9.getKey();
        option9.setLongOpt("[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]");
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
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "hi!" + "'", str24, "hi!");
    }

    @Test
    public void test1248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1248");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder8 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder8.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder10.since("");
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
    public void test1249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1249");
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
        boolean boolean16 = option9.isDeprecated();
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
    }

    @Test
    public void test1250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1250");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.argName("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option.Builder builder14 = builder11.numberOfArgs(0);
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("hi!");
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
    public void test1251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1251");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("");
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder12 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder14 = builder12.numberOfArgs(1);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test1252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1252");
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
        java.lang.String str33 = option18.getLongOpt();
        boolean boolean34 = option18.hasOptionalArg();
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "hi!" + "'", str33, "hi!");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }

    @Test
    public void test1253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1253");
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
        java.lang.String[] strArray17 = option9.getValues();
        java.lang.String str18 = option9.toDeprecatedString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean20 = option9.addValue("Option 'null''': Deprecated");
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
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(strArray17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str18, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test1254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1254");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(strCollection6);
    }

    @Test
    public void test1255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1255");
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
        org.apache.commons.cli.Option.Builder builder16 = builder14.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder18 = builder16.hasArg(true);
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
        org.junit.Assert.assertNotNull(builder18);
    }

    @Test
    public void test1256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1256");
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
        boolean boolean19 = option9.isRequired();
        java.lang.String str20 = option9.getArgName();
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
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertNull(strArray18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[]" + "'", str20, "[]");
    }

    @Test
    public void test1257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1257");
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
        int int19 = option9.getId();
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
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 104 + "'", int19 == 104);
    }

    @Test
    public void test1258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1258");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes21 = option14.getDeprecated();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes21);
    }

    @Test
    public void test1259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1259");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.toString();
        boolean boolean7 = optionGroup0.isSelected();
        java.lang.String str8 = optionGroup0.toString();
        optionGroup0.setRequired(false);
        java.util.Collection<java.lang.String> strCollection11 = optionGroup0.getNames();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
        org.junit.Assert.assertNotNull(strCollection11);
    }

    @Test
    public void test1260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1260");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        org.apache.commons.cli.Option option6 = null;
        optionGroup0.setSelected(option6);
        org.apache.commons.cli.Option option8 = null;
        optionGroup0.setSelected(option8);
        boolean boolean10 = optionGroup0.isRequired();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test1261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1261");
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
        option13.setDescription("[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]");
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
    }

    @Test
    public void test1262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1262");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.since("Option 'null''': Deprecated");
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
    public void test1263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1263");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(optionCollection7);
    }

    @Test
    public void test1264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1264");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.toString();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        boolean boolean8 = optionGroup0.isSelected();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test1265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1265");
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
        int int14 = option9.getId();
        option9.setDescription("Option 'null''hi!': Deprecated");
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
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 104 + "'", int14 == 104);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[]" + "'", str17, "[]");
    }

    @Test
    public void test1266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1266");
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
        java.lang.String str23 = option9.getDescription();
        boolean boolean24 = option9.requiresArg();
        char char25 = option9.getValueSeparator();
        java.lang.String str26 = option9.getSince();
        int int27 = option9.getArgs();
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
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + char25 + "' != '" + '\000' + "'", char25 == '\000');
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + (-1) + "'", int27 == (-1));
    }

    @Test
    public void test1267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1267");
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
        option9.setDescription("");
        option9.setRequired(false);
        java.lang.String[] strArray35 = option9.getValues();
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
        org.junit.Assert.assertNull(strArray35);
    }

    @Test
    public void test1268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1268");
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
        boolean boolean17 = option9.hasArg();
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test1269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1269");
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
        boolean boolean19 = option9.isRequired();
        boolean boolean20 = option9.hasArgs();
        java.lang.String str22 = option9.getValue("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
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
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str22, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test1270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest2.test1270");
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
        java.lang.String str33 = option9.getLongOpt();
        java.lang.Object obj34 = option9.getType();
        java.lang.String str36 = option9.getValue((int) (byte) 10);
        boolean boolean37 = option9.hasArgName();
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "hi!" + "'", str33, "hi!");
        org.junit.Assert.assertNotNull(obj34);
        org.junit.Assert.assertEquals(obj34.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj34), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj34), "class java.lang.String");
        org.junit.Assert.assertNull(str36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
    }
}

