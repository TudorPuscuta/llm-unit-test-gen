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
    }
    private static final Map<String, String> STATIC = new LinkedHashMap<>();
    static {
        for (String s : new String[]{"assertEquals", "assertNotEquals", "assertTrue", "assertFalse", "assertNull",
                "assertNotNull", "assertThrows", "assertSame", "assertNotSame", "assertAll", "assertArrayEquals", "fail"})
            STATIC.put(s, "org.junit.jupiter.api.Assertions." + s);
        for (String s : new String[]{"when", "verify", "times", "never", "any", "anyInt", "anyString", "anyLong",
                "anyList", "eq", "doReturn", "doThrow", "doNothing", "mock", "atLeastOnce", "verifyNoMoreInteractions", "verifyNoInteractions"})
            STATIC.put(s, "org.mockito.Mockito." + s);
        for (String s : new String[]{"any", "anyInt", "anyString", "anyLong", "anyList", "eq"})
            STATIC.put(s, "org.mockito.ArgumentMatchers." + s);
    }

    /** @return codice con gli import mancanti aggiunti; i nomi aggiunti vanno in {@code added} */
    public static String fix(String code, List<String> added) {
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
