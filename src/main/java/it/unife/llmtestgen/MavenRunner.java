package it.unife.llmtestgen;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/** Lancia Maven nella cartella di lavoro, solo sulla classe di test generata. */
public class MavenRunner {

    public record Run(String output, boolean timedOut, long millis) {}

    private final Config cfg;
    public MavenRunner(Config cfg) { this.cfg = cfg; }

    public Run test(Path workspace, String testClass) throws IOException, InterruptedException {
        List<String> cmd = new ArrayList<>();
        boolean windows = System.getProperty("os.name").toLowerCase().contains("win");
        if (windows) { cmd.add("cmd"); cmd.add("/c"); }
        cmd.addAll(List.of(cfg.mvn().split(" ")));
        cmd.addAll(List.of("-B", "-Dtest=" + testClass, "-DfailIfNoTests=false",
                "-Dsurefire.failIfNoSpecifiedTests=false", "test"));
        ProcessBuilder pb = new ProcessBuilder(cmd).directory(workspace.toFile()).redirectErrorStream(true);
        long t0 = System.currentTimeMillis();
        Process p = pb.start();
        // legge l'output in un thread, per non bloccare il processo se il buffer si riempie
        var buf = new java.io.ByteArrayOutputStream();
        Thread reader = new Thread(() -> { try { p.getInputStream().transferTo(buf); } catch (IOException ignored) {} });
        reader.start();
        boolean done = p.waitFor(cfg.mvnTimeoutSec(), TimeUnit.SECONDS);
        if (!done) p.destroyForcibly().waitFor();
        reader.join(5000);
        return new Run(buf.toString(StandardCharsets.UTF_8), !done, System.currentTimeMillis() - t0);
    }
}
