package it.unife.llmtestgen;

import com.fasterxml.jackson.databind.node.ObjectNode;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/** v0.3.0: versioni degli strumenti, per poter ripetere la prova (regola del corso: risultati ripetibili). */
public final class EnvInfo {

    private EnvInfo() {}

    public static void writeTo(ObjectNode env, Config cfg, OllamaClient llm) {
        put(env, "ollamaVersion", llm.version());
        put(env, "modelDigest", llm.modelDigest(cfg.model()));
        env.put("javaVersion", System.getProperty("java.version") + " (" + System.getProperty("java.vendor") + ")");
        put(env, "mavenVersion", firstLine(run(null, List.of(cfg.mvn().split(" ")), "-v"), "Apache Maven"));
        env.put("os", System.getProperty("os.name") + " " + System.getProperty("os.version"));
        if (Files.isDirectory(cfg.project().resolve(".git"))) {
            put(env, "projectCommit", strip(run(cfg.project(), List.of("git"), "rev-parse", "HEAD")));
            String status = run(cfg.project(), List.of("git"), "status", "--porcelain");
            if (status != null) env.put("projectHasUncommittedChanges", !status.isBlank());
        } else env.put("projectCommit", "(il progetto non e' un repository Git)");
    }

    private static void put(ObjectNode n, String k, String v) {
        if (v == null) n.putNull(k); else n.put(k, v);
    }

    private static String strip(String s) { return s == null ? null : s.strip(); }

    private static String firstLine(String out, String startsWith) {
        if (out == null) return null;
        return out.lines().map(String::strip).filter(l -> l.startsWith(startsWith)).findFirst().orElse(null);
    }

    /** Lancia un comando (su Windows tramite cmd /c) e ne restituisce l'output, null se fallisce. */
    private static String run(Path dir, List<String> exe, String... args) {
        try {
            List<String> cmd = new ArrayList<>();
            if (System.getProperty("os.name").toLowerCase().contains("win")) { cmd.add("cmd"); cmd.add("/c"); }
            cmd.addAll(exe);
            cmd.addAll(List.of(args));
            ProcessBuilder pb = new ProcessBuilder(cmd).redirectErrorStream(true);
            if (dir != null) pb.directory(dir.toFile());
            Process p = pb.start();
            var buf = new java.io.ByteArrayOutputStream();
            Thread t = new Thread(() -> { try { p.getInputStream().transferTo(buf); } catch (Exception ignored) {} });
            t.start();
            if (!p.waitFor(60, TimeUnit.SECONDS)) { p.destroyForcibly(); return null; }
            t.join(2000);
            return p.exitValue() == 0 ? buf.toString(StandardCharsets.UTF_8) : null;
        } catch (Exception e) {
            return null;
        }
    }
}
