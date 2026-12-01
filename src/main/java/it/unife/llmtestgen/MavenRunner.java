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

    private final String mvn;
    private final int timeoutSec;
    public MavenRunner(Config cfg) { this(cfg.mvn(), cfg.mvnTimeoutSec()); }
    /** v0.8.0: usato anche dal confronto con Randoop, che non ha una Config. */
    public MavenRunner(String mvn, int timeoutSec) { this.mvn = mvn; this.timeoutSec = timeoutSec; }

    /** v0.8.0: comandi Maven qualsiasi (es. compile per Randoop). */
    public Run goals(Path workspace, List<String> args) throws IOException, InterruptedException { return run(workspace, args); }

    /** Versione del plugin JaCoCo usata quando il progetto non lo ha gia' nel pom. */
    public static final String JACOCO = "org.jacoco:jacoco-maven-plugin:0.8.16";

    public Run test(Path workspace, String testClass) throws IOException, InterruptedException {
        return run(workspace, List.of("-B", "-Dtest=" + testClass, "-DfailIfNoTests=false",
                "-Dsurefire.failIfNoSpecifiedTests=false", "test"));
    }

    /**
     * v0.3.0: esegue i test con la misura della copertura. I test che falliscono non fermano Maven
     * (maven.test.failure.ignore), cosi' JaCoCo scrive comunque il report. Se il pom del progetto ha gia'
     * il plugin JaCoCo si aggiunge solo il report; altrimenti anche prepare-agent (che collega l'agente ai test).
     */
    public Run testWithCoverage(Path workspace, String testClass, boolean pomHasJacoco) throws IOException, InterruptedException {
        List<String> args = new ArrayList<>(List.of("-B", "-Dtest=" + testClass, "-DfailIfNoTests=false",
                "-Dsurefire.failIfNoSpecifiedTests=false", "-Dmaven.test.failure.ignore=true"));
        if (!pomHasJacoco) args.add(JACOCO + ":prepare-agent");
        args.add("test");
        args.add(JACOCO + ":report");
        return run(workspace, args);
    }

    private Run run(Path workspace, List<String> args) throws IOException, InterruptedException {
        List<String> cmd = new ArrayList<>();
        boolean windows = System.getProperty("os.name").toLowerCase().contains("win");
        if (windows) { cmd.add("cmd"); cmd.add("/c"); }
        cmd.addAll(List.of(mvn.split(" ")));
        cmd.addAll(args);
        ProcessBuilder pb = new ProcessBuilder(cmd).directory(workspace.toFile()).redirectErrorStream(true);
        long t0 = System.currentTimeMillis();
        Process p = pb.start();
        // legge l'output in un thread, per non bloccare il processo se il buffer si riempie
        var buf = new java.io.ByteArrayOutputStream();
        Thread reader = new Thread(() -> { try { p.getInputStream().transferTo(buf); } catch (IOException ignored) {} });
        reader.start();
        boolean done = p.waitFor(timeoutSec, TimeUnit.SECONDS);
        if (!done) p.destroyForcibly().waitFor();
        reader.join(5000);
        return new Run(buf.toString(StandardCharsets.UTF_8), !done, System.currentTimeMillis() - t0);
    }
}
