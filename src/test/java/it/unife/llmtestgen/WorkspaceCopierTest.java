package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

/** Copia di lavoro del progetto e aggiunta di mockito-junit-jupiter al pom (WorkspaceCopier). */
class WorkspaceCopierTest {

    @TempDir
    Path dir;

    @Test
    void copiaSenzaTargetEGit() throws Exception {
        Path from = dir.resolve("p"), to = dir.resolve("w");
        Files.createDirectories(from.resolve("src/main/java"));
        Files.createDirectories(from.resolve("target"));
        Files.createDirectories(from.resolve(".git"));
        Files.writeString(from.resolve("src/main/java/A.java"), "class A {}");
        Files.writeString(from.resolve("target/A.class"), "x");
        WorkspaceCopier.copy(from, to);
        assertTrue(Files.exists(to.resolve("src/main/java/A.java")));
        assertFalse(Files.exists(to.resolve("target")));
        assertFalse(Files.exists(to.resolve(".git")));
    }

    @Test
    void aggiungeMockitoJunitJupiterConLaStessaVersione() throws Exception {
        Path pom = dir.resolve("pom.xml");
        Files.writeString(pom, """
                <project>
                  <dependencies>
                    <dependency>
                      <groupId>org.mockito</groupId>
                      <artifactId>mockito-core</artifactId>
                      <version>5.14.2</version>
                      <scope>test</scope>
                    </dependency>
                  </dependencies>
                </project>
                """);
        assertEquals("5.14.2", WorkspaceCopier.addMockitoJunitJupiter(pom));
        String s = Files.readString(pom);
        assertTrue(s.contains("<artifactId>mockito-junit-jupiter</artifactId>\n      <version>5.14.2</version>"));
        assertNull(WorkspaceCopier.addMockitoJunitJupiter(pom), "la seconda volta non serve");
    }
}
