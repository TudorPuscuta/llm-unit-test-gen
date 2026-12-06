package it.unife.llmtestgen;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;

/** Operazioni sui file usate sia dalle prove dei modelli (GenerationRun) sia dal confronto con Randoop (RandoopRun). */
final class FileUtils {

    private FileUtils() {}

    /** Cancella una cartella con tutto il contenuto; true se non resta nulla (anche se la cartella non c'era). */
    static boolean deleteTree(Path root) {
        if (!Files.exists(root)) return true;
        boolean ok = true;
        try (var s = Files.walk(root)) {
            for (Path p : s.sorted(Comparator.reverseOrder()).toList()) {
                try { Files.delete(p); } catch (IOException e) { ok = false; }
            }
        } catch (IOException e) {
            return false;
        }
        return ok;
    }

    /** Prima di una misura toglie i report della misura precedente (Surefire, JaCoCo e i dati dell'agente JaCoCo). */
    static void cleanReports(Path target) throws IOException {
        deleteTree(target.resolve("surefire-reports"));
        deleteTree(target.resolve("site").resolve("jacoco"));
        Files.deleteIfExists(target.resolve("jacoco.exec"));
    }
}
