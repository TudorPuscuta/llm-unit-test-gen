package it.unife.llmtestgen;

import java.util.*;
import java.util.regex.Pattern;

/**
 * Riparazione deterministica degli import mancanti (idea ripresa dalla fase "rule-based repair" di ChatUniTest),
 * cosi' non si spreca un tentativo del modello per un errore banale.
 */
public class ImportFixer {

    private static final Map<String, String> KNOWN = new LinkedHashMap<>();
    static {
        // simbolo usato (regex) -> import da aggiungere
        KNOWN.put("@Test\\b", "org.junit.jupiter.api.Test");
        KNOWN.put("@BeforeEach\\b", "org.junit.jupiter.api.BeforeEach");
        KNOWN.put("@AfterEach\\b", "org.junit.jupiter.api.AfterEach");
        KNOWN.put("@DisplayName\\b", "org.junit.jupiter.api.DisplayName");
        KNOWN.put("@ExtendWith\\b", "org.junit.jupiter.api.extension.ExtendWith");
        KNOWN.put("MockitoExtension\\b", "org.mockito.junit.jupiter.MockitoExtension");
        KNOWN.put("@Mock\\b", "org.mockito.Mock");
        KNOWN.put("@InjectMocks\\b", "org.mockito.InjectMocks");
        KNOWN.put("\\bArrayList\\b", "java.util.ArrayList");
        KNOWN.put("\\bList\\b", "java.util.List");
        KNOWN.put("\\bMap\\b", "java.util.Map");
        KNOWN.put("\\bOptional\\b", "java.util.Optional");
        KNOWN.put("\\bBigDecimal\\b", "java.math.BigDecimal");
        KNOWN.put("\\bLocalDate\\b", "java.time.LocalDate");
        // v0.6.2: classi JDK comuni che mancavano (prove del 20/11: ChronoUnit e TimeUnit in DurationUtils)
        KNOWN.put("\\bChronoUnit\\b", "java.time.temporal.ChronoUnit");
        KNOWN.put("\\bTimeUnit\\b", "java.util.concurrent.TimeUnit");
        KNOWN.put("\\bDuration\\b", "java.time.Duration");
        KNOWN.put("\\bHashMap\\b", "java.util.HashMap");
        KNOWN.put("\\bHashSet\\b", "java.util.HashSet");
        KNOWN.put("\\bSet\\b", "java.util.Set");
        KNOWN.put("\\bArrays\\b", "java.util.Arrays");
        KNOWN.put("\\bCollections\\b", "java.util.Collections");
        KNOWN.put("\\bCollection\\b", "java.util.Collection");
        KNOWN.put("\\bBigInteger\\b", "java.math.BigInteger");
        // v0.8.1: altre classi JDK comuni (pilota petclinic del 1/12: ParseException e Locale mancanti)
        KNOWN.put("\\bLocale\\b", "java.util.Locale");
        KNOWN.put("\\bParseException\\b", "java.text.ParseException");
        // v0.8.1: classi di Spring usate nei test al posto dei mock (non compaiono negli import della classe testata)
        KNOWN.put("\\bExtendedModelMap\\b", "org.springframework.ui.ExtendedModelMap");
        KNOWN.put("\\bConcurrentModel\\b", "org.springframework.ui.ConcurrentModel");
        KNOWN.put("\\bBeanPropertyBindingResult\\b", "org.springframework.validation.BeanPropertyBindingResult");
        KNOWN.put("\\bMapBindingResult\\b", "org.springframework.validation.MapBindingResult");
        KNOWN.put("\\bRedirectAttributesModelMap\\b", "org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap");
        KNOWN.put("\\bPageImpl\\b", "org.springframework.data.domain.PageImpl");
        KNOWN.put("\\bPageRequest\\b", "org.springframework.data.domain.PageRequest");
    }
    private static final Map<String, String> STATIC = new LinkedHashMap<>();
    static {
        for (String s : new String[]{"assertEquals", "assertNotEquals", "assertTrue", "assertFalse", "assertNull",
                "assertNotNull", "assertThrows", "assertSame", "assertNotSame", "assertAll", "assertArrayEquals", "fail",
                "assertDoesNotThrow", "assertInstanceOf", "assertIterableEquals", "assertTimeout"})
            STATIC.put(s, "org.junit.jupiter.api.Assertions." + s);
        for (String s : new String[]{"when", "verify", "times", "never", "any", "anyInt", "anyString", "anyLong",
                "anyList", "eq", "doReturn", "doThrow", "doNothing", "mock", "atLeastOnce", "verifyNoMoreInteractions", "verifyNoInteractions",
                "lenient", "spy", "atLeast", "atMost", "argThat", "anyDouble", "anyBoolean", "isNull", "notNull"})
            STATIC.put(s, "org.mockito.Mockito." + s);
        for (String s : new String[]{"any", "anyInt", "anyString", "anyLong", "anyList", "eq", "argThat", "anyDouble", "anyBoolean", "isNull", "notNull"})
            STATIC.put(s, "org.mockito.ArgumentMatchers." + s);
    }

