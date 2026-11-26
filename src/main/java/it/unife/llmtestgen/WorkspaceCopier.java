package it.unife.llmtestgen;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Copia il progetto di input in una cartella di lavoro, cosi' l'originale resta intatto. */
public class WorkspaceCopier {

    private static final Set<String> SKIP = Set.of("target", ".git", ".idea", ".vscode", "node_modules", ".gradle", "build");

    /**
     * v0.6.2: se il pom della copia di lavoro usa mockito-core (con versione esplicita) ma non mockito-junit-jupiter,
     * aggiunge mockito-junit-jupiter con la stessa versione, cosi' @ExtendWith(MockitoExtension.class) chiesto dal
     * prompt v4 compila (prove del 20/11: Commons CLI ha solo mockito-core). L'originale non viene toccato.
     * @return la versione aggiunta, oppure null se non serviva o non si poteva fare
     */
    public static String addMockitoJunitJupiter(Path pom) throws IOException {
        if (!Files.exists(pom)) return null;
        String s = Files.readString(pom);
        if (s.contains("<artifactId>mockito-junit-jupiter</artifactId>")) return null;
        Matcher m = Pattern.compile("(?s)([ \\t]*)<dependency>((?:(?!</dependency>).)*?<artifactId>mockito-core</artifactId>(?:(?!</dependency>).)*?)</dependency>").matcher(s);
        while (m.find()) {
            String before = s.substring(0, m.start());
            if (before.lastIndexOf("<dependencyManagement>") > before.lastIndexOf("</dependencyManagement>")) continue;
            Matcher v = Pattern.compile("<version>([^<]+)</version>").matcher(m.group(2));
            if (!v.find()) return null;
            String ind = m.group(1);
            String block = "\n" + ind + "<dependency>\n" + ind + "  <groupId>org.mockito</groupId>\n"
                    + ind + "  <artifactId>mockito-junit-jupiter</artifactId>\n" + ind + "  <version>" + v.group(1) + "</version>\n"
                    + ind + "  <scope>test</scope>\n" + ind + "</dependency>";
            Files.writeString(pom, s.substring(0, m.end()) + block + s.substring(m.end()));
            return v.group(1);
        }
        return null;
    }

    public static void copy(Path from, Path to) throws IOException {
        Files.walkFileTree(from, new SimpleFileVisitor<>() {
            @Override public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes a) throws IOException {
                if (!dir.equals(from) && SKIP.contains(dir.getFileName().toString())) return FileVisitResult.SKIP_SUBTREE;
                Files.createDirectories(to.resolve(from.relativize(dir).toString()));
                return FileVisitResult.CONTINUE;
            }
            @Override public FileVisitResult visitFile(Path f, BasicFileAttributes a) throws IOException {
                Files.copy(f, to.resolve(from.relativize(f).toString()), StandardCopyOption.REPLACE_EXISTING);
                return FileVisitResult.CONTINUE;
            }
        });
    }
}
