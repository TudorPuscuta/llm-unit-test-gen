package it.unife.llmtestgen;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Avvio dei programmi esterni (Maven, git, Randoop), prima ripetuto in MavenRunner, EnvInfo e RandoopRun.
 * L'output (standard output ed errori insieme) si legge in un thread a parte, per non bloccare il processo
 * quando il buffer si riempie; dopo timeoutSec il processo viene fermato.
 */
final class Processes {

    /** Esito: output completo, true se fermato per il tempo massimo, codice di uscita (-1 se fermato), durata. */
    record Result(String output, boolean timedOut, int exitCode, long millis) {}

    private Processes() {}

    /** Su Windows i comandi come mvn sono file .cmd e vanno lanciati tramite "cmd /c". */
    static List<String> withShell(List<String> cmd) {
        List<String> out = new ArrayList<>();
        if (System.getProperty("os.name").toLowerCase().contains("win")) { out.add("cmd"); out.add("/c"); }
        out.addAll(cmd);
        return out;
    }

    /** Lancia il comando nella cartella dir (null = cartella corrente) e aspetta al massimo timeoutSec secondi. */
    static Result run(List<String> cmd, Path dir, int timeoutSec) throws IOException, InterruptedException {
        ProcessBuilder pb = new ProcessBuilder(cmd).redirectErrorStream(true);
        if (dir != null) pb.directory(dir.toFile());
        long t0 = System.currentTimeMillis();
        Process p = pb.start();
        var buf = new ByteArrayOutputStream();
        Thread reader = new Thread(() -> { try { p.getInputStream().transferTo(buf); } catch (IOException ignored) {} });
        reader.start();
        boolean done = p.waitFor(timeoutSec, TimeUnit.SECONDS);
        if (!done) p.destroyForcibly().waitFor();
        reader.join(5000);
        return new Result(buf.toString(StandardCharsets.UTF_8), !done, done ? p.exitValue() : -1,
                System.currentTimeMillis() - t0);
    }
}
