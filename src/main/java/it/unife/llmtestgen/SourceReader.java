package it.unife.llmtestgen;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;
import java.util.stream.Stream;

/** Legge la classe da testare, estrae il metodo e trova le classi del progetto che usa. */
public class SourceReader {

    /** related = sorgenti grezzi delle classi del progetto nominate nella classe (usati dai prompt v3). */
    public record Target(String packageName, String className, String classSource,
                         String methodSource, String context, Map<String, String> related) {}

    private static final Pattern PACKAGE = Pattern.compile("^\\s*package\\s+([\\w.]+)\\s*;", Pattern.MULTILINE);
    private static final Pattern IDENT = Pattern.compile("\\b([A-Z][A-Za-z0-9_]*)\\b");

    public Target read(Path project, String sourceFile, String methodName) throws IOException {
        Path file = project.resolve(sourceFile);
        if (!Files.isRegularFile(file)) throw new IOException("File non trovato: " + file);
        String src = Files.readString(file);
        Matcher pm = PACKAGE.matcher(src);
        String pkg = pm.find() ? pm.group(1) : "";
        String cls = file.getFileName().toString().replaceFirst("\\.java$", "");
        String method = extractMethod(src, methodName);
        if (method == null) throw new IOException("Metodo '" + methodName + "' non trovato in " + file.getFileName());
        Map<String, String> related = relatedSources(project, file, src, cls);
        return new Target(pkg, cls, src, method, buildContext(related), related);
    }

    /** Estrae il primo metodo con quel nome (con eventuali annotazioni/javadoc non incluse), contando le graffe. */
    static String extractMethod(String src, String name) {
        Matcher m = Pattern.compile("(?m)^[ \\t]*(?:@\\w+(?:\\([^)]*\\))?\\s+)*(?:(?:public|protected|private|static|final|synchronized|abstract)\\s+)*"
                + "[\\w<>\\[\\],.? ]+\\s+" + Pattern.quote(name) + "\\s*\\(").matcher(src);
        while (m.find()) {
            int open = src.indexOf('{', m.end());
            int semi = src.indexOf(';', m.end());
            if (open < 0 || (semi >= 0 && semi < open)) continue; // dichiarazione senza corpo
            int depth = 0;
            for (int i = open; i < src.length(); i++) {
                char c = src.charAt(i);
                if (c == '{') depth++;
                else if (c == '}' && --depth == 0) return src.substring(m.start(), i + 1).stripLeading();
            }
        }
        return null;
    }

    /** Classi del progetto (stesso albero src/main/java) il cui nome compare nella classe, nell'ordine in cui compaiono. */
    private Map<String, String> relatedSources(Path project, Path self, String src, String cls) throws IOException {
        Path root = project.resolve("src/main/java");
        Map<String, Path> byName = new HashMap<>();
        if (Files.isDirectory(root)) {
            try (Stream<Path> s = Files.walk(root)) {
                s.filter(p -> p.toString().endsWith(".java")).forEach(p ->
                        byName.putIfAbsent(p.getFileName().toString().replaceFirst("\\.java$", ""), p));
            }
        }
        Set<String> seen = new LinkedHashSet<>();
        Matcher m = IDENT.matcher(src.replaceAll("(?s)/\\*.*?\\*/|//[^\\n]*", ""));
        while (m.find()) {
            String n = m.group(1);
            if (!n.equals(cls) && byName.containsKey(n) && !byName.get(n).equals(self)) seen.add(n);
        }
        Map<String, String> out = new LinkedHashMap<>();
        for (String n : seen) out.put(n, Files.readString(byName.get(n)));
        return out;
    }

    /** Contesto dei prompt v1/v2 (invariato): sorgenti delle classi collegate, con limite. */
    private String buildContext(Map<String, String> related) {
        StringBuilder sb = new StringBuilder();
        int budget = 6000; // caratteri: num_ctx e' piccolo
        for (String n : related.keySet()) {
            String code = related.get(n);
            code = code.replaceAll("(?s)/\\*.*?\\*/", "").replaceAll("(?m)^\\s*import .*$\\n?", "").strip();
            if (code.length() > budget) code = code.substring(0, Math.max(0, budget)) + "\n// ... troncato";
            if (budget <= 0) break;
            sb.append("// ").append(n).append(".java\n").append(code).append("\n\n");
            budget -= code.length();
        }
        return sb.length() == 0 ? "(none)" : sb.toString().strip();
    }
}
