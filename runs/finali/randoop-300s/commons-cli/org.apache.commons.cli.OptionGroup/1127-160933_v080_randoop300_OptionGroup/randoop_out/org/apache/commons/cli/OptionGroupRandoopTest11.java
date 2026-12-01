package org.apache.commons.cli;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class OptionGroupRandoopTest11 {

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
    public void test5501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5501");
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
        boolean boolean14 = option9.isRequired();
        int int15 = option9.getId();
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 104 + "'", int15 == 104);
    }

    @Test
    public void test5502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5502");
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
        boolean boolean22 = option9.isValuesEmpty();
        int int23 = option9.getArgs();
        option9.setOptionalArg(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes26 = option9.getDeprecated();
        option9.setValueSeparator(' ');
        java.lang.String str30 = option9.getValue((-1));
        boolean boolean31 = option9.hasArg();
        boolean boolean32 = option9.isDeprecated();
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertNotNull(deprecatedAttributes26);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test5503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5503");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder0.hasArg();
        org.apache.commons.cli.Option.Builder builder5 = builder3.hasArg(true);
        org.apache.commons.cli.Option.Builder builder6 = builder3.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test5504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5504");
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
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[]" + "'", str17, "[]");
    }

    @Test
    public void test5505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5505");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        java.lang.String str8 = optionGroup0.toString();
        optionGroup0.setRequired(true);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection11 = optionGroup0.getOptions();
        boolean boolean12 = optionGroup0.isRequired();
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.desc("[]");
        org.apache.commons.cli.Option.Builder builder16 = builder15.deprecated();
        org.apache.commons.cli.Option.Builder builder18 = builder15.argName("[]");
        org.apache.commons.cli.Option.Builder builder19 = builder15.required();
        org.apache.commons.cli.Option.Builder builder21 = builder19.longOpt("hi!");
        org.apache.commons.cli.Option option22 = builder21.get();
        int int23 = option22.getArgs();
        java.lang.String str24 = option22.getArgName();
        option22.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder27 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder29 = builder27.desc("[]");
        org.apache.commons.cli.Option.Builder builder30 = builder29.deprecated();
        org.apache.commons.cli.Option.Builder builder32 = builder29.argName("[]");
        org.apache.commons.cli.Option.Builder builder33 = builder29.required();
        org.apache.commons.cli.Option.Builder builder35 = builder33.longOpt("hi!");
        org.apache.commons.cli.Option option36 = builder35.get();
        int int37 = option36.getArgs();
        java.lang.String[] strArray38 = option36.getValues();
        boolean boolean39 = option22.equals((java.lang.Object) strArray38);
        java.lang.String str40 = option22.toString();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes41 = option22.getDeprecated();
        org.apache.commons.cli.OptionGroup optionGroup42 = optionGroup0.addOption(option22);
        option22.setArgs(10);
        boolean boolean45 = option22.hasArg();
        char char46 = option22.getValueSeparator();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
        org.junit.Assert.assertNotNull(optionCollection11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(option22);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[]" + "'", str24, "[]");
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(option36);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + (-1) + "'", int37 == (-1));
        org.junit.Assert.assertNull(strArray38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str40, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(deprecatedAttributes41);
        org.junit.Assert.assertNotNull(optionGroup42);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + char46 + "' != '" + '#' + "'", char46 == '#');
    }

    @Test
    public void test5506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5506");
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
        java.lang.String str20 = option9.getKey();
        org.apache.commons.cli.Option.Builder builder21 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder23 = builder21.desc("[]");
        boolean boolean24 = option9.equals((java.lang.Object) builder23);
        option9.setOptionalArg(false);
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
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test5507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5507");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option option3 = null;
        optionGroup0.setSelected(option3);
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        java.lang.String str6 = optionGroup0.getSelected();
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
        org.apache.commons.cli.Converter<?, ?> wildcardConverter23 = option16.getConverter();
        java.lang.String str24 = option16.toString();
        boolean boolean25 = option16.isValuesEmpty();
        boolean boolean26 = option16.hasArgName();
        option16.setValueSeparator('#');
        java.lang.String str29 = option16.getValue();
        optionGroup0.setSelected(option16);
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertNull(str6);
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
        org.junit.Assert.assertNotNull(wildcardConverter23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str24, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNull(str29);
    }

    @Test
    public void test5508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5508");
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
        java.lang.String str13 = option9.getOpt();
        java.lang.String str15 = option9.getValue((int) (byte) -1);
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
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test5509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5509");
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
        java.lang.String str21 = option9.getOpt();
        java.lang.String str22 = option9.getSince();
        java.lang.String str24 = option9.getValue("[-- []]");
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
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[-- []]" + "'", str24, "[-- []]");
    }

    @Test
    public void test5510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5510");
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
        boolean boolean19 = option9.isRequired();
        option9.clearValues();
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
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test5511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5511");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "Option 'null''[]': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5512");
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
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder18.desc("[]");
        org.apache.commons.cli.Option.Builder builder21 = builder20.deprecated();
        org.apache.commons.cli.Option.Builder builder23 = builder20.argName("[]");
        org.apache.commons.cli.Option.Builder builder24 = builder20.required();
        org.apache.commons.cli.Option.Builder builder26 = builder24.longOpt("hi!");
        org.apache.commons.cli.Option option27 = builder26.get();
        boolean boolean28 = option27.acceptsArg();
        java.lang.String str30 = option27.getValue("");
        java.lang.String str31 = option27.toString();
        option27.setRequired(true);
        java.lang.String str34 = option27.getOpt();
        boolean boolean35 = option27.hasArgName();
        java.lang.Object obj36 = option27.getType();
        boolean boolean37 = option9.equals(obj36);
        boolean boolean38 = option9.isValuesEmpty();
        option9.setLongOpt("[ Option null hi! Deprecated ::  :: class java.lang.String ]");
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
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(option27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "" + "'", str30, "");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str31, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(obj36);
        org.junit.Assert.assertEquals(obj36.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj36), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj36), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
    }

    @Test
    public void test5513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5513");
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
        java.lang.String str14 = option9.getArgName();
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
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes15);
    }

    @Test
    public void test5514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5514");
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
        boolean boolean23 = option9.hasValueSeparator();
        option9.setArgs(35);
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
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test5515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5515");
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
        option9.setArgs((int) (byte) 10);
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
    public void test5516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5516");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        option9.setValueSeparator(' ');
        java.lang.String str13 = option9.getDescription();
        boolean boolean14 = option9.acceptsArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test5517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5517");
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
        int int15 = option9.getArgs();
        option9.setValueSeparator('a');
        java.lang.String str18 = option9.getLongOpt();
        option9.setArgs(32);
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
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
    }

    @Test
    public void test5518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5518");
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
        java.lang.String str23 = option9.getValue();
        java.lang.String str24 = option9.getValue();
        java.lang.String str26 = option9.getValue("hi!");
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
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
    }

    @Test
    public void test5519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5519");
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
        option9.setArgs(32);
        option9.setLongOpt("[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]");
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
    }

    @Test
    public void test5520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5520");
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
        java.util.List<java.lang.String> strList22 = option19.getValuesList();
        java.lang.String str23 = option19.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes24 = option19.getDeprecated();
        boolean boolean25 = option19.hasOptionalArg();
        option19.setLongOpt("[]");
        boolean boolean28 = option19.hasArg();
        char char29 = option19.getValueSeparator();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes30 = option19.getDeprecated();
        optionGroup0.setSelected(option19);
        org.apache.commons.cli.Option.Builder builder32 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder34 = builder32.desc("[]");
        org.apache.commons.cli.Option.Builder builder35 = builder34.deprecated();
        org.apache.commons.cli.Option.Builder builder37 = builder34.argName("[]");
        org.apache.commons.cli.Option.Builder builder38 = builder34.required();
        org.apache.commons.cli.Option.Builder builder40 = builder38.longOpt("hi!");
        org.apache.commons.cli.Option option41 = builder40.get();
        int int42 = option41.getArgs();
        boolean boolean43 = option41.hasValueSeparator();
        java.lang.String str45 = option41.getValue("hi!");
        int int46 = option41.getId();
        option41.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        int int49 = option41.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup50 = new org.apache.commons.cli.OptionGroup();
        optionGroup50.setRequired(false);
        boolean boolean53 = optionGroup50.isRequired();
        optionGroup50.setRequired(false);
        java.lang.String str56 = optionGroup50.toString();
        boolean boolean57 = optionGroup50.isSelected();
        java.lang.String str58 = optionGroup50.toString();
        java.lang.String str59 = optionGroup50.toString();
        boolean boolean60 = option41.equals((java.lang.Object) optionGroup50);
        boolean boolean61 = option19.equals((java.lang.Object) optionGroup50);
        java.lang.String str62 = option19.getDescription();
        java.lang.String str63 = option19.getArgName();
        java.lang.String str64 = option19.getArgName();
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
        org.junit.Assert.assertNotNull(strList22);
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertNotNull(deprecatedAttributes24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '\000' + "'", char29 == '\000');
        org.junit.Assert.assertNotNull(deprecatedAttributes30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(option41);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + (-1) + "'", int42 == (-1));
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "hi!" + "'", str45, "hi!");
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 104 + "'", int46 == 104);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + (-1) + "'", int49 == (-1));
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "[]" + "'", str56, "[]");
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "[]" + "'", str58, "[]");
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "[]" + "'", str59, "[]");
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "[]" + "'", str62, "[]");
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "[]" + "'", str63, "[]");
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "[]" + "'", str64, "[]");
    }

    @Test
    public void test5521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5521");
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
        boolean boolean19 = option9.hasArg();
        org.apache.commons.cli.OptionGroup optionGroup20 = new org.apache.commons.cli.OptionGroup();
        optionGroup20.setRequired(false);
        boolean boolean23 = optionGroup20.isSelected();
        org.apache.commons.cli.Option.Builder builder24 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder26 = builder24.desc("[]");
        org.apache.commons.cli.Option.Builder builder27 = builder26.deprecated();
        org.apache.commons.cli.Option.Builder builder29 = builder26.argName("[]");
        org.apache.commons.cli.Option.Builder builder30 = builder26.required();
        org.apache.commons.cli.Option.Builder builder32 = builder30.longOpt("hi!");
        org.apache.commons.cli.Option option33 = builder32.get();
        org.apache.commons.cli.OptionGroup optionGroup34 = new org.apache.commons.cli.OptionGroup();
        boolean boolean35 = optionGroup34.isSelected();
        boolean boolean36 = optionGroup34.isSelected();
        boolean boolean37 = option33.equals((java.lang.Object) optionGroup34);
        java.lang.String str38 = option33.getDescription();
        optionGroup20.setSelected(option33);
        boolean boolean40 = option9.equals((java.lang.Object) optionGroup20);
        boolean boolean41 = option9.hasLongOpt();
        boolean boolean42 = option9.hasValueSeparator();
        option9.clearValues();
        java.lang.String str45 = option9.getValue((-2));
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
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(option33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "[]" + "'", str38, "[]");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNull(str45);
    }

    @Test
    public void test5522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5522");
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
        boolean boolean17 = option9.hasOptionalArg();
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder18.desc("[]");
        org.apache.commons.cli.Option.Builder builder21 = builder20.deprecated();
        org.apache.commons.cli.Option.Builder builder23 = builder20.argName("[]");
        org.apache.commons.cli.Option.Builder builder24 = builder20.required();
        org.apache.commons.cli.Option.Builder builder26 = builder24.longOpt("hi!");
        org.apache.commons.cli.Option option27 = builder26.get();
        int int28 = option27.getArgs();
        java.lang.String str29 = option27.getArgName();
        option27.setValueSeparator('#');
        java.lang.Object obj32 = option27.clone();
        char char33 = option27.getValueSeparator();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes34 = option27.getDeprecated();
        java.util.List<java.lang.String> strList35 = option27.getValuesList();
        java.lang.String str36 = option27.getArgName();
        boolean boolean37 = option9.equals((java.lang.Object) str36);
        boolean boolean38 = option9.hasOptionalArg();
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(option27);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "[]" + "'", str29, "[]");
        org.junit.Assert.assertNotNull(obj32);
        org.junit.Assert.assertEquals(obj32.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj32), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj32), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char33 + "' != '" + '#' + "'", char33 == '#');
        org.junit.Assert.assertNotNull(deprecatedAttributes34);
        org.junit.Assert.assertNotNull(strList35);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "[]" + "'", str36, "[]");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
    }

    @Test
    public void test5523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5523");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.getSelected();
        optionGroup0.setRequired(false);
        java.lang.String str9 = optionGroup0.toString();
        boolean boolean10 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        boolean boolean13 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "[]" + "'", str9, "[]");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test5524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5524");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes31 = option9.getDeprecated();
        boolean boolean32 = option9.hasOptionalArg();
        java.lang.Object obj33 = option9.getType();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(obj33);
        org.junit.Assert.assertEquals(obj33.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj33), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj33), "class java.lang.String");
    }

    @Test
    public void test5525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5525");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        java.lang.String str5 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        optionGroup0.setRequired(false);
        java.util.Collection<java.lang.String> strCollection9 = optionGroup0.getNames();
        boolean boolean10 = optionGroup0.isSelected();
        java.lang.String str11 = optionGroup0.toString();
        java.lang.String str12 = optionGroup0.getSelected();
        java.lang.String str13 = optionGroup0.toString();
        java.lang.String str14 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection15 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection16 = optionGroup0.getOptions();
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(strCollection6);
        org.junit.Assert.assertNotNull(strCollection9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(strCollection15);
        org.junit.Assert.assertNotNull(optionCollection16);
    }

    @Test
    public void test5526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5526");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder9.required();
        org.apache.commons.cli.Option.Builder builder14 = builder9.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder16 = builder14.hasArg(false);
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArg();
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
        org.junit.Assert.assertNotNull(builder17);
    }

    @Test
    public void test5527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5527");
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
        option9.setOptionalArg(false);
        int int21 = option9.getId();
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
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 104 + "'", int21 == 104);
    }

    @Test
    public void test5528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5528");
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
        java.lang.String str22 = option9.getOpt();
        java.lang.Object obj23 = option9.clone();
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
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNotNull(obj23);
        org.junit.Assert.assertEquals(obj23.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj23), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj23), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test5529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5529");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.since("");
        org.apache.commons.cli.Option.Builder builder9 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("");
        org.apache.commons.cli.Option.Builder builder12 = builder9.valueSeparator();
        org.apache.commons.cli.Option.Builder builder14 = builder12.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder16 = builder12.argName("[ Option null  Deprecated :: [] :: class java.lang.String ]");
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
    public void test5530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5530");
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
        boolean boolean24 = option9.hasArg();
        option9.setRequired(false);
        boolean boolean27 = option9.requiresArg();
        option9.setDescription("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        boolean boolean30 = option9.hasArgName();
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
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test5531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5531");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null [ Option null hi! Deprecated ::  :: class java.lang.String ] Deprecated :: [] :: class java.lang.String ]", "[ Option null hi! Deprecated [ARG] :: hi! :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5532");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.since("");
        org.apache.commons.cli.Option.Builder builder9 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder5.required();
        org.apache.commons.cli.Option.Builder builder12 = builder10.since("Option 'null''hi!': Deprecated");
        org.apache.commons.cli.Option.Builder builder13 = builder10.hasArg();
        org.apache.commons.cli.Option.Builder builder15 = builder10.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder16 = builder10.hasArgs();
        org.apache.commons.cli.Option.Builder builder18 = builder10.numberOfArgs(52);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
    }

    @Test
    public void test5533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5533");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ] :: class org.apache.commons.cli.OptionGroup ] Deprecated :: [] :: class java.lang.String ]", "[ Option null [] Deprecated :: [] :: class java.lang.String ]", false, "Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5534");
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
        java.lang.String str16 = option9.toString();
        org.apache.commons.cli.Option.Builder builder17 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder19 = builder17.desc("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder19.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder19.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder24 = builder19.desc("");
        org.apache.commons.cli.Option.Builder builder25 = builder19.valueSeparator();
        org.apache.commons.cli.Option.Builder builder27 = builder19.valueSeparator('=');
        org.apache.commons.cli.Option.Builder builder29 = builder27.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder30 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder32 = builder30.desc("[]");
        org.apache.commons.cli.Option.Builder builder33 = builder32.deprecated();
        org.apache.commons.cli.Option.Builder builder35 = builder32.argName("[]");
        org.apache.commons.cli.Option.Builder builder36 = builder32.required();
        org.apache.commons.cli.Option.Builder builder38 = builder36.longOpt("hi!");
        org.apache.commons.cli.Option option39 = builder38.get();
        int int40 = option39.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup41 = new org.apache.commons.cli.OptionGroup();
        optionGroup41.setRequired(false);
        java.lang.String str44 = optionGroup41.getSelected();
        boolean boolean45 = optionGroup41.isRequired();
        boolean boolean46 = optionGroup41.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection47 = optionGroup41.getOptions();
        java.util.Collection<java.lang.String> strCollection48 = optionGroup41.getNames();
        boolean boolean49 = option39.equals((java.lang.Object) strCollection48);
        option39.setDescription("[]");
        java.util.List<java.lang.String> strList52 = option39.getValuesList();
        java.lang.String str53 = option39.getDescription();
        boolean boolean54 = option39.isDeprecated();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes55 = option39.getDeprecated();
        org.apache.commons.cli.Option.Builder builder56 = builder29.deprecated(deprecatedAttributes55);
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) builder29);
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
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 104 + "'", int14 == 104);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str16, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(option39);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + (-1) + "'", int40 == (-1));
        org.junit.Assert.assertNull(str44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(optionCollection47);
        org.junit.Assert.assertNotNull(strCollection48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(strList52);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "[]" + "'", str53, "[]");
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes55);
        org.junit.Assert.assertNotNull(builder56);
    }

    @Test
    public void test5535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5535");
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
        int int18 = option9.getId();
        option9.setRequired(true);
        boolean boolean21 = option9.acceptsArg();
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
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 104 + "'", int18 == 104);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test5536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5536");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder9.desc("Option 'null''[]': Deprecated");
        org.apache.commons.cli.Option.Builder builder16 = builder9.desc("[ Option null hi! Deprecated :: [--[] []] :: class java.lang.String ]");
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
    }

    @Test
    public void test5537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5537");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isRequired();
        org.apache.commons.cli.OptionGroup optionGroup7 = new org.apache.commons.cli.OptionGroup();
        optionGroup7.setRequired(false);
        optionGroup7.setRequired(true);
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder14 = builder12.desc("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder17 = builder14.argName("[]");
        org.apache.commons.cli.Option.Builder builder18 = builder14.required();
        org.apache.commons.cli.Option.Builder builder20 = builder18.longOpt("hi!");
        org.apache.commons.cli.Option option21 = builder20.get();
        int int22 = option21.getArgs();
        java.lang.String str23 = option21.getArgName();
        java.util.List<java.lang.String> strList24 = option21.getValuesList();
        java.lang.String str25 = option21.getValue();
        boolean boolean26 = option21.requiresArg();
        optionGroup7.setSelected(option21);
        boolean boolean28 = option21.acceptsArg();
        java.lang.String str29 = option21.getDescription();
        optionGroup0.setSelected(option21);
        option21.clearValues();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(option21);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
        org.junit.Assert.assertNotNull(strList24);
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "[]" + "'", str29, "[]");
    }

    @Test
    public void test5538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5538");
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
        boolean boolean16 = option9.hasArgs();
        option9.setRequired(false);
        boolean boolean19 = option9.isRequired();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test5539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5539");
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
        boolean boolean45 = option9.isRequired();
        int int46 = option9.getId();
        boolean boolean47 = option9.hasArgs();
        char char48 = option9.getValueSeparator();
        int int49 = option9.getId();
        java.lang.String str50 = option9.getOpt();
        java.lang.String str52 = option9.getValue((int) (short) 10);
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
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 104 + "'", int46 == 104);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + char48 + "' != '" + '\000' + "'", char48 == '\000');
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 104 + "'", int49 == 104);
        org.junit.Assert.assertNull(str50);
        org.junit.Assert.assertNull(str52);
    }

    @Test
    public void test5540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5540");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.lang.String str6 = optionGroup0.toString();
        boolean boolean7 = optionGroup0.isRequired();
        org.apache.commons.cli.Option.Builder builder8 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder10 = builder8.desc("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder10.deprecated();
        org.apache.commons.cli.Option.Builder builder13 = builder10.argName("[]");
        org.apache.commons.cli.Option.Builder builder14 = builder10.required();
        org.apache.commons.cli.Option.Builder builder16 = builder14.longOpt("hi!");
        org.apache.commons.cli.Option option17 = builder16.get();
        boolean boolean18 = option17.acceptsArg();
        boolean boolean19 = option17.hasLongOpt();
        boolean boolean20 = option17.requiresArg();
        java.lang.String str21 = option17.getSince();
        boolean boolean22 = option17.hasArgs();
        boolean boolean23 = option17.isValuesEmpty();
        int int24 = option17.getId();
        org.apache.commons.cli.OptionGroup optionGroup25 = optionGroup0.addOption(option17);
        java.util.Collection<java.lang.String> strCollection26 = optionGroup0.getNames();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 104 + "'", int24 == 104);
        org.junit.Assert.assertNotNull(optionGroup25);
        org.junit.Assert.assertNotNull(strCollection26);
    }

    @Test
    public void test5541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5541");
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
        java.util.Collection<org.apache.commons.cli.Option> optionCollection26 = optionGroup0.getOptions();
        org.apache.commons.cli.OptionGroup optionGroup27 = new org.apache.commons.cli.OptionGroup();
        optionGroup27.setRequired(false);
        java.lang.String str30 = optionGroup27.getSelected();
        java.lang.String str31 = optionGroup27.toString();
        org.apache.commons.cli.Option.Builder builder32 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder34 = builder32.desc("[]");
        org.apache.commons.cli.Option.Builder builder35 = builder34.deprecated();
        org.apache.commons.cli.Option.Builder builder37 = builder34.argName("[]");
        org.apache.commons.cli.Option.Builder builder38 = builder34.required();
        org.apache.commons.cli.Option.Builder builder40 = builder38.longOpt("hi!");
        org.apache.commons.cli.Option option41 = builder40.get();
        int int42 = option41.getArgs();
        java.lang.String str43 = option41.getArgName();
        option41.setValueSeparator('#');
        java.lang.Object obj46 = option41.clone();
        org.apache.commons.cli.OptionGroup optionGroup47 = optionGroup27.addOption(option41);
        option41.setValueSeparator('4');
        optionGroup0.setSelected(option41);
        boolean boolean51 = option41.isValuesEmpty();
        boolean boolean52 = option41.isValuesEmpty();
        java.lang.String str53 = option41.toDeprecatedString();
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
        org.junit.Assert.assertNotNull(optionCollection26);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "[]" + "'", str31, "[]");
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(option41);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + (-1) + "'", int42 == (-1));
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "[]" + "'", str43, "[]");
        org.junit.Assert.assertNotNull(obj46);
        org.junit.Assert.assertEquals(obj46.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj46), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj46), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(optionGroup47);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str53, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test5542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5542");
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
        option9.setArgs((int) (short) 1);
        java.lang.Object obj26 = option9.getType();
        option9.setValueSeparator('=');
        java.lang.String str29 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes30 = option9.getDeprecated();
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
        org.junit.Assert.assertNotNull(obj26);
        org.junit.Assert.assertEquals(obj26.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj26), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj26), "class java.lang.String");
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNotNull(deprecatedAttributes30);
    }

    @Test
    public void test5543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5543");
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
        java.lang.String[] strArray34 = option18.getValues();
        boolean boolean35 = option18.hasLongOpt();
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
        org.junit.Assert.assertNull(strArray34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
    }

    @Test
    public void test5544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5544");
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
        option9.setArgName("[]");
        org.apache.commons.cli.Option.Builder builder16 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder18 = builder16.desc("[]");
        org.apache.commons.cli.Option.Builder builder19 = builder18.deprecated();
        org.apache.commons.cli.Option.Builder builder21 = builder18.argName("[]");
        org.apache.commons.cli.Option.Builder builder22 = builder18.required();
        org.apache.commons.cli.Option.Builder builder24 = builder22.longOpt("hi!");
        org.apache.commons.cli.Option option25 = builder24.get();
        int int26 = option25.getArgs();
        option25.setValueSeparator(' ');
        boolean boolean29 = option25.hasLongOpt();
        boolean boolean30 = option25.hasOptionalArg();
        java.lang.String[] strArray31 = option25.getValues();
        char char32 = option25.getValueSeparator();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter33 = option25.getConverter();
        boolean boolean34 = option9.equals((java.lang.Object) option25);
        option9.setLongOpt("[ Option null [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ] :: class org.apache.commons.cli.OptionGroup ] Deprecated :: [] :: class java.lang.String ]");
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
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(option25);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + (-1) + "'", int26 == (-1));
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNull(strArray31);
        org.junit.Assert.assertTrue("'" + char32 + "' != '" + ' ' + "'", char32 == ' ');
        org.junit.Assert.assertNotNull(wildcardConverter33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
    }

    @Test
    public void test5545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5545");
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
        org.apache.commons.cli.Option.Builder builder17 = builder15.argName("[ Option null [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ] Deprecated [ARG] :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder18 = builder17.required();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder20 = builder17.option("[ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ] :: class org.apache.commons.cli.OptionGroup ]");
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
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
    }

    @Test
    public void test5546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5546");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = builder7.optionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test5547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5547");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.lang.String str6 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        boolean boolean8 = optionGroup0.isSelected();
        java.util.Collection<java.lang.String> strCollection9 = optionGroup0.getNames();
        java.lang.String str10 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection11 = optionGroup0.getOptions();
        boolean boolean12 = optionGroup0.isRequired();
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.desc("[]");
        org.apache.commons.cli.Option.Builder builder16 = builder15.deprecated();
        org.apache.commons.cli.Option.Builder builder18 = builder15.argName("[]");
        org.apache.commons.cli.Option.Builder builder19 = builder15.required();
        org.apache.commons.cli.Option.Builder builder21 = builder19.longOpt("hi!");
        org.apache.commons.cli.Option option22 = builder21.get();
        int int23 = option22.getArgs();
        java.lang.String str24 = option22.getArgName();
        java.util.List<java.lang.String> strList25 = option22.getValuesList();
        java.lang.String str26 = option22.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes27 = option22.getDeprecated();
        boolean boolean28 = option22.hasOptionalArg();
        option22.setLongOpt("[]");
        boolean boolean31 = option22.acceptsArg();
        org.apache.commons.cli.OptionGroup optionGroup32 = optionGroup0.addOption(option22);
        java.lang.String str33 = optionGroup32.toString();
        org.apache.commons.cli.Option.Builder builder34 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder36 = builder34.desc("[]");
        org.apache.commons.cli.Option.Builder builder37 = builder36.deprecated();
        org.apache.commons.cli.Option.Builder builder39 = builder36.argName("[]");
        org.apache.commons.cli.Option.Builder builder40 = builder36.required();
        org.apache.commons.cli.Option.Builder builder42 = builder40.longOpt("hi!");
        org.apache.commons.cli.Option option43 = builder42.get();
        int int44 = option43.getArgs();
        java.lang.String[] strArray45 = option43.getValues();
        java.lang.String str46 = option43.getDescription();
        java.lang.Object obj47 = option43.getType();
        java.lang.String str48 = option43.getValue();
        org.apache.commons.cli.OptionGroup optionGroup49 = optionGroup32.addOption(option43);
        boolean boolean50 = optionGroup49.isSelected();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(strCollection9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "[]" + "'", str10, "[]");
        org.junit.Assert.assertNotNull(optionCollection11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(option22);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[]" + "'", str24, "[]");
        org.junit.Assert.assertNotNull(strList25);
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertNotNull(deprecatedAttributes27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(optionGroup32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "[--[] []]" + "'", str33, "[--[] []]");
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(option43);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + (-1) + "'", int44 == (-1));
        org.junit.Assert.assertNull(strArray45);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "[]" + "'", str46, "[]");
        org.junit.Assert.assertNotNull(obj47);
        org.junit.Assert.assertEquals(obj47.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj47), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj47), "class java.lang.String");
        org.junit.Assert.assertNull(str48);
        org.junit.Assert.assertNotNull(optionGroup49);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
    }

    @Test
    public void test5548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5548");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.desc("");
        org.apache.commons.cli.Option.Builder builder8 = builder2.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder2.since("hi!");
        org.apache.commons.cli.Option.Builder builder12 = builder10.since("[--hi! hi!]");
        org.apache.commons.cli.Option.Builder builder14 = builder12.hasArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test5549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5549");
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
        java.util.List<java.lang.String> strList15 = option9.getValuesList();
        boolean boolean16 = option9.hasLongOpt();
        java.lang.String str17 = option9.getKey();
        option9.setValueSeparator('#');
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
        org.junit.Assert.assertNotNull(strList15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
    }

    @Test
    public void test5550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5550");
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
        boolean boolean32 = option9.hasLongOpt();
        java.lang.String str34 = option9.getValue("[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]");
        boolean boolean35 = option9.hasArg();
        java.lang.String str36 = option9.getKey();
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
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]" + "'", str34, "[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "hi!" + "'", str36, "hi!");
    }

    @Test
    public void test5551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5551");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        java.lang.String str5 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder11.argName("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder11.required();
        org.apache.commons.cli.Option.Builder builder17 = builder15.longOpt("hi!");
        org.apache.commons.cli.Option option18 = builder17.get();
        org.apache.commons.cli.OptionGroup optionGroup19 = new org.apache.commons.cli.OptionGroup();
        boolean boolean20 = optionGroup19.isSelected();
        boolean boolean21 = optionGroup19.isSelected();
        boolean boolean22 = option18.equals((java.lang.Object) optionGroup19);
        java.lang.String str23 = option18.getDescription();
        java.lang.String str25 = option18.getValue((int) 'a');
        option18.clearValues();
        option18.clearValues();
        java.lang.String str29 = option18.getValue((int) ' ');
        java.lang.String str30 = option18.getArgName();
        java.lang.String str31 = option18.getDescription();
        boolean boolean32 = option18.hasArgName();
        org.apache.commons.cli.OptionGroup optionGroup33 = optionGroup0.addOption(option18);
        java.util.List<java.lang.String> strList34 = option18.getValuesList();
        option18.setLongOpt("[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]");
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(strCollection6);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(option18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "[]" + "'", str30, "[]");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "[]" + "'", str31, "[]");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(optionGroup33);
        org.junit.Assert.assertNotNull(strList34);
    }

    @Test
    public void test5552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5552");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: [] :: class java.lang.String ]", "[ Option null hi! Deprecated :: [--hi! []] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5553");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option option3 = null;
        optionGroup0.setSelected(option3);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        boolean boolean6 = optionGroup0.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(optionCollection7);
    }

    @Test
    public void test5554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5554");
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
        java.lang.String str22 = option14.getValue((-1));
        boolean boolean23 = option14.isValuesEmpty();
        option14.clearValues();
        option14.setRequired(true);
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
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test5555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5555");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isSelected();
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
        org.apache.commons.cli.OptionGroup optionGroup21 = optionGroup0.addOption(option16);
        java.lang.String str22 = option16.getLongOpt();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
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
        org.junit.Assert.assertNotNull(optionGroup21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
    }

    @Test
    public void test5556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5556");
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
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option9.getConverter();
        boolean boolean17 = option9.hasValueSeparator();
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test5557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5557");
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
        java.util.Collection<java.lang.String> strCollection12 = optionGroup0.getNames();
        java.lang.Class<?> wildcardClass13 = strCollection12.getClass();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertNotNull(optionCollection10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(strCollection12);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test5558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5558");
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
        java.lang.String str14 = option9.toDeprecatedString();
        boolean boolean15 = option9.hasArgName();
        boolean boolean16 = option9.hasArg();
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
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str13, "Option 'null''hi!': Deprecated");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str14, "Option 'null''hi!': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[]" + "'", str17, "[]");
    }

    @Test
    public void test5559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5559");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated[ARG...] :: [] :: class org.apache.commons.cli.OptionGroup ]", "[ Option null hi! Deprecated :: [] :: class java.util.LinkedHashMap$LinkedKeySet ]", false, "[--hi! hi!]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5560");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        optionGroup0.setRequired(true);
        boolean boolean7 = optionGroup0.isSelected();
        boolean boolean8 = optionGroup0.isSelected();
        java.util.Collection<java.lang.String> strCollection9 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection10 = optionGroup0.getNames();
        java.lang.String str11 = optionGroup0.getSelected();
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(strCollection9);
        org.junit.Assert.assertNotNull(strCollection10);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test5561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5561");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder0.hasArg();
        org.apache.commons.cli.Option.Builder builder4 = builder3.hasArg();
        org.apache.commons.cli.Option.Builder builder6 = builder3.since("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
        org.apache.commons.cli.Option.Builder builder8 = builder3.argName("[ Option null [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ] :: class org.apache.commons.cli.OptionGroup ] Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder10 = builder3.valueSeparator('a');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test5562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5562");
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
        option9.setArgName("[ Option null hi! Deprecated :: [--[] []] :: class java.lang.String ]");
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
    public void test5563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5563");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.argName("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder7.since("hi!");
        org.apache.commons.cli.Option.Builder builder15 = builder13.argName("[ Option null [] Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option option16 = builder13.get();
        java.lang.Object obj17 = option16.clone();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(option16);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "[ Option null [] [ARG] :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "[ Option null [] [ARG] :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "[ Option null [] [ARG] :: [] :: class java.lang.String ]");
    }

    @Test
    public void test5564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5564");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.argName("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArgs();
        org.apache.commons.cli.Option option13 = builder12.build();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(option13);
    }

    @Test
    public void test5565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5565");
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
        boolean boolean13 = option9.isRequired();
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
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test5566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5566");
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
        org.apache.commons.cli.Option.Builder builder51 = builder9.hasArg();
        org.apache.commons.cli.Option.Builder builder52 = builder51.valueSeparator();
        org.apache.commons.cli.Option.Builder builder54 = builder52.since("[ Option null hi! Deprecated :: Option 'null''': Deprecated :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder55 = builder52.required();
        org.apache.commons.cli.Option.Builder builder56 = builder52.deprecated();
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
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(builder56);
    }

    @Test
    public void test5567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5567");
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
        option9.setOptionalArg(false);
        option9.setRequired(false);
        java.lang.String str21 = option9.getValue("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]" + "'", str21, "[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
    }

    @Test
    public void test5568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5568");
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
        org.apache.commons.cli.Option.Builder builder16 = builder11.longOpt("[ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ] :: class java.lang.String ]");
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
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test5569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5569");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder4.argName("");
        org.apache.commons.cli.Option.Builder builder8 = builder4.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder4.hasArg(false);
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder13 = builder4.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder15 = builder4.longOpt("[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.Option$Builder ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test5570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5570");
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
        java.lang.String str15 = option9.getSince();
        boolean boolean16 = option9.hasOptionalArg();
        org.apache.commons.cli.OptionGroup optionGroup17 = new org.apache.commons.cli.OptionGroup();
        optionGroup17.setRequired(false);
        java.lang.String str20 = optionGroup17.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection21 = optionGroup17.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection22 = optionGroup17.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection23 = optionGroup17.getOptions();
        optionGroup17.setRequired(true);
        optionGroup17.setRequired(false);
        boolean boolean28 = option9.equals((java.lang.Object) false);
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
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNotNull(optionCollection21);
        org.junit.Assert.assertNotNull(optionCollection22);
        org.junit.Assert.assertNotNull(optionCollection23);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test5571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5571");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        boolean boolean6 = optionGroup0.isSelected();
        java.lang.String str7 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection8 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(strCollection8);
        org.junit.Assert.assertNotNull(optionCollection9);
    }

    @Test
    public void test5572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5572");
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
        boolean boolean14 = option9.hasArg();
        option9.setLongOpt("[ Option null [] Deprecated :: [--hi! []] :: class java.lang.String ]");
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test5573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5573");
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
        boolean boolean29 = option9.acceptsArg();
        boolean boolean30 = option9.isRequired();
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
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test5574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5574");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        java.lang.String str6 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection8 = optionGroup0.getNames();
        boolean boolean9 = optionGroup0.isRequired();
        boolean boolean10 = optionGroup0.isSelected();
        boolean boolean11 = optionGroup0.isRequired();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertNotNull(strCollection8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test5575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5575");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        boolean boolean11 = option9.hasLongOpt();
        boolean boolean12 = option9.requiresArg();
        boolean boolean13 = option9.hasArgName();
        java.lang.String str14 = option9.getLongOpt();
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[]" + "'", str15, "[]");
    }

    @Test
    public void test5576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5576");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("[ Option null hi! Deprecated [ARG] :: hi! :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test5577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5577");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder10.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder12.deprecated();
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
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test5578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5578");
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
        java.util.Collection<java.lang.String> strCollection12 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection13 = optionGroup0.getNames();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(strCollection9);
        org.junit.Assert.assertNotNull(strCollection12);
        org.junit.Assert.assertNotNull(strCollection13);
    }

    @Test
    public void test5579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5579");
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
        java.lang.String str33 = option18.getOpt();
        option18.setArgName("[--hi! []]");
        boolean boolean36 = option18.isValuesEmpty();
        option18.setValueSeparator('#');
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
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
    }

    @Test
    public void test5580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5580");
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
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder15 = builder12.hasArg(false);
        org.apache.commons.cli.Option.Builder builder16 = builder15.required();
        org.apache.commons.cli.Option.Builder builder18 = builder15.required(false);
        org.apache.commons.cli.Option.Builder builder19 = builder18.hasArgs();
        org.apache.commons.cli.Option.Builder builder21 = builder19.argName("[ Option null [] Deprecated :: [--hi! []] :: class java.lang.String ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder23 = builder19.option("[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.Option$Builder ]");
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
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
    }

    @Test
    public void test5581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5581");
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
        boolean boolean32 = option9.requiresArg();
        java.lang.String str33 = option9.toString();
        java.lang.String str35 = option9.getValue("[]");
        option9.setArgs(0);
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
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str33, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "[]" + "'", str35, "[]");
    }

    @Test
    public void test5582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5582");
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
        boolean boolean27 = option9.requiresArg();
        char char28 = option9.getValueSeparator();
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
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + char28 + "' != '" + '\000' + "'", char28 == '\000');
    }

    @Test
    public void test5583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5583");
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
        java.lang.String str32 = option9.getOpt();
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
        org.junit.Assert.assertNull(str32);
    }

    @Test
    public void test5584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5584");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        boolean boolean8 = optionGroup0.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        boolean boolean10 = optionGroup0.isSelected();
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder11.desc("[]");
        org.apache.commons.cli.Option.Builder builder14 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder16 = builder13.argName("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder13.required();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("hi!");
        org.apache.commons.cli.Option option20 = builder19.get();
        org.apache.commons.cli.OptionGroup optionGroup21 = new org.apache.commons.cli.OptionGroup();
        boolean boolean22 = optionGroup21.isSelected();
        boolean boolean23 = optionGroup21.isSelected();
        boolean boolean24 = option20.equals((java.lang.Object) optionGroup21);
        java.lang.String str25 = option20.getDescription();
        java.lang.String str27 = option20.getValue((int) 'a');
        java.lang.String str29 = option20.getValue("");
        java.lang.String str30 = option20.getDescription();
        java.lang.Object obj31 = option20.getType();
        option20.setLongOpt("hi!");
        org.apache.commons.cli.OptionGroup optionGroup34 = optionGroup0.addOption(option20);
        java.lang.String str35 = optionGroup0.toString();
        java.util.Collection<java.lang.String> strCollection36 = optionGroup0.getNames();
        org.apache.commons.cli.Option.Builder builder37 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder39 = builder37.desc("[]");
        org.apache.commons.cli.Option.Builder builder40 = builder39.deprecated();
        org.apache.commons.cli.Option.Builder builder42 = builder39.argName("[]");
        org.apache.commons.cli.Option.Builder builder43 = builder39.required();
        org.apache.commons.cli.Option.Builder builder45 = builder43.longOpt("hi!");
        org.apache.commons.cli.Option option46 = builder45.get();
        int int47 = option46.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup48 = new org.apache.commons.cli.OptionGroup();
        optionGroup48.setRequired(false);
        java.lang.String str51 = optionGroup48.getSelected();
        boolean boolean52 = optionGroup48.isRequired();
        boolean boolean53 = optionGroup48.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection54 = optionGroup48.getOptions();
        java.util.Collection<java.lang.String> strCollection55 = optionGroup48.getNames();
        boolean boolean56 = option46.equals((java.lang.Object) strCollection55);
        option46.setDescription("[]");
        boolean boolean59 = option46.hasLongOpt();
        boolean boolean60 = option46.isValuesEmpty();
        boolean boolean61 = option46.requiresArg();
        int int62 = option46.getArgs();
        java.lang.String str64 = option46.getValue("[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]");
        char char65 = option46.getValueSeparator();
        option46.setRequired(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes68 = option46.getDeprecated();
        boolean boolean69 = option46.hasArgName();
        boolean boolean70 = option46.isValuesEmpty();
        java.lang.String str71 = option46.getValue();
        option46.setArgs(104);
        optionGroup0.setSelected(option46);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "[]" + "'", str30, "[]");
        org.junit.Assert.assertNotNull(obj31);
        org.junit.Assert.assertEquals(obj31.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj31), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj31), "class java.lang.String");
        org.junit.Assert.assertNotNull(optionGroup34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "[--hi! []]" + "'", str35, "[--hi! []]");
        org.junit.Assert.assertNotNull(strCollection36);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(option46);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + (-1) + "'", int47 == (-1));
        org.junit.Assert.assertNull(str51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertNotNull(optionCollection54);
        org.junit.Assert.assertNotNull(strCollection55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + (-1) + "'", int62 == (-1));
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]" + "'", str64, "[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char65 + "' != '" + '\000' + "'", char65 == '\000');
        org.junit.Assert.assertNotNull(deprecatedAttributes68);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertNull(str71);
    }

    @Test
    public void test5585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5585");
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
        boolean boolean31 = option19.hasValueSeparator();
        java.lang.String str32 = option19.getSince();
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
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNull(str32);
    }

    @Test
    public void test5586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5586");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder5.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArg();
        java.lang.Class<?> wildcardClass12 = builder11.getClass();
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
    public void test5587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5587");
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
        boolean boolean22 = option9.hasArgName();
        java.lang.String str23 = option9.getArgName();
        java.lang.String str25 = option9.getValue((int) (short) 10);
        org.apache.commons.cli.Option.Builder builder26 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder28 = builder26.desc("[]");
        org.apache.commons.cli.Option.Builder builder29 = builder28.deprecated();
        org.apache.commons.cli.Option.Builder builder31 = builder28.argName("[]");
        org.apache.commons.cli.Option.Builder builder32 = builder28.required();
        org.apache.commons.cli.Option.Builder builder34 = builder32.longOpt("hi!");
        org.apache.commons.cli.Option option35 = builder34.get();
        int int36 = option35.getArgs();
        java.lang.String str37 = option35.getArgName();
        option35.setValueSeparator('#');
        java.lang.Object obj40 = option35.clone();
        char char41 = option35.getValueSeparator();
        java.lang.String str42 = option35.toDeprecatedString();
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) option35);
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
        org.junit.Assert.assertNotNull(obj21);
        org.junit.Assert.assertEquals(obj21.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj21), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj21), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(option35);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "[]" + "'", str37, "[]");
        org.junit.Assert.assertNotNull(obj40);
        org.junit.Assert.assertEquals(obj40.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj40), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj40), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char41 + "' != '" + '#' + "'", char41 == '#');
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str42, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test5588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5588");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(true);
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("[]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder8.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = builder9.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder12 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("");
        org.apache.commons.cli.Option.Builder builder16 = builder9.hasArg(true);
        org.apache.commons.cli.Option option17 = builder16.get();
        org.apache.commons.cli.OptionGroup optionGroup18 = new org.apache.commons.cli.OptionGroup();
        boolean boolean19 = option17.equals((java.lang.Object) optionGroup18);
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
        boolean boolean35 = option29.hasArgs();
        java.lang.String str36 = option29.getArgName();
        char char37 = option29.getValueSeparator();
        boolean boolean38 = option29.isValuesEmpty();
        option29.setRequired(false);
        org.apache.commons.cli.Converter<?, ?> wildcardConverter41 = option29.getConverter();
        org.apache.commons.cli.OptionGroup optionGroup42 = optionGroup18.addOption(option29);
        java.lang.String str43 = option29.getLongOpt();
        optionGroup0.setSelected(option29);
        int int45 = option29.getId();
        java.lang.String str46 = option29.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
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
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "[]" + "'", str36, "[]");
        org.junit.Assert.assertTrue("'" + char37 + "' != '" + '\000' + "'", char37 == '\000');
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(wildcardConverter41);
        org.junit.Assert.assertNotNull(optionGroup42);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "hi!" + "'", str43, "hi!");
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 104 + "'", int45 == 104);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str46, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test5589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5589");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder8 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder8.since("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder12 = builder10.desc("[ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ]");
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
    public void test5590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5590");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder6.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder10 = builder8.desc("hi!");
        org.apache.commons.cli.Option.Builder builder12 = builder10.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder13 = builder12.hasArg();
        org.apache.commons.cli.Option.Builder builder15 = builder12.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder16 = builder15.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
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
    public void test5591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5591");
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
        java.lang.String str17 = option9.getValue(0);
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
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test5592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5592");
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
        java.lang.String str23 = option9.getDescription();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertNotNull(deprecatedAttributes22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str23, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test5593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5593");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        optionGroup0.setRequired(false);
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes24 = option19.getDeprecated();
        java.lang.Object obj25 = option19.clone();
        java.lang.String[] strArray26 = option19.getValues();
        org.apache.commons.cli.OptionGroup optionGroup27 = optionGroup0.addOption(option19);
        boolean boolean28 = optionGroup0.isSelected();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertNotNull(strCollection5);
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
        org.junit.Assert.assertNotNull(deprecatedAttributes24);
        org.junit.Assert.assertNotNull(obj25);
        org.junit.Assert.assertEquals(obj25.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj25), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj25), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNull(strArray26);
        org.junit.Assert.assertNotNull(optionGroup27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test5594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5594");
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
        boolean boolean42 = option19.hasArg();
        java.lang.Object obj43 = option19.getType();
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
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertNotNull(obj43);
        org.junit.Assert.assertEquals(obj43.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj43), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj43), "class java.lang.String");
    }

    @Test
    public void test5595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5595");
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
        option13.setArgName("[ Option null [] Deprecated :: [] :: class java.lang.String ]");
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
    public void test5596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5596");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isSelected();
        boolean boolean6 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option.Builder builder10 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder12 = builder10.desc("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder15 = builder12.argName("[]");
        org.apache.commons.cli.Option.Builder builder16 = builder12.required();
        org.apache.commons.cli.Option.Builder builder18 = builder16.longOpt("hi!");
        org.apache.commons.cli.Option option19 = builder18.get();
        org.apache.commons.cli.OptionGroup optionGroup20 = new org.apache.commons.cli.OptionGroup();
        boolean boolean21 = optionGroup20.isSelected();
        boolean boolean22 = optionGroup20.isSelected();
        boolean boolean23 = option19.equals((java.lang.Object) optionGroup20);
        java.lang.String str24 = option19.getDescription();
        java.lang.String str26 = option19.getValue((int) 'a');
        java.lang.Object obj27 = option19.getType();
        java.lang.String[] strArray28 = option19.getValues();
        boolean boolean29 = option19.isRequired();
        boolean boolean30 = option19.hasArgs();
        optionGroup0.setSelected(option19);
        boolean boolean32 = optionGroup0.isSelected();
        boolean boolean33 = optionGroup0.isSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(option19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[]" + "'", str24, "[]");
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertNotNull(obj27);
        org.junit.Assert.assertEquals(obj27.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj27), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj27), "class java.lang.String");
        org.junit.Assert.assertNull(strArray28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test5597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5597");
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
        org.apache.commons.cli.Option.Builder builder16 = builder13.required();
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
    }

    @Test
    public void test5598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5598");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder6.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder10 = builder8.desc("hi!");
        org.apache.commons.cli.Option.Builder builder11 = builder10.required();
        org.apache.commons.cli.Option.Builder builder12 = builder10.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test5599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5599");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        org.apache.commons.cli.Option option7 = null;
        optionGroup0.setSelected(option7);
        optionGroup0.setRequired(false);
        boolean boolean11 = optionGroup0.isSelected();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder14 = builder12.desc("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder17 = builder14.argName("[]");
        org.apache.commons.cli.Option.Builder builder18 = builder14.required();
        org.apache.commons.cli.Option.Builder builder20 = builder18.longOpt("hi!");
        org.apache.commons.cli.Option option21 = builder20.get();
        boolean boolean22 = option21.acceptsArg();
        java.lang.String str24 = option21.getValue("");
        java.lang.String str25 = option21.toString();
        org.apache.commons.cli.Option.Builder builder26 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder28 = builder26.desc("[]");
        org.apache.commons.cli.Option.Builder builder29 = builder28.deprecated();
        org.apache.commons.cli.Option.Builder builder31 = builder28.argName("[]");
        org.apache.commons.cli.Option.Builder builder32 = builder28.required();
        org.apache.commons.cli.Option.Builder builder34 = builder32.longOpt("hi!");
        org.apache.commons.cli.Option option35 = builder34.get();
        int int36 = option35.getArgs();
        java.lang.String str37 = option35.getArgName();
        java.util.List<java.lang.String> strList38 = option35.getValuesList();
        java.lang.String str39 = option35.getValue();
        option21.setType((java.lang.Object) str39);
        java.lang.String[] strArray41 = option21.getValues();
        boolean boolean42 = option21.hasOptionalArg();
        boolean boolean43 = option21.hasLongOpt();
        java.lang.String[] strArray44 = option21.getValues();
        java.lang.String str45 = option21.getArgName();
        org.apache.commons.cli.OptionGroup optionGroup46 = optionGroup0.addOption(option21);
        boolean boolean47 = optionGroup0.isSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(option21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str25, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(option35);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "[]" + "'", str37, "[]");
        org.junit.Assert.assertNotNull(strList38);
        org.junit.Assert.assertNull(str39);
        org.junit.Assert.assertNull(strArray41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNull(strArray44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "[]" + "'", str45, "[]");
        org.junit.Assert.assertNotNull(optionGroup46);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
    }

    @Test
    public void test5600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5600");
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
        boolean boolean11 = optionGroup0.isRequired();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(optionCollection10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test5601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5601");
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
        org.apache.commons.cli.Option.Builder builder32 = builder31.hasArgs();
        org.apache.commons.cli.Option.Builder builder33 = builder32.required();
        org.apache.commons.cli.Option.Builder builder34 = builder32.hasArg();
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
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder34);
    }

    @Test
    public void test5602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5602");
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
        boolean boolean18 = option9.hasOptionalArg();
        java.lang.String str20 = option9.getValue((int) (short) -1);
        java.lang.String str21 = option9.getValue();
        int int22 = option9.getId();
        java.lang.String str23 = option9.getDescription();
        java.lang.String[] strArray24 = option9.getValues();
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 104 + "'", int22 == 104);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str23, "Option 'null''hi!': Deprecated");
        org.junit.Assert.assertNull(strArray24);
    }

    @Test
    public void test5603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5603");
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
        java.lang.String str12 = optionGroup0.getSelected();
        boolean boolean13 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        java.lang.String str16 = optionGroup0.toString();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertNotNull(optionCollection10);
        org.junit.Assert.assertNotNull(strCollection11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
    }

    @Test
    public void test5604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5604");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs((int) (byte) 1);
        org.apache.commons.cli.Option.Builder builder13 = builder11.numberOfArgs(104);
        org.apache.commons.cli.Option.Builder builder14 = builder11.required();
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder17 = builder15.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes18 = null;
        org.apache.commons.cli.Option.Builder builder19 = builder17.deprecated(deprecatedAttributes18);
        org.apache.commons.cli.Option.Builder builder20 = builder19.hasArg();
        org.apache.commons.cli.Option.Builder builder22 = builder19.required(false);
        org.apache.commons.cli.Option.Builder builder24 = builder22.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder26 = builder24.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder27 = builder24.required();
        org.apache.commons.cli.Option.Builder builder29 = builder24.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder30 = builder24.hasArgs();
        org.apache.commons.cli.OptionGroup optionGroup31 = new org.apache.commons.cli.OptionGroup();
        optionGroup31.setRequired(false);
        optionGroup31.setRequired(true);
        org.apache.commons.cli.Option.Builder builder36 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder38 = builder36.desc("[]");
        org.apache.commons.cli.Option.Builder builder39 = builder38.deprecated();
        org.apache.commons.cli.Option.Builder builder41 = builder38.argName("[]");
        org.apache.commons.cli.Option.Builder builder42 = builder38.required();
        org.apache.commons.cli.Option.Builder builder44 = builder42.longOpt("hi!");
        org.apache.commons.cli.Option option45 = builder44.get();
        int int46 = option45.getArgs();
        java.lang.String str47 = option45.getArgName();
        java.util.List<java.lang.String> strList48 = option45.getValuesList();
        java.lang.String str49 = option45.getValue();
        boolean boolean50 = option45.requiresArg();
        optionGroup31.setSelected(option45);
        java.util.List<java.lang.String> strList52 = option45.getValuesList();
        java.lang.String str53 = option45.toString();
        java.lang.String str54 = option45.getLongOpt();
        boolean boolean55 = option45.hasOptionalArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes56 = option45.getDeprecated();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes57 = option45.getDeprecated();
        org.apache.commons.cli.Option.Builder builder58 = builder24.deprecated(deprecatedAttributes57);
        org.apache.commons.cli.Option.Builder builder59 = builder11.deprecated(deprecatedAttributes57);
        java.lang.Class<?> wildcardClass60 = builder11.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(option45);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + (-1) + "'", int46 == (-1));
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "[]" + "'", str47, "[]");
        org.junit.Assert.assertNotNull(strList48);
        org.junit.Assert.assertNull(str49);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertNotNull(strList52);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str53, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "hi!" + "'", str54, "hi!");
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes56);
        org.junit.Assert.assertNotNull(deprecatedAttributes57);
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertNotNull(builder59);
        org.junit.Assert.assertNotNull(wildcardClass60);
    }

    @Test
    public void test5605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5605");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.lang.String str6 = optionGroup0.toString();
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
        org.apache.commons.cli.Option.Builder builder20 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder22 = builder20.desc("[]");
        org.apache.commons.cli.Option.Builder builder23 = builder20.hasArgs();
        org.apache.commons.cli.Option.Builder builder24 = builder20.hasArgs();
        boolean boolean25 = option16.equals((java.lang.Object) builder20);
        org.apache.commons.cli.OptionGroup optionGroup26 = optionGroup0.addOption(option16);
        boolean boolean27 = optionGroup0.isRequired();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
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
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(optionGroup26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test5606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5606");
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
        java.lang.String str14 = option9.getDescription();
        boolean boolean15 = option9.hasLongOpt();
        java.lang.String str17 = option9.getValue("[ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ] :: class java.lang.String ] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder18.desc("[]");
        org.apache.commons.cli.Option.Builder builder21 = builder18.hasArgs();
        org.apache.commons.cli.Option.Builder builder23 = builder21.longOpt("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
        boolean boolean24 = option9.equals((java.lang.Object) builder21);
        java.lang.String str25 = option9.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ] :: class java.lang.String ] :: class java.lang.String ]" + "'", str17, "[ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ] :: class java.lang.String ] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "hi!" + "'", str25, "hi!");
    }

    @Test
    public void test5607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5607");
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
        java.lang.String str19 = option9.getLongOpt();
        option9.setOptionalArg(false);
        boolean boolean22 = option9.hasValueSeparator();
        java.lang.String str23 = option9.getDescription();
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
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
    }

    @Test
    public void test5608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5608");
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
        java.lang.String str28 = option9.getLongOpt();
        boolean boolean29 = option9.hasArgs();
        java.lang.String str30 = option9.getOpt();
        boolean boolean31 = option9.hasArg();
        boolean boolean32 = option9.isValuesEmpty();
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
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "hi!" + "'", str28, "hi!");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test5609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5609");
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
        option9.setValueSeparator('#');
        boolean boolean20 = option9.hasArgName();
        boolean boolean21 = option9.hasArgs();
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes17);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test5610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5610");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder6.desc("Option 'null''[ Option null hi! Deprecated :: [] :: class java.lang.String ]': Deprecated");
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder11.argName("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder11.required();
        org.apache.commons.cli.Option.Builder builder17 = builder15.longOpt("hi!");
        org.apache.commons.cli.Option option18 = builder17.get();
        int int19 = option18.getArgs();
        java.lang.String str20 = option18.getArgName();
        boolean boolean21 = option18.acceptsArg();
        int int22 = option18.getArgs();
        option18.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str25 = option18.getValue();
        java.lang.String str26 = option18.getKey();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes27 = option18.getDeprecated();
        org.apache.commons.cli.Option.Builder builder28 = builder8.deprecated(deprecatedAttributes27);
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
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(option18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[]" + "'", str20, "[]");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
        org.junit.Assert.assertNotNull(deprecatedAttributes27);
        org.junit.Assert.assertNotNull(builder28);
    }

    @Test
    public void test5611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5611");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        boolean boolean6 = optionGroup0.isSelected();
        java.lang.String str7 = optionGroup0.getSelected();
        boolean boolean8 = optionGroup0.isRequired();
        java.lang.String str9 = optionGroup0.getSelected();
        optionGroup0.setRequired(true);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test5612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5612");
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
        boolean boolean21 = option9.isValuesEmpty();
        java.lang.String[] strArray22 = option9.getValues();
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
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNull(strArray22);
    }

    @Test
    public void test5613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5613");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.Option.Builder builder11 = builder8.desc("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder8.valueSeparator();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder14 = builder8.option("Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''hi!': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test5614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5614");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option.Builder builder4 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder6 = builder4.desc("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder6.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder6.argName("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder6.required();
        org.apache.commons.cli.Option.Builder builder12 = builder10.longOpt("hi!");
        org.apache.commons.cli.Option option13 = builder12.get();
        int int14 = option13.getArgs();
        option13.setValueSeparator(' ');
        boolean boolean17 = option13.hasLongOpt();
        boolean boolean18 = option13.isValuesEmpty();
        boolean boolean19 = option13.hasArgs();
        java.lang.Object obj20 = option13.getType();
        java.lang.String str21 = option13.getArgName();
        java.lang.String str22 = option13.getValue();
        option13.setRequired(false);
        org.apache.commons.cli.OptionGroup optionGroup25 = optionGroup0.addOption(option13);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(option13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(obj20);
        org.junit.Assert.assertEquals(obj20.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj20), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj20), "class java.lang.String");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNotNull(optionGroup25);
    }

    @Test
    public void test5615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5615");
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
        java.lang.Object obj27 = option9.clone();
        java.lang.String str28 = option9.getDescription();
        java.lang.Object obj29 = option9.getType();
        boolean boolean30 = option9.requiresArg();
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
        org.junit.Assert.assertNotNull(obj27);
        org.junit.Assert.assertEquals(obj27.toString(), "[ Option null [ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ] Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj27), "[ Option null [ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ] Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj27), "[ Option null [ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ] Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "[]" + "'", str28, "[]");
        org.junit.Assert.assertNotNull(obj29);
        org.junit.Assert.assertEquals(obj29.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj29), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj29), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test5616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5616");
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
        java.lang.String str14 = option9.getValue((int) (byte) 10);
        java.lang.String str15 = option9.getLongOpt();
        boolean boolean16 = option9.hasOptionalArg();
        org.apache.commons.cli.Option.Builder builder17 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder19 = builder17.desc("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder19.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder19.argName("[]");
        org.apache.commons.cli.Option.Builder builder23 = builder19.required();
        org.apache.commons.cli.Option.Builder builder25 = builder23.longOpt("hi!");
        org.apache.commons.cli.Option option26 = builder25.get();
        int int27 = option26.getArgs();
        int int28 = option26.getId();
        option26.setLongOpt("hi!");
        java.lang.String str31 = option26.getArgName();
        boolean boolean32 = option26.isRequired();
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) option26);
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(option26);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + (-1) + "'", int27 == (-1));
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 104 + "'", int28 == 104);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "[]" + "'", str31, "[]");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test5617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5617");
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
        option9.setArgs((int) (short) 1);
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
    }

    @Test
    public void test5618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5618");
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
        option9.setDescription("Option 'null''hi!': Deprecated");
        org.apache.commons.cli.Converter<?, ?> wildcardConverter17 = option9.getConverter();
        option9.setArgName("Option 'null''Option 'null''hi!': Deprecated': Deprecated");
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
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(obj14);
        org.junit.Assert.assertEquals(obj14.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj14), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj14), "class java.lang.String");
        org.junit.Assert.assertNotNull(wildcardConverter17);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test5619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5619");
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
        int int16 = option9.getArgs();
        option9.setRequired(false);
        boolean boolean19 = option9.hasValueSeparator();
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
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test5620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5620");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("");
        org.apache.commons.cli.Option.Builder builder10 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder4.numberOfArgs(52);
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
    public void test5621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5621");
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
        java.lang.String[] strArray16 = option9.getValues();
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
        org.junit.Assert.assertNull(strArray16);
    }

    @Test
    public void test5622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5622");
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
        boolean boolean23 = option9.hasValueSeparator();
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
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test5623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5623");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.since("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder5.required(false);
        org.apache.commons.cli.Option.Builder builder12 = builder5.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test5624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5624");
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
        java.lang.String str23 = option14.getDescription();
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
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
    }

    @Test
    public void test5625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5625");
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
        boolean boolean19 = option9.hasLongOpt();
        java.lang.String str20 = option9.toDeprecatedString();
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
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str20, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test5626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5626");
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
        org.apache.commons.cli.Converter<?, ?> wildcardConverter19 = option9.getConverter();
        char char20 = option9.getValueSeparator();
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
        org.junit.Assert.assertNotNull(wildcardConverter19);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '\000' + "'", char20 == '\000');
    }

    @Test
    public void test5627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5627");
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
        java.lang.String str24 = option9.getSince();
        java.lang.String str25 = option9.getDescription();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes26 = option9.getDeprecated();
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
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes26);
    }

    @Test
    public void test5628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5628");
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
        option9.setArgName("[ Option null hi! Deprecated :: hi! :: class java.lang.String ]");
        char char22 = option9.getValueSeparator();
        boolean boolean23 = option9.isDeprecated();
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
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + '#' + "'", char22 == '#');
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test5629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5629");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        optionGroup0.setRequired(false);
        boolean boolean7 = optionGroup0.isRequired();
        java.lang.String str8 = optionGroup0.getSelected();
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
        org.apache.commons.cli.Converter<?, ?> wildcardConverter25 = option18.getConverter();
        java.lang.String str26 = option18.toString();
        boolean boolean27 = option18.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes28 = option18.getDeprecated();
        java.lang.String[] strArray29 = option18.getValues();
        option18.setDescription("hi!");
        option18.clearValues();
        org.apache.commons.cli.OptionGroup optionGroup33 = optionGroup0.addOption(option18);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection34 = optionGroup33.getOptions();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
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
        org.junit.Assert.assertNotNull(wildcardConverter25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str26, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes28);
        org.junit.Assert.assertNull(strArray29);
        org.junit.Assert.assertNotNull(optionGroup33);
        org.junit.Assert.assertNotNull(optionCollection34);
    }

    @Test
    public void test5630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5630");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        int int15 = option9.getId();
        option9.clearValues();
        boolean boolean17 = option9.hasOptionalArg();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 104 + "'", int15 == 104);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test5631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5631");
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
        org.apache.commons.cli.Option.Builder builder17 = builder7.numberOfArgs((int) (short) 0);
        org.apache.commons.cli.Option.Builder builder19 = builder17.optionalArg(false);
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
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
    }

    @Test
    public void test5632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5632");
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
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder37 = builder35.option("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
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
    public void test5633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5633");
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
        java.lang.String[] strArray21 = option9.getValues();
        java.lang.String str23 = option9.getValue((int) (short) -1);
        boolean boolean24 = option9.hasArgs();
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
        org.junit.Assert.assertNull(strArray21);
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test5634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5634");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("");
        org.apache.commons.cli.Option.Builder builder11 = builder9.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder13 = builder9.longOpt("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder15 = builder9.hasArg(false);
        org.apache.commons.cli.Option.Builder builder17 = builder9.hasArg(false);
        org.apache.commons.cli.Option.Builder builder19 = builder9.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
    }

    @Test
    public void test5635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5635");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("");
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArg(true);
        org.apache.commons.cli.Option.Builder builder12 = builder4.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder14 = builder4.option("Option 'null''[--hi! []]': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''[--hi! []]': Deprecated' contains an illegal character : ' '.");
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
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test5636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5636");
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
        boolean boolean25 = option9.hasValueSeparator();
        java.lang.String str27 = option9.getValue(91);
        int int28 = option9.getId();
        boolean boolean29 = option9.hasLongOpt();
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
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 104 + "'", int28 == 104);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test5637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5637");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder6 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder4.hasArg(false);
        org.apache.commons.cli.Option.Builder builder10 = builder8.optionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test5638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5638");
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
        boolean boolean25 = option9.hasOptionalArg();
        boolean boolean26 = option9.hasValueSeparator();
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
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test5639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5639");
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
        java.lang.String str16 = option9.getArgName();
        java.lang.String str17 = option9.getSince();
        option9.setRequired(false);
        boolean boolean20 = option9.isValuesEmpty();
        option9.setArgName("");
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test5640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5640");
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
        option9.clearValues();
        boolean boolean19 = option9.hasArgName();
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
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test5641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5641");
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
        java.lang.String str28 = option9.getLongOpt();
        int int29 = option9.getId();
        boolean boolean30 = option9.hasLongOpt();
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
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "hi!" + "'", str28, "hi!");
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 104 + "'", int29 == 104);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test5642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5642");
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
        boolean boolean32 = option9.isDeprecated();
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
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test5643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5643");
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
        java.lang.String str18 = option9.toDeprecatedString();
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
        org.junit.Assert.assertNotNull(wildcardConverter16);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str18, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test5644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5644");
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
        option9.setArgName("");
        java.lang.String str29 = option9.getKey();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean31 = option9.addValue("hi!");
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
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "hi!" + "'", str29, "hi!");
    }

    @Test
    public void test5645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5645");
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
        option9.setArgName("[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]");
        char char19 = option9.getValueSeparator();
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
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '\000' + "'", char19 == '\000');
    }

    @Test
    public void test5646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5646");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("hi!");
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test5647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5647");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        boolean boolean8 = optionGroup0.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        boolean boolean10 = optionGroup0.isSelected();
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder11.desc("[]");
        org.apache.commons.cli.Option.Builder builder14 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder16 = builder13.argName("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder13.required();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("hi!");
        org.apache.commons.cli.Option option20 = builder19.get();
        org.apache.commons.cli.OptionGroup optionGroup21 = new org.apache.commons.cli.OptionGroup();
        boolean boolean22 = optionGroup21.isSelected();
        boolean boolean23 = optionGroup21.isSelected();
        boolean boolean24 = option20.equals((java.lang.Object) optionGroup21);
        java.lang.String str25 = option20.getDescription();
        java.lang.String str27 = option20.getValue((int) 'a');
        java.lang.String str29 = option20.getValue("");
        java.lang.String str30 = option20.getDescription();
        java.lang.Object obj31 = option20.getType();
        option20.setLongOpt("hi!");
        org.apache.commons.cli.OptionGroup optionGroup34 = optionGroup0.addOption(option20);
        java.util.Collection<java.lang.String> strCollection35 = optionGroup0.getNames();
        boolean boolean36 = optionGroup0.isRequired();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "[]" + "'", str30, "[]");
        org.junit.Assert.assertNotNull(obj31);
        org.junit.Assert.assertEquals(obj31.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj31), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj31), "class java.lang.String");
        org.junit.Assert.assertNotNull(optionGroup34);
        org.junit.Assert.assertNotNull(strCollection35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
    }

    @Test
    public void test5648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5648");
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
        char char21 = option15.getValueSeparator();
        boolean boolean22 = option15.hasArgs();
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
        org.junit.Assert.assertTrue("'" + char21 + "' != '" + '\000' + "'", char21 == '\000');
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test5649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5649");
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
        org.apache.commons.cli.Option.Builder builder23 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder25 = builder23.desc("[]");
        org.apache.commons.cli.Option.Builder builder26 = builder25.deprecated();
        org.apache.commons.cli.Option.Builder builder28 = builder25.argName("[]");
        org.apache.commons.cli.Option.Builder builder30 = builder25.hasArg(true);
        org.apache.commons.cli.Option.Builder builder32 = builder30.desc("hi!");
        boolean boolean33 = option14.equals((java.lang.Object) "hi!");
        boolean boolean34 = option14.hasArgName();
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
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
    }

    @Test
    public void test5650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5650");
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
        boolean boolean14 = option9.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes15 = option9.getDeprecated();
        boolean boolean16 = option9.hasLongOpt();
        java.lang.String str17 = option9.getValue();
        option9.setLongOpt("Option 'null''[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]': Deprecated");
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test5651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5651");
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
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[]" + "'", str22, "[]");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[]" + "'", str24, "[]");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
    }

    @Test
    public void test5652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5652");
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
        boolean boolean15 = option9.acceptsArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option9.getConverter();
        java.lang.String str17 = option9.toString();
        char char18 = option9.getValueSeparator();
        java.lang.String str19 = option9.getKey();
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(wildcardConverter16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str17, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char18 + "' != '" + '\000' + "'", char18 == '\000');
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
    }

    @Test
    public void test5653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5653");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder4 = builder0.desc("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = null;
        org.apache.commons.cli.Option.Builder builder6 = builder4.deprecated(deprecatedAttributes5);
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder9 = builder6.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder12 = builder10.desc("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder15 = builder12.argName("[]");
        org.apache.commons.cli.Option.Builder builder16 = builder12.required();
        org.apache.commons.cli.Option.Builder builder18 = builder16.longOpt("hi!");
        org.apache.commons.cli.Option option19 = builder18.get();
        int int20 = option19.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup21 = new org.apache.commons.cli.OptionGroup();
        optionGroup21.setRequired(false);
        java.lang.String str24 = optionGroup21.getSelected();
        boolean boolean25 = optionGroup21.isRequired();
        boolean boolean26 = optionGroup21.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection27 = optionGroup21.getOptions();
        java.util.Collection<java.lang.String> strCollection28 = optionGroup21.getNames();
        boolean boolean29 = option19.equals((java.lang.Object) strCollection28);
        option19.setDescription("[]");
        java.lang.String str32 = option19.getOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes33 = option19.getDeprecated();
        org.apache.commons.cli.Option.Builder builder34 = builder9.deprecated(deprecatedAttributes33);
        org.apache.commons.cli.Option.Builder builder35 = builder9.hasArgs();
        org.apache.commons.cli.Option.Builder builder36 = builder9.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(option19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(optionCollection27);
        org.junit.Assert.assertNotNull(strCollection28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNull(str32);
        org.junit.Assert.assertNotNull(deprecatedAttributes33);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
    }

    @Test
    public void test5654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5654");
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
        java.lang.String str16 = option9.toString();
        boolean boolean17 = option9.hasLongOpt();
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str16, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test5655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5655");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.getSelected();
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder9.argName("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder9.required();
        org.apache.commons.cli.Option.Builder builder15 = builder13.longOpt("hi!");
        org.apache.commons.cli.Option option16 = builder15.get();
        boolean boolean17 = option16.acceptsArg();
        boolean boolean18 = option16.hasLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes19 = option16.getDeprecated();
        java.lang.String[] strArray20 = option16.getValues();
        boolean boolean21 = option16.hasLongOpt();
        org.apache.commons.cli.OptionGroup optionGroup22 = optionGroup0.addOption(option16);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection23 = optionGroup0.getOptions();
        java.lang.String str24 = optionGroup0.getSelected();
        org.apache.commons.cli.Option.Builder builder25 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder27 = builder25.desc("[]");
        org.apache.commons.cli.Option.Builder builder28 = builder27.deprecated();
        org.apache.commons.cli.Option.Builder builder30 = builder27.argName("[]");
        org.apache.commons.cli.Option.Builder builder31 = builder27.required();
        org.apache.commons.cli.Option.Builder builder33 = builder31.longOpt("hi!");
        org.apache.commons.cli.Option option34 = builder33.get();
        int int35 = option34.getArgs();
        java.lang.String str36 = option34.getArgName();
        option34.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes39 = option34.getDeprecated();
        option34.setLongOpt("");
        java.lang.Object obj42 = option34.getType();
        option34.setLongOpt("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        boolean boolean45 = option34.acceptsArg();
        boolean boolean46 = option34.hasValueSeparator();
        optionGroup0.setSelected(option34);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(option16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes19);
        org.junit.Assert.assertNull(strArray20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(optionGroup22);
        org.junit.Assert.assertNotNull(optionCollection23);
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(option34);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + (-1) + "'", int35 == (-1));
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "[]" + "'", str36, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes39);
        org.junit.Assert.assertNotNull(obj42);
        org.junit.Assert.assertEquals(obj42.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj42), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj42), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
    }

    @Test
    public void test5656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5656");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        java.lang.String str5 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        org.apache.commons.cli.OptionGroup optionGroup7 = new org.apache.commons.cli.OptionGroup();
        optionGroup7.setRequired(false);
        boolean boolean10 = optionGroup7.isSelected();
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder11.desc("[]");
        org.apache.commons.cli.Option.Builder builder14 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder16 = builder13.argName("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder13.required();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("hi!");
        org.apache.commons.cli.Option option20 = builder19.get();
        org.apache.commons.cli.OptionGroup optionGroup21 = new org.apache.commons.cli.OptionGroup();
        boolean boolean22 = optionGroup21.isSelected();
        boolean boolean23 = optionGroup21.isSelected();
        boolean boolean24 = option20.equals((java.lang.Object) optionGroup21);
        java.lang.String str25 = option20.getDescription();
        optionGroup7.setSelected(option20);
        option20.setRequired(true);
        int int29 = option20.getId();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter30 = option20.getConverter();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter31 = option20.getConverter();
        optionGroup0.setSelected(option20);
        optionGroup0.setRequired(false);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(strCollection6);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 104 + "'", int29 == 104);
        org.junit.Assert.assertNotNull(wildcardConverter30);
        org.junit.Assert.assertNotNull(wildcardConverter31);
    }

    @Test
    public void test5657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5657");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder5.required();
        org.apache.commons.cli.Option.Builder builder11 = builder9.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder13 = builder9.since("Option 'null''hi!': Deprecated");
        org.apache.commons.cli.Option.Builder builder15 = builder13.since("Option 'null''[--hi! []]': Deprecated");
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
    }

    @Test
    public void test5658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5658");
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
        boolean boolean24 = option9.hasArgName();
        boolean boolean25 = option9.requiresArg();
        boolean boolean26 = option9.isRequired();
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
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test5659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5659");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        boolean boolean5 = optionGroup0.isRequired();
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder6.desc("[]");
        org.apache.commons.cli.Option.Builder builder9 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder11 = builder8.argName("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder8.required();
        org.apache.commons.cli.Option.Builder builder14 = builder12.longOpt("hi!");
        org.apache.commons.cli.Option option15 = builder14.get();
        int int16 = option15.getArgs();
        int int17 = option15.getId();
        boolean boolean18 = option15.hasValueSeparator();
        java.lang.String str19 = option15.getValue();
        org.apache.commons.cli.OptionGroup optionGroup20 = optionGroup0.addOption(option15);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection21 = optionGroup20.getOptions();
        java.lang.String str22 = optionGroup20.toString();
        boolean boolean23 = optionGroup20.isSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 104 + "'", int17 == 104);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertNotNull(optionGroup20);
        org.junit.Assert.assertNotNull(optionCollection21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[--hi! []]" + "'", str22, "[--hi! []]");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test5660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5660");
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
        java.lang.String str24 = option9.getSince();
        java.lang.String str25 = option9.getDescription();
        option9.setArgs(0);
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
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
    }

    @Test
    public void test5661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5661");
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
        java.lang.String str20 = option13.getKey();
        boolean boolean21 = option13.hasValueSeparator();
        java.lang.String str22 = option13.getValue();
        java.lang.String str23 = option13.getDescription();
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
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
    }

    @Test
    public void test5662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5662");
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 104 + "'", int19 == 104);
    }

    @Test
    public void test5663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5663");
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
        boolean boolean15 = option9.hasArg();
        java.lang.String str16 = option9.getArgName();
        java.lang.String str17 = option9.getSince();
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test5664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5664");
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
        java.lang.String str15 = option9.getArgName();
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
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "[]" + "'", str15, "[]");
    }

    @Test
    public void test5665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5665");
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
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder14 = builder12.desc("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder17 = builder14.argName("[]");
        org.apache.commons.cli.Option.Builder builder18 = builder14.required();
        org.apache.commons.cli.Option.Builder builder20 = builder18.longOpt("hi!");
        org.apache.commons.cli.Option option21 = builder20.get();
        int int22 = option21.getArgs();
        java.lang.String str23 = option21.getArgName();
        option21.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes26 = option21.getDeprecated();
        option21.setLongOpt("");
        option21.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        option21.setDescription("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str33 = option21.getKey();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes34 = option21.getDeprecated();
        java.util.List<java.lang.String> strList35 = option21.getValuesList();
        java.lang.String str36 = option21.getOpt();
        optionGroup0.setSelected(option21);
        boolean boolean38 = option21.hasValueSeparator();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertNotNull(optionCollection10);
        org.junit.Assert.assertNotNull(strCollection11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(option21);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes26);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "" + "'", str33, "");
        org.junit.Assert.assertNotNull(deprecatedAttributes34);
        org.junit.Assert.assertNotNull(strList35);
        org.junit.Assert.assertNull(str36);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
    }

    @Test
    public void test5666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5666");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder8.required();
        org.apache.commons.cli.Option.Builder builder10 = builder8.required();
        org.apache.commons.cli.Option.Builder builder12 = builder8.hasArg(false);
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes16 = null;
        org.apache.commons.cli.Option.Builder builder17 = builder15.deprecated(deprecatedAttributes16);
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder21 = builder19.desc("[]");
        org.apache.commons.cli.Option.Builder builder22 = builder21.deprecated();
        org.apache.commons.cli.Option.Builder builder24 = builder21.argName("[]");
        org.apache.commons.cli.Option.Builder builder25 = builder21.required();
        org.apache.commons.cli.Option.Builder builder27 = builder25.longOpt("hi!");
        org.apache.commons.cli.Option option28 = builder27.get();
        int int29 = option28.getArgs();
        java.lang.String str30 = option28.getArgName();
        option28.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder33 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder35 = builder33.desc("[]");
        org.apache.commons.cli.Option.Builder builder36 = builder35.deprecated();
        org.apache.commons.cli.Option.Builder builder38 = builder35.argName("[]");
        org.apache.commons.cli.Option.Builder builder39 = builder35.required();
        org.apache.commons.cli.Option.Builder builder41 = builder39.longOpt("hi!");
        org.apache.commons.cli.Option option42 = builder41.get();
        int int43 = option42.getArgs();
        java.lang.String[] strArray44 = option42.getValues();
        boolean boolean45 = option28.equals((java.lang.Object) strArray44);
        java.lang.String str46 = option28.toString();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes47 = option28.getDeprecated();
        org.apache.commons.cli.Option.Builder builder48 = builder18.deprecated(deprecatedAttributes47);
        org.apache.commons.cli.Option.Builder builder49 = builder8.deprecated(deprecatedAttributes47);
        org.apache.commons.cli.Option.Builder builder50 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder52 = builder50.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes53 = null;
        org.apache.commons.cli.Option.Builder builder54 = builder52.deprecated(deprecatedAttributes53);
        org.apache.commons.cli.Option.Builder builder55 = builder52.hasArg();
        org.apache.commons.cli.Option.Builder builder57 = builder52.desc("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
        org.apache.commons.cli.OptionGroup optionGroup58 = new org.apache.commons.cli.OptionGroup();
        optionGroup58.setRequired(false);
        optionGroup58.setRequired(true);
        org.apache.commons.cli.Option.Builder builder63 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder65 = builder63.desc("[]");
        org.apache.commons.cli.Option.Builder builder66 = builder65.deprecated();
        org.apache.commons.cli.Option.Builder builder68 = builder65.argName("[]");
        org.apache.commons.cli.Option.Builder builder69 = builder65.required();
        org.apache.commons.cli.Option.Builder builder71 = builder69.longOpt("hi!");
        org.apache.commons.cli.Option option72 = builder71.get();
        int int73 = option72.getArgs();
        java.lang.String str74 = option72.getArgName();
        java.util.List<java.lang.String> strList75 = option72.getValuesList();
        java.lang.String str76 = option72.getValue();
        boolean boolean77 = option72.requiresArg();
        optionGroup58.setSelected(option72);
        java.lang.String str79 = option72.getDescription();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes80 = option72.getDeprecated();
        org.apache.commons.cli.Option.Builder builder81 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder83 = builder81.desc("[]");
        org.apache.commons.cli.Option.Builder builder84 = builder83.deprecated();
        org.apache.commons.cli.Option.Builder builder86 = builder83.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder88 = builder83.desc("");
        org.apache.commons.cli.Option.Builder builder89 = builder83.hasArg();
        boolean boolean90 = option72.equals((java.lang.Object) builder89);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes91 = option72.getDeprecated();
        org.apache.commons.cli.Option.Builder builder92 = builder52.deprecated(deprecatedAttributes91);
        org.apache.commons.cli.Option.Builder builder93 = builder8.deprecated(deprecatedAttributes91);
        org.apache.commons.cli.Option.Builder builder95 = builder8.numberOfArgs(91);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(option28);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + (-1) + "'", int29 == (-1));
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "[]" + "'", str30, "[]");
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(option42);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + (-1) + "'", int43 == (-1));
        org.junit.Assert.assertNull(strArray44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str46, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(deprecatedAttributes47);
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(builder57);
        org.junit.Assert.assertNotNull(builder63);
        org.junit.Assert.assertNotNull(builder65);
        org.junit.Assert.assertNotNull(builder66);
        org.junit.Assert.assertNotNull(builder68);
        org.junit.Assert.assertNotNull(builder69);
        org.junit.Assert.assertNotNull(builder71);
        org.junit.Assert.assertNotNull(option72);
        org.junit.Assert.assertTrue("'" + int73 + "' != '" + (-1) + "'", int73 == (-1));
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "[]" + "'", str74, "[]");
        org.junit.Assert.assertNotNull(strList75);
        org.junit.Assert.assertNull(str76);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertEquals("'" + str79 + "' != '" + "[]" + "'", str79, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes80);
        org.junit.Assert.assertNotNull(builder81);
        org.junit.Assert.assertNotNull(builder83);
        org.junit.Assert.assertNotNull(builder84);
        org.junit.Assert.assertNotNull(builder86);
        org.junit.Assert.assertNotNull(builder88);
        org.junit.Assert.assertNotNull(builder89);
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + false + "'", boolean90 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes91);
        org.junit.Assert.assertNotNull(builder92);
        org.junit.Assert.assertNotNull(builder93);
        org.junit.Assert.assertNotNull(builder95);
    }

    @Test
    public void test5667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5667");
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
        java.lang.String str35 = option9.getSince();
        option9.setValueSeparator('#');
        option9.setDescription("");
        boolean boolean40 = option9.isRequired();
        java.lang.Object obj41 = option9.clone();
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
        org.junit.Assert.assertNull(str35);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertNotNull(obj41);
        org.junit.Assert.assertEquals(obj41.toString(), "[ Option null hi! Deprecated ::  :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj41), "[ Option null hi! Deprecated ::  :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj41), "[ Option null hi! Deprecated ::  :: class java.lang.String ]");
    }

    @Test
    public void test5668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5668");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder4 = builder0.hasArgs();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = null;
        org.apache.commons.cli.Option.Builder builder6 = builder0.deprecated(deprecatedAttributes5);
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("Option 'null''hi!': Deprecated");
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder11.argName("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder11.required();
        org.apache.commons.cli.Option.Builder builder17 = builder15.longOpt("hi!");
        org.apache.commons.cli.Option option18 = builder17.get();
        boolean boolean19 = option18.acceptsArg();
        boolean boolean20 = option18.hasLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes21 = option18.getDeprecated();
        option18.clearValues();
        java.lang.String str24 = option18.getValue("hi!");
        java.lang.String str25 = option18.getSince();
        option18.setDescription("Option 'null''': Deprecated");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes28 = option18.getDeprecated();
        org.apache.commons.cli.Option.Builder builder29 = builder6.deprecated(deprecatedAttributes28);
        org.apache.commons.cli.Option.Builder builder31 = builder6.longOpt("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(option18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes21);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "hi!" + "'", str24, "hi!");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertNotNull(deprecatedAttributes28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
    }

    @Test
    public void test5669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5669");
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
        java.lang.String str21 = option13.toString();
        java.lang.String str22 = option13.getValue();
        boolean boolean23 = option13.requiresArg();
        java.lang.String str24 = option13.getDescription();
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str21, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[]" + "'", str24, "[]");
    }

    @Test
    public void test5670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5670");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder4.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test5671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5671");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ] Deprecated [ARG] :: [] :: class java.lang.String ]", false, "[ Option null hi! Deprecated[ARG...] :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5672");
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
        java.lang.String str16 = option9.getArgName();
        java.lang.String str17 = option9.getSince();
        option9.setRequired(false);
        boolean boolean20 = option9.requiresArg();
        java.lang.String str21 = option9.getArgName();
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
    }

    @Test
    public void test5673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5673");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder11 = builder9.longOpt("hi!");
        org.apache.commons.cli.Option.Builder builder12 = builder9.valueSeparator();
        org.apache.commons.cli.Option option13 = builder9.get();
        java.lang.Object obj14 = option13.clone();
        boolean boolean15 = option13.isDeprecated();
        boolean boolean16 = option13.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(option13);
        org.junit.Assert.assertNotNull(obj14);
        org.junit.Assert.assertEquals(obj14.toString(), "[ Option null hi! Deprecated [ARG] :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj14), "[ Option null hi! Deprecated [ARG] :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj14), "[ Option null hi! Deprecated [ARG] :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test5674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5674");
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
        boolean boolean23 = option9.hasArg();
        java.lang.Object obj24 = option9.clone();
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
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(obj24);
        org.junit.Assert.assertEquals(obj24.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj24), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj24), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test5675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5675");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder4 = builder0.hasArgs();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = null;
        org.apache.commons.cli.Option.Builder builder6 = builder0.deprecated(deprecatedAttributes5);
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("Option 'null''hi!': Deprecated");
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder11.argName("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder11.required();
        org.apache.commons.cli.Option.Builder builder17 = builder15.longOpt("hi!");
        org.apache.commons.cli.Option option18 = builder17.get();
        boolean boolean19 = option18.acceptsArg();
        boolean boolean20 = option18.hasLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes21 = option18.getDeprecated();
        option18.clearValues();
        java.lang.String str24 = option18.getValue("hi!");
        java.lang.String str25 = option18.getSince();
        option18.setDescription("Option 'null''': Deprecated");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes28 = option18.getDeprecated();
        org.apache.commons.cli.Option.Builder builder29 = builder6.deprecated(deprecatedAttributes28);
        org.apache.commons.cli.Option.Builder builder30 = builder6.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(option18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes21);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "hi!" + "'", str24, "hi!");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertNotNull(deprecatedAttributes28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
    }

    @Test
    public void test5676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5676");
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
        java.util.List<java.lang.String> strList16 = option9.getValuesList();
        boolean boolean17 = option9.acceptsArg();
        option9.setArgName("[ Option null hi! Deprecated[ARG...] :: [] :: class org.apache.commons.cli.OptionGroup ]");
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("Option 'null''[ Option null  Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ]': Deprecated");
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(obj13);
        org.junit.Assert.assertEquals(obj13.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj13), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj13), "class java.lang.String");
        org.junit.Assert.assertNotNull(strList16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test5677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5677");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]", "[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5678");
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
        int int17 = option9.getId();
        java.lang.String[] strArray18 = option9.getValues();
        option9.setLongOpt("[ Option null hi! Deprecated :: hi! :: class java.lang.String ]");
        org.apache.commons.cli.Converter<?, ?> wildcardConverter21 = option9.getConverter();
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
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 104 + "'", int17 == 104);
        org.junit.Assert.assertNull(strArray18);
        org.junit.Assert.assertNotNull(wildcardConverter21);
    }

    @Test
    public void test5679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5679");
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
        option9.setValueSeparator(' ');
        java.lang.Object obj36 = option9.getType();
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
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNull(strArray32);
        org.junit.Assert.assertNotNull(wildcardConverter33);
        org.junit.Assert.assertNotNull(obj36);
        org.junit.Assert.assertEquals(obj36.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj36), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj36), "class java.lang.String");
    }

    @Test
    public void test5680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5680");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes31 = option9.getDeprecated();
        java.lang.String str32 = option9.getDescription();
        boolean boolean33 = option9.isDeprecated();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "[]" + "'", str32, "[]");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test5681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5681");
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
        java.lang.String str14 = option9.getValue((int) (byte) 10);
        java.lang.String str15 = option9.getLongOpt();
        java.lang.String str16 = option9.toDeprecatedString();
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str16, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test5682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5682");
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
        java.lang.String str17 = option9.getValue();
        java.lang.String str18 = option9.toString();
        boolean boolean19 = option9.isDeprecated();
        java.lang.String str20 = option9.getKey();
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
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str18, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
    }

    @Test
    public void test5683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5683");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        boolean boolean6 = optionGroup0.isSelected();
        java.lang.String str7 = optionGroup0.getSelected();
        boolean boolean8 = optionGroup0.isRequired();
        java.lang.String str9 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection10 = optionGroup0.getNames();
        optionGroup0.setRequired(true);
        org.apache.commons.cli.OptionGroup optionGroup13 = new org.apache.commons.cli.OptionGroup();
        optionGroup13.setRequired(false);
        boolean boolean16 = optionGroup13.isSelected();
        org.apache.commons.cli.Option.Builder builder17 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder19 = builder17.desc("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder19.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder19.argName("[]");
        org.apache.commons.cli.Option.Builder builder23 = builder19.required();
        org.apache.commons.cli.Option.Builder builder25 = builder23.longOpt("hi!");
        org.apache.commons.cli.Option option26 = builder25.get();
        int int27 = option26.getArgs();
        boolean boolean28 = option26.hasValueSeparator();
        java.lang.String str30 = option26.getValue("hi!");
        int int31 = option26.getId();
        option26.setArgName("");
        optionGroup13.setSelected(option26);
        option26.setArgs((int) (short) 1);
        boolean boolean37 = option26.hasArgName();
        option26.setDescription("hi!");
        boolean boolean40 = option26.hasOptionalArg();
        boolean boolean41 = option26.isRequired();
        org.apache.commons.cli.OptionGroup optionGroup42 = optionGroup0.addOption(option26);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNotNull(strCollection10);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(option26);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + (-1) + "'", int27 == (-1));
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "hi!" + "'", str30, "hi!");
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 104 + "'", int31 == 104);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(optionGroup42);
    }

    @Test
    public void test5684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5684");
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
        boolean boolean32 = option9.hasLongOpt();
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
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test5685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5685");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder9.longOpt("[ Option null  Deprecated[ARG...] :: [] :: class org.apache.commons.cli.OptionGroup ]");
        org.apache.commons.cli.Option.Builder builder15 = builder13.desc("");
        org.apache.commons.cli.Option.Builder builder16 = builder15.valueSeparator();
        org.apache.commons.cli.Option.Builder builder18 = builder16.required(true);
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
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
    }

    @Test
    public void test5686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5686");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArg();
        org.apache.commons.cli.Option.Builder builder12 = builder10.valueSeparator('\000');
        org.apache.commons.cli.Option.Builder builder14 = builder12.optionalArg(false);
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
    public void test5687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5687");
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
        boolean boolean28 = option9.acceptsArg();
        boolean boolean29 = option9.acceptsArg();
        option9.setArgs((int) '4');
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
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test5688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5688");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.since("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.required(true);
        org.apache.commons.cli.Option.Builder builder12 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder9.optionalArg(false);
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
    }

    @Test
    public void test5689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5689");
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
        boolean boolean16 = option9.hasLongOpt();
        java.lang.Class<?> wildcardClass17 = option9.getClass();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test5690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5690");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("hi!");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder11 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder13 = builder11.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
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
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test5691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5691");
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
        org.apache.commons.cli.Option.Builder builder17 = builder14.valueSeparator();
        org.apache.commons.cli.Option.Builder builder19 = builder17.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder21 = builder19.argName("[--hi! hi!]");
        org.apache.commons.cli.Option.Builder builder22 = builder21.deprecated();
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
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
    }

    @Test
    public void test5692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5692");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder7 = builder5.valueSeparator();
        org.apache.commons.cli.Option.Builder builder8 = builder5.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test5693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5693");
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
        java.lang.String[] strArray32 = option9.getValues();
        option9.setRequired(true);
        java.lang.Object obj35 = option9.getType();
        option9.clearValues();
        java.lang.String str38 = option9.getValue((int) ' ');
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
        org.junit.Assert.assertNull(strArray32);
        org.junit.Assert.assertNotNull(obj35);
        org.junit.Assert.assertEquals(obj35.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj35), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj35), "class java.lang.String");
        org.junit.Assert.assertNull(str38);
    }

    @Test
    public void test5694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5694");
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
        boolean boolean21 = option9.hasOptionalArg();
        option9.setOptionalArg(false);
        int int24 = option9.getId();
        java.lang.String str26 = option9.getValue((int) (short) 10);
        java.lang.String str28 = option9.getValue("");
        boolean boolean29 = option9.hasArgs();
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
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 104 + "'", int24 == 104);
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test5695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5695");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]", true, "[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5696");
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
        java.lang.String str13 = optionGroup0.toString();
        java.lang.String str14 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection15 = optionGroup0.getNames();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strCollection12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(strCollection15);
    }

    @Test
    public void test5697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5697");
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
        boolean boolean47 = optionGroup0.isRequired();
        java.lang.String str48 = optionGroup0.toString();
        optionGroup0.setRequired(false);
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
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "[--hi! []]" + "'", str48, "[--hi! []]");
    }

    @Test
    public void test5698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5698");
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
        boolean boolean15 = option9.isDeprecated();
        boolean boolean16 = option9.isValuesEmpty();
        char char17 = option9.getValueSeparator();
        boolean boolean18 = option9.requiresArg();
        java.lang.String str19 = option9.getLongOpt();
        option9.setArgName("[]");
        java.lang.String str22 = option9.getLongOpt();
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + char17 + "' != '" + '\000' + "'", char17 == '\000');
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
    }

    @Test
    public void test5699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5699");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        optionGroup0.setRequired(false);
        boolean boolean7 = optionGroup0.isRequired();
        java.lang.String str8 = optionGroup0.toString();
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
        java.lang.Object obj24 = option18.clone();
        java.lang.Object obj25 = null;
        option18.setType(obj25);
        org.apache.commons.cli.Converter<?, ?> wildcardConverter27 = option18.getConverter();
        org.apache.commons.cli.OptionGroup optionGroup28 = optionGroup0.addOption(option18);
        boolean boolean29 = optionGroup0.isRequired();
        org.apache.commons.cli.Option.Builder builder30 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder32 = builder30.desc("[]");
        org.apache.commons.cli.Option.Builder builder33 = builder32.deprecated();
        org.apache.commons.cli.Option.Builder builder35 = builder32.argName("[]");
        org.apache.commons.cli.Option.Builder builder36 = builder32.required();
        org.apache.commons.cli.Option.Builder builder38 = builder36.longOpt("hi!");
        org.apache.commons.cli.Option option39 = builder38.get();
        int int40 = option39.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup41 = new org.apache.commons.cli.OptionGroup();
        optionGroup41.setRequired(false);
        java.lang.String str44 = optionGroup41.getSelected();
        boolean boolean45 = optionGroup41.isRequired();
        boolean boolean46 = optionGroup41.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection47 = optionGroup41.getOptions();
        java.util.Collection<java.lang.String> strCollection48 = optionGroup41.getNames();
        boolean boolean49 = option39.equals((java.lang.Object) strCollection48);
        option39.setDescription("[]");
        boolean boolean52 = option39.isRequired();
        char char53 = option39.getValueSeparator();
        java.lang.String str55 = option39.getValue("hi!");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes56 = option39.getDeprecated();
        boolean boolean57 = option39.requiresArg();
        option39.setDescription("Option 'null''[ Option null hi! Deprecated :: [] :: class java.lang.String ]': Deprecated");
        optionGroup0.setSelected(option39);
        java.lang.String[] strArray61 = option39.getValues();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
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
        org.junit.Assert.assertNotNull(obj24);
        org.junit.Assert.assertEquals(obj24.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj24), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj24), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(wildcardConverter27);
        org.junit.Assert.assertNotNull(optionGroup28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(option39);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + (-1) + "'", int40 == (-1));
        org.junit.Assert.assertNull(str44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(optionCollection47);
        org.junit.Assert.assertNotNull(strCollection48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + char53 + "' != '" + '\000' + "'", char53 == '\000');
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "hi!" + "'", str55, "hi!");
        org.junit.Assert.assertNotNull(deprecatedAttributes56);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertNull(strArray61);
    }

    @Test
    public void test5700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5700");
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
        int int22 = option9.getId();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter23 = option9.getConverter();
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
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 104 + "'", int22 == 104);
        org.junit.Assert.assertNotNull(wildcardConverter23);
    }

    @Test
    public void test5701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5701");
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
        java.lang.String str17 = option9.getValue((int) (byte) 100);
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
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test5702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5702");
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
        boolean boolean18 = option9.isRequired();
        boolean boolean19 = option9.hasArg();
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test5703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5703");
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
        java.lang.String str18 = option9.getValue((int) '#');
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
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test5704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5704");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        org.apache.commons.cli.Option option6 = null;
        optionGroup0.setSelected(option6);
        boolean boolean8 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection9 = optionGroup0.getNames();
        boolean boolean10 = optionGroup0.isRequired();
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
        org.apache.commons.cli.Option.Builder builder25 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder27 = builder25.desc("[]");
        org.apache.commons.cli.Option.Builder builder28 = builder27.deprecated();
        org.apache.commons.cli.Option.Builder builder30 = builder27.argName("[]");
        org.apache.commons.cli.Option.Builder builder31 = builder27.required();
        org.apache.commons.cli.Option.Builder builder33 = builder31.longOpt("hi!");
        org.apache.commons.cli.Option option34 = builder33.get();
        int int35 = option34.getArgs();
        java.lang.String str36 = option34.getArgName();
        java.util.List<java.lang.String> strList37 = option34.getValuesList();
        java.lang.String str38 = option34.getValue();
        option20.setType((java.lang.Object) str38);
        java.lang.String[] strArray40 = option20.getValues();
        boolean boolean41 = option20.hasOptionalArg();
        boolean boolean42 = option20.isRequired();
        java.lang.Object obj43 = option20.clone();
        int int44 = option20.getArgs();
        option20.setArgName("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
        org.apache.commons.cli.OptionGroup optionGroup47 = optionGroup0.addOption(option20);
        java.lang.String str48 = optionGroup0.toString();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(strCollection9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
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
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(option34);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + (-1) + "'", int35 == (-1));
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "[]" + "'", str36, "[]");
        org.junit.Assert.assertNotNull(strList37);
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertNull(strArray40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(obj43);
        org.junit.Assert.assertEquals(obj43.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj43), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj43), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + (-1) + "'", int44 == (-1));
        org.junit.Assert.assertNotNull(optionGroup47);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "[--hi! []]" + "'", str48, "[--hi! []]");
    }

    @Test
    public void test5705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5705");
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
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String str25 = option23.getArgName();
        option23.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder28 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder30 = builder28.desc("[]");
        org.apache.commons.cli.Option.Builder builder31 = builder30.deprecated();
        org.apache.commons.cli.Option.Builder builder33 = builder30.argName("[]");
        org.apache.commons.cli.Option.Builder builder34 = builder30.required();
        org.apache.commons.cli.Option.Builder builder36 = builder34.longOpt("hi!");
        org.apache.commons.cli.Option option37 = builder36.get();
        int int38 = option37.getArgs();
        java.lang.String[] strArray39 = option37.getValues();
        boolean boolean40 = option23.equals((java.lang.Object) strArray39);
        java.lang.String str41 = option23.toString();
        int int42 = option23.getId();
        org.apache.commons.cli.OptionGroup optionGroup43 = optionGroup10.addOption(option23);
        java.lang.String str44 = optionGroup10.getSelected();
        java.lang.String str45 = optionGroup10.getSelected();
        org.apache.commons.cli.Option.Builder builder46 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder48 = builder46.desc("[]");
        org.apache.commons.cli.Option.Builder builder49 = builder48.deprecated();
        org.apache.commons.cli.Option.Builder builder51 = builder48.argName("[]");
        org.apache.commons.cli.Option.Builder builder52 = builder48.required();
        org.apache.commons.cli.Option.Builder builder54 = builder52.longOpt("hi!");
        org.apache.commons.cli.Option option55 = builder54.get();
        int int56 = option55.getArgs();
        boolean boolean57 = option55.hasValueSeparator();
        java.lang.String str59 = option55.getValue("hi!");
        java.lang.String[] strArray60 = option55.getValues();
        option55.setArgName("[]");
        boolean boolean63 = option55.isDeprecated();
        option55.setDescription("Option 'null''': Deprecated");
        optionGroup10.setSelected(option55);
        option55.setOptionalArg(false);
        boolean boolean69 = option55.hasOptionalArg();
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
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(option37);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + (-1) + "'", int38 == (-1));
        org.junit.Assert.assertNull(strArray39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str41, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 104 + "'", int42 == 104);
        org.junit.Assert.assertNotNull(optionGroup43);
        org.junit.Assert.assertNull(str44);
        org.junit.Assert.assertNull(str45);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(option55);
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + (-1) + "'", int56 == (-1));
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "hi!" + "'", str59, "hi!");
        org.junit.Assert.assertNull(strArray60);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
    }

    @Test
    public void test5706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5706");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder8.required();
        org.apache.commons.cli.Option.Builder builder10 = builder8.required();
        org.apache.commons.cli.Option.Builder builder12 = builder8.hasArg(false);
        org.apache.commons.cli.Option.Builder builder13 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder15 = builder13.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes16 = null;
        org.apache.commons.cli.Option.Builder builder17 = builder15.deprecated(deprecatedAttributes16);
        org.apache.commons.cli.Option.Builder builder18 = builder17.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder21 = builder19.desc("[]");
        org.apache.commons.cli.Option.Builder builder22 = builder21.deprecated();
        org.apache.commons.cli.Option.Builder builder24 = builder21.argName("[]");
        org.apache.commons.cli.Option.Builder builder25 = builder21.required();
        org.apache.commons.cli.Option.Builder builder27 = builder25.longOpt("hi!");
        org.apache.commons.cli.Option option28 = builder27.get();
        int int29 = option28.getArgs();
        java.lang.String str30 = option28.getArgName();
        option28.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder33 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder35 = builder33.desc("[]");
        org.apache.commons.cli.Option.Builder builder36 = builder35.deprecated();
        org.apache.commons.cli.Option.Builder builder38 = builder35.argName("[]");
        org.apache.commons.cli.Option.Builder builder39 = builder35.required();
        org.apache.commons.cli.Option.Builder builder41 = builder39.longOpt("hi!");
        org.apache.commons.cli.Option option42 = builder41.get();
        int int43 = option42.getArgs();
        java.lang.String[] strArray44 = option42.getValues();
        boolean boolean45 = option28.equals((java.lang.Object) strArray44);
        java.lang.String str46 = option28.toString();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes47 = option28.getDeprecated();
        org.apache.commons.cli.Option.Builder builder48 = builder18.deprecated(deprecatedAttributes47);
        org.apache.commons.cli.Option.Builder builder49 = builder8.deprecated(deprecatedAttributes47);
        org.apache.commons.cli.Option.Builder builder50 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder52 = builder50.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes53 = null;
        org.apache.commons.cli.Option.Builder builder54 = builder52.deprecated(deprecatedAttributes53);
        org.apache.commons.cli.Option.Builder builder55 = builder52.hasArg();
        org.apache.commons.cli.Option.Builder builder57 = builder52.desc("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
        org.apache.commons.cli.OptionGroup optionGroup58 = new org.apache.commons.cli.OptionGroup();
        optionGroup58.setRequired(false);
        optionGroup58.setRequired(true);
        org.apache.commons.cli.Option.Builder builder63 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder65 = builder63.desc("[]");
        org.apache.commons.cli.Option.Builder builder66 = builder65.deprecated();
        org.apache.commons.cli.Option.Builder builder68 = builder65.argName("[]");
        org.apache.commons.cli.Option.Builder builder69 = builder65.required();
        org.apache.commons.cli.Option.Builder builder71 = builder69.longOpt("hi!");
        org.apache.commons.cli.Option option72 = builder71.get();
        int int73 = option72.getArgs();
        java.lang.String str74 = option72.getArgName();
        java.util.List<java.lang.String> strList75 = option72.getValuesList();
        java.lang.String str76 = option72.getValue();
        boolean boolean77 = option72.requiresArg();
        optionGroup58.setSelected(option72);
        java.lang.String str79 = option72.getDescription();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes80 = option72.getDeprecated();
        org.apache.commons.cli.Option.Builder builder81 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder83 = builder81.desc("[]");
        org.apache.commons.cli.Option.Builder builder84 = builder83.deprecated();
        org.apache.commons.cli.Option.Builder builder86 = builder83.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder88 = builder83.desc("");
        org.apache.commons.cli.Option.Builder builder89 = builder83.hasArg();
        boolean boolean90 = option72.equals((java.lang.Object) builder89);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes91 = option72.getDeprecated();
        org.apache.commons.cli.Option.Builder builder92 = builder52.deprecated(deprecatedAttributes91);
        org.apache.commons.cli.Option.Builder builder93 = builder8.deprecated(deprecatedAttributes91);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option94 = builder93.build();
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
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(option28);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + (-1) + "'", int29 == (-1));
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "[]" + "'", str30, "[]");
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(option42);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + (-1) + "'", int43 == (-1));
        org.junit.Assert.assertNull(strArray44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str46, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(deprecatedAttributes47);
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(builder57);
        org.junit.Assert.assertNotNull(builder63);
        org.junit.Assert.assertNotNull(builder65);
        org.junit.Assert.assertNotNull(builder66);
        org.junit.Assert.assertNotNull(builder68);
        org.junit.Assert.assertNotNull(builder69);
        org.junit.Assert.assertNotNull(builder71);
        org.junit.Assert.assertNotNull(option72);
        org.junit.Assert.assertTrue("'" + int73 + "' != '" + (-1) + "'", int73 == (-1));
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "[]" + "'", str74, "[]");
        org.junit.Assert.assertNotNull(strList75);
        org.junit.Assert.assertNull(str76);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertEquals("'" + str79 + "' != '" + "[]" + "'", str79, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes80);
        org.junit.Assert.assertNotNull(builder81);
        org.junit.Assert.assertNotNull(builder83);
        org.junit.Assert.assertNotNull(builder84);
        org.junit.Assert.assertNotNull(builder86);
        org.junit.Assert.assertNotNull(builder88);
        org.junit.Assert.assertNotNull(builder89);
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + false + "'", boolean90 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes91);
        org.junit.Assert.assertNotNull(builder92);
        org.junit.Assert.assertNotNull(builder93);
    }

    @Test
    public void test5707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5707");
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
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder40 = builder10.option("[ Option null hi! Deprecated :: Option 'null''': Deprecated :: class java.lang.String ]");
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
    }

    @Test
    public void test5708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5708");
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
        java.lang.String str16 = option9.getOpt();
        boolean boolean17 = option9.hasArgName();
        java.lang.String str18 = option9.toString();
        java.lang.Object obj19 = option9.getType();
        java.lang.String str20 = option9.getArgName();
        boolean boolean21 = option9.hasLongOpt();
        option9.setValueSeparator('4');
        java.util.List<java.lang.String> strList24 = option9.getValuesList();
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str18, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "class java.lang.String");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[]" + "'", str20, "[]");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(strList24);
    }

    @Test
    public void test5709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5709");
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
        java.lang.String[] strArray21 = option9.getValues();
        char char22 = option9.getValueSeparator();
        boolean boolean23 = option9.acceptsArg();
        java.lang.String str24 = option9.getDescription();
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
        org.junit.Assert.assertNull(strArray21);
        org.junit.Assert.assertTrue("'" + char22 + "' != '" + ' ' + "'", char22 == ' ');
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "hi!" + "'", str24, "hi!");
    }

    @Test
    public void test5710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5710");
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
        boolean boolean15 = option9.hasArg();
        java.lang.String str16 = option9.getArgName();
        boolean boolean17 = option9.hasLongOpt();
        java.lang.String str18 = option9.getArgName();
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
    }

    @Test
    public void test5711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5711");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder5.required();
        org.apache.commons.cli.Option.Builder builder12 = builder10.numberOfArgs((int) (short) 1);
        org.apache.commons.cli.Option.Builder builder14 = builder10.desc("[ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder15 = builder10.required();
        org.apache.commons.cli.Option.Builder builder17 = builder10.hasArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
    }

    @Test
    public void test5712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5712");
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
        org.apache.commons.cli.Option.Builder builder16 = builder14.argName("Option 'null''[ Option null  Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ]': Deprecated");
        org.apache.commons.cli.Option.Builder builder18 = builder16.numberOfArgs(0);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
    }

    @Test
    public void test5713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5713");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder9.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder9.required();
        org.apache.commons.cli.Option.Builder builder14 = builder9.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder16 = builder14.hasArg(false);
        org.apache.commons.cli.Option.Builder builder18 = builder16.numberOfArgs(0);
        org.apache.commons.cli.Option.Builder builder20 = builder16.optionalArg(true);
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
    public void test5714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5714");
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
        java.util.List<java.lang.String> strList30 = option18.getValuesList();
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
        org.junit.Assert.assertNotNull(strList30);
    }

    @Test
    public void test5715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5715");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        java.util.Collection<java.lang.String> strCollection9 = optionGroup0.getNames();
        boolean boolean10 = optionGroup0.isRequired();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test5716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5716");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated [ARG] :: hi! :: class java.lang.String ]", "Option 'null''[--hi! []]': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5717");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        java.lang.String str6 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection8 = optionGroup0.getNames();
        boolean boolean9 = optionGroup0.isSelected();
        boolean boolean10 = optionGroup0.isSelected();
        java.lang.String str11 = optionGroup0.toString();
        java.lang.String str12 = optionGroup0.toString();
        boolean boolean13 = optionGroup0.isSelected();
        optionGroup0.setRequired(true);
        java.lang.String str16 = optionGroup0.getSelected();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertNotNull(strCollection8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test5718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5718");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes23 = option16.getDeprecated();
        java.util.List<java.lang.String> strList24 = option16.getValuesList();
        java.lang.Object obj25 = option16.clone();
        option16.setValueSeparator('#');
        boolean boolean28 = option16.hasLongOpt();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes23);
        org.junit.Assert.assertNotNull(strList24);
        org.junit.Assert.assertNotNull(obj25);
        org.junit.Assert.assertEquals(obj25.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj25), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj25), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
    }

    @Test
    public void test5719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5719");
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
        option9.setValueSeparator('#');
        java.util.List<java.lang.String> strList21 = option9.getValuesList();
        option9.setArgs((int) (short) 100);
        java.lang.String str24 = option9.getArgName();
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
        org.junit.Assert.assertNotNull(strList21);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[]" + "'", str24, "[]");
    }

    @Test
    public void test5720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5720");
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
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes23 = option14.getDeprecated();
        option14.setArgs(32);
        boolean boolean26 = option14.hasOptionalArg();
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
        org.junit.Assert.assertNotNull(deprecatedAttributes23);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test5721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5721");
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
        char char26 = option9.getValueSeparator();
        java.lang.String str27 = option9.getDescription();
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
        org.junit.Assert.assertTrue("'" + char26 + "' != '" + '\000' + "'", char26 == '\000');
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
    }

    @Test
    public void test5722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5722");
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
        java.lang.Object obj40 = option19.clone();
        java.lang.Object obj41 = option19.getType();
        int int42 = option19.getArgs();
        boolean boolean43 = option19.hasLongOpt();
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
        org.junit.Assert.assertNotNull(obj40);
        org.junit.Assert.assertEquals(obj40.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj40), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj40), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(obj41);
        org.junit.Assert.assertEquals(obj41.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj41), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj41), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + (-1) + "'", int42 == (-1));
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
    }

    @Test
    public void test5723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5723");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder7.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder14 = builder7.longOpt("[ Option null hi! Deprecated :: hi! :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[ Option null [] Deprecated :: [--hi! []] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder17 = builder14.hasArg();
        org.apache.commons.cli.Option.Builder builder19 = builder14.numberOfArgs((int) (byte) 10);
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
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
    }

    @Test
    public void test5724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5724");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        boolean boolean4 = optionGroup0.isSelected();
        boolean boolean5 = optionGroup0.isRequired();
        boolean boolean6 = optionGroup0.isRequired();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test5725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5725");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        boolean boolean8 = optionGroup0.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        boolean boolean10 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        java.lang.String str13 = optionGroup0.toString();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
    }

    @Test
    public void test5726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5726");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        boolean boolean5 = optionGroup0.isRequired();
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder6.desc("[]");
        org.apache.commons.cli.Option.Builder builder9 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder11 = builder8.argName("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder8.required();
        org.apache.commons.cli.Option.Builder builder14 = builder12.longOpt("hi!");
        org.apache.commons.cli.Option option15 = builder14.get();
        int int16 = option15.getArgs();
        int int17 = option15.getId();
        boolean boolean18 = option15.hasValueSeparator();
        java.lang.String str19 = option15.getValue();
        org.apache.commons.cli.OptionGroup optionGroup20 = optionGroup0.addOption(option15);
        int int21 = option15.getArgs();
        java.lang.String str22 = option15.getKey();
        boolean boolean23 = option15.acceptsArg();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 104 + "'", int17 == 104);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertNotNull(optionGroup20);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test5727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5727");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder4 = builder0.desc("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = null;
        org.apache.commons.cli.Option.Builder builder6 = builder4.deprecated(deprecatedAttributes5);
        org.apache.commons.cli.Option.Builder builder8 = builder4.argName("hi!");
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
        java.lang.String str31 = option18.getOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes32 = option18.getDeprecated();
        org.apache.commons.cli.Option.Builder builder33 = builder4.deprecated(deprecatedAttributes32);
        org.apache.commons.cli.Option.Builder builder35 = builder33.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder36 = builder35.valueSeparator();
        org.apache.commons.cli.Option.Builder builder37 = builder35.deprecated();
        org.apache.commons.cli.Option.Builder builder38 = builder37.hasArgs();
        org.apache.commons.cli.Option.Builder builder40 = builder37.valueSeparator('4');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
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
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(optionCollection26);
        org.junit.Assert.assertNotNull(strCollection27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNotNull(deprecatedAttributes32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
    }

    @Test
    public void test5728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5728");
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
        boolean boolean14 = option9.hasArg();
        boolean boolean15 = option9.hasOptionalArg();
        java.lang.String str16 = option9.getValue();
        option9.setDescription("Option 'null''': Deprecated");
        option9.setOptionalArg(true);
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test5729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5729");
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
        java.lang.String str32 = option9.getValue("[ Option null [] Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str33 = option9.toDeprecatedString();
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
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "[ Option null [] Deprecated :: [] :: class java.lang.String ]" + "'", str32, "[ Option null [] Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str33, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test5730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5730");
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
        option14.setValueSeparator(' ');
        boolean boolean25 = option14.hasLongOpt();
        boolean boolean26 = option14.requiresArg();
        java.lang.String str27 = option14.getDescription();
        option14.clearValues();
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
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
    }

    @Test
    public void test5731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5731");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null [ Option null [ Option null hi! Deprecated ::  :: class java.lang.String ] Deprecated :: [] :: class java.lang.String ] Deprecated :: [] :: class java.lang.String ]", false, "[ Option null [] Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5732");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("Option 'null''[]': Deprecated", "[ Option null hi! Deprecated :: Option 'null''hi!': Deprecated :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''[]': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5733");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        boolean boolean8 = optionGroup0.isSelected();
        java.lang.String str9 = optionGroup0.getSelected();
        java.lang.String str10 = optionGroup0.toString();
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
        boolean boolean25 = option20.hasOptionalArg();
        java.lang.String str26 = option20.getArgName();
        optionGroup0.setSelected(option20);
        java.lang.String str28 = option20.toDeprecatedString();
        boolean boolean29 = option20.hasLongOpt();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "[]" + "'", str10, "[]");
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
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "[]" + "'", str26, "[]");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str28, "Option 'null''hi!': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test5734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5734");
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
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder15 = builder12.hasArg(false);
        org.apache.commons.cli.Option.Builder builder17 = builder12.required(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option18 = builder17.get();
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
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
    }

    @Test
    public void test5735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5735");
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
        boolean boolean21 = option9.hasValueSeparator();
        boolean boolean22 = option9.hasValueSeparator();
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test5736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5736");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        option9.setValueSeparator(' ');
        java.lang.String str13 = option9.getDescription();
        java.lang.String str14 = option9.getKey();
        java.lang.Object obj15 = option9.clone();
        boolean boolean16 = option9.hasLongOpt();
        java.lang.String str17 = option9.toDeprecatedString();
        int int18 = option9.getArgs();
        char char19 = option9.getValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str17, "Option 'null''hi!': Deprecated");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + ' ' + "'", char19 == ' ');
    }

    @Test
    public void test5737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5737");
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
        boolean boolean17 = option9.isDeprecated();
        java.lang.String str18 = option9.getValue();
        java.lang.String str20 = option9.getValue(0);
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(str20);
    }

    @Test
    public void test5738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5738");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder9.argName("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder9.required();
        org.apache.commons.cli.Option.Builder builder15 = builder13.longOpt("hi!");
        org.apache.commons.cli.Option option16 = builder15.get();
        int int17 = option16.getArgs();
        java.lang.String str18 = option16.getArgName();
        java.lang.String str19 = option16.getDescription();
        java.lang.String str20 = option16.toDeprecatedString();
        java.lang.String str21 = option16.toDeprecatedString();
        boolean boolean22 = option16.hasArg();
        optionGroup0.setSelected(option16);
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
        java.lang.String str45 = option33.getValue(104);
        option33.clearValues();
        int int47 = option33.getArgs();
        java.lang.String str48 = option33.getLongOpt();
        optionGroup0.setSelected(option33);
        boolean boolean50 = optionGroup0.isRequired();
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
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[]" + "'", str19, "[]");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str20, "Option 'null''hi!': Deprecated");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str21, "Option 'null''hi!': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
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
        org.junit.Assert.assertNull(str45);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + (-1) + "'", int47 == (-1));
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "hi!" + "'", str48, "hi!");
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
    }

    @Test
    public void test5739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5739");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder8 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = builder5.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test5740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5740");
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
        java.lang.String str19 = option9.getArgName();
        option9.setArgName("hi!");
        boolean boolean22 = option9.hasArgName();
        java.lang.String str23 = option9.getValue();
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
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[]" + "'", str19, "[]");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNull(str23);
    }

    @Test
    public void test5741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5741");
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
        boolean boolean21 = option9.isRequired();
        boolean boolean22 = option9.hasOptionalArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes23 = option9.getDeprecated();
        boolean boolean24 = option9.isValuesEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test5742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5742");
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
        boolean boolean22 = option9.hasArgName();
        java.lang.String str23 = option9.getArgName();
        option9.setArgName("[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]");
        boolean boolean26 = option9.isRequired();
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("Option 'null''[ Option null  Deprecated :: [ Option null hi! Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ]': Deprecated");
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
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
    }

    @Test
    public void test5743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5743");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: [ Option null [ Option null hi! Deprecated :: [] :: class java.lang.String ] Deprecated :: [] :: class java.lang.String ] :: class java.lang.String ]", true, "[ Option null hi! Deprecated :: [] :: class org.apache.commons.cli.Option$Builder ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5744");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(false);
        org.apache.commons.cli.Option.Builder builder6 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder2.hasArg(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder10 = builder2.option("Option 'null''[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''[ Option null hi! Deprecated[ARG...] :: [] :: class java.lang.String ]': Deprecated' contains an illegal character : ' '.");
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
    public void test5745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest11.test5745");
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
        java.lang.String str14 = option9.getValue((int) '\000');
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder17 = builder15.desc("[]");
        org.apache.commons.cli.Option.Builder builder18 = builder17.deprecated();
        org.apache.commons.cli.Option.Builder builder20 = builder17.required(false);
        org.apache.commons.cli.Option.Builder builder22 = builder17.hasArg(false);
        org.apache.commons.cli.Option.Builder builder24 = builder17.hasArg(true);
        org.apache.commons.cli.Option.Builder builder25 = builder24.deprecated();
        boolean boolean26 = option9.equals((java.lang.Object) builder24);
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
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }
}