    /** v0.4.0: import scritti dal modello nel package sbagliato -> import giusto. */
    private static final Map<String, String> WRONG = new LinkedHashMap<>();
    static {
        WRONG.put("org.mockito.MockitoExtension", "org.mockito.junit.jupiter.MockitoExtension");
        WRONG.put("org.junit.jupiter.api.extension.MockitoExtension", "org.mockito.junit.jupiter.MockitoExtension");
        WRONG.put("org.mockito.junit.MockitoExtension", "org.mockito.junit.jupiter.MockitoExtension");
        WRONG.put("org.junit.jupiter.api.InjectMocks", "org.mockito.InjectMocks");
        WRONG.put("org.junit.jupiter.api.Mock", "org.mockito.Mock");
    }

    /**
     * @return codice con gli import sbagliati corretti e quelli mancanti aggiunti; le modifiche vanno in {@code added}
     *         (le correzioni come "vecchio -> nuovo")
     */
    public static String fix(String code, List<String> added) {
        return fix(code, added, List.of());
    }

    /**
     * v0.8.1: come {@link #fix(String, List)}, ma aggiunge anche gli import della classe testata e delle classi
     * collegate (sourceImports, righe "import a.b.C;") quando il test usa quella classe senza importarla: per esempio
     * Model, BindingResult, Page di Spring o ParseException. Sono import che il modello ha gia' visto nel prompt.
     */
    public static String fix(String code, List<String> added, List<String> sourceImports) {
        for (var w : WRONG.entrySet()) {
            var m = Pattern.compile("(?m)^(\\s*import\\s+)" + Pattern.quote(w.getKey()) + "(\\s*;)").matcher(code);
            if (m.find()) {
                code = m.replaceAll("$1" + w.getValue() + "$2");
                added.add(w.getKey() + " -> " + w.getValue());
            }
        }
        // se dopo la correzione lo stesso import compare due volte, si tiene solo il primo
        StringBuilder dedup = new StringBuilder();
        Set<String> seenImports = new HashSet<>();
        for (String line : code.split("\n", -1)) {
            String t = line.strip();
            if (t.startsWith("import ") && !seenImports.add(t)) continue;
            dedup.append(line).append('\n');
        }
        code = dedup.substring(0, dedup.length() - 1);
        return addMissing(code, added, sourceImports);
    }

    private static String addMissing(String code, List<String> added, List<String> sourceImports) {
        Set<String> have = new HashSet<>();
        var im = Pattern.compile("(?m)^import\\s+(static\\s+)?([\\w.*]+)\\s*;").matcher(code);
        while (im.find()) have.add((im.group(1) != null ? "static " : "") + im.group(2));
        String body = code.replaceAll("(?m)^import .*$", "").replaceAll("(?s)/\\*.*?\\*/|//[^\\n]*", "");

        List<String> toAdd = new ArrayList<>();
        for (var e : KNOWN.entrySet()) {
            String simple = e.getValue().substring(e.getValue().lastIndexOf('.') + 1);
            boolean imported = have.stream().anyMatch(h -> h.equals(e.getValue()) || h.endsWith("." + simple)
                    || (!h.startsWith("static ") && h.equals(e.getValue().substring(0, e.getValue().lastIndexOf('.')) + ".*")));
            if (!imported && Pattern.compile(e.getKey()).matcher(body).find()) toAdd.add(e.getValue());
        }
        // v0.8.1: import della classe testata e delle classi collegate
        Set<String> simpleImported = new HashSet<>();
        for (String h : have) if (!h.startsWith("static ")) simpleImported.add(h.substring(h.lastIndexOf('.') + 1));
        for (String a : toAdd) simpleImported.add(a.substring(a.lastIndexOf('.') + 1));
        for (String line : sourceImports) {
            var sm = Pattern.compile("^\\s*import\\s+([\\w.]+\\.([A-Z]\\w*))\\s*;").matcher(line);
            if (!sm.find()) continue; // static, con * o non valide: si saltano
            String fqn = sm.group(1), simple = sm.group(2);
            if (simpleImported.contains(simple)) continue;
            if (Pattern.compile("\\b" + simple + "\\b").matcher(body).find()) {
                toAdd.add(fqn);
                simpleImported.add(simple);
            }
        }
        for (var e : STATIC.entrySet()) {
            String name = e.getKey();
            boolean used = Pattern.compile("(?<![.\\w])" + name + "\\s*\\(").matcher(body).find();
            boolean imported = have.stream().anyMatch(h -> h.startsWith("static ") && (h.endsWith("." + name)
                    || h.endsWith(".*") && e.getValue().startsWith(h.substring(7, h.length() - 1))));
            boolean already = toAdd.stream().anyMatch(a -> a.startsWith("static ") && a.endsWith("." + name));
            // any/eq/... esistono sia in Mockito che in ArgumentMatchers: preferisce ArgumentMatchers (ultimo inserito)
            if (used && !imported && !already) toAdd.add("static " + e.getValue());
        }
        if (toAdd.isEmpty()) return code;
        added.addAll(toAdd);
        StringBuilder imports = new StringBuilder();
        for (String a : toAdd) imports.append("import ").append(a).append(";\n");
        var pk = Pattern.compile("(?m)^\\s*package\\s+[\\w.]+\\s*;[ \\t]*\\r?\\n").matcher(code);
        if (pk.find()) return code.substring(0, pk.end()) + "\n" + imports + code.substring(pk.end());
        return imports + "\n" + code;
    }
}
