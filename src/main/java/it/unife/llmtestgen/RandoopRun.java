package it.unife.llmtestgen;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * v0.8.0: confronto con Randoop sugli stessi metodi delle prove dei modelli.
 *
 * Per ogni classe che contiene almeno un metodo delle sessioni (Randoop lavora per classe, non per metodo):
 *  1. copia del progetto e compilazione (stesse opzioni Maven delle prove dei modelli);
 *  2. Randoop con tempo fisso e seme fisso sulla classe, piu' le classi del progetto che compaiono nei parametri
 *     dei suoi metodi e costruttori (senza di loro Randoop non sa creare, per esempio, un Options per DefaultParser);
 *     solo test di regressione (--no-error-revealing-tests), nel pacchetto della classe, cosi' Randoop puo'
 *     chiamare anche i metodi protected e package-private come i test dei modelli;
 * 3. i test (JUnit 4) girano con il vintage engine di JUnit 5 e JaCoCo, come per i modelli;
 *  4. i test che falliscono si tolgono (fino a 3 giri) e si rimisura: si conta solo cio' che i test che passano coprono;
 *  5. una riga di riepilogo.txt per ogni metodo, con le stesse colonne delle prove dei modelli.
 * I conteggi dei test sono della classe intera (uguali su tutte le righe dei metodi della stessa classe);
 * la copertura e' quella del singolo metodo.
 */
public final class RandoopRun {

    public static final String USAGE = """
            Confronto con Randoop (v0.8.0): test generati da Randoop per le classi dei metodi delle sessioni,
            copertura di quei metodi misurata con JaCoCo come per i modelli.
              java -jar llm-unit-test-gen.jar --randoop <randoop-all-4.3.4.jar> --sessioni <file1;file2;...> --out <dir> [opzioni]
              --tempo <sec>         tempo di generazione di Randoop per ogni classe (default 60)
              --seed <n>            seme casuale di Randoop (default 42)
              --mvn "<comando>"     come per le prove dei modelli (default mvn)
              --mvn-timeout <sec>   default 1800 (i test di Randoop sono tanti)
              --keep-workspace      non cancella la copia del progetto a fine prova
            Le classi gia' fatte (cartella con result.json) si saltano: rilanciando si riparte da dove ci si era fermati.
            """;

    private static final ObjectMapper JSON = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

    private final Path randoopJar, outDir;
    private final List<Path> sessions;
    private final int timeLimit, seed;
    private final boolean keepWorkspace;
    private final MavenRunner mvn;

    private RandoopRun(Map<String, String> o) {
        for (String req : new String[]{"randoop", "sessioni", "out"})
            if (!o.containsKey(req)) throw new IllegalArgumentException("Manca --" + req);
        randoopJar = Path.of(o.get("randoop")).toAbsolutePath().normalize();
        outDir = Path.of(o.get("out")).toAbsolutePath().normalize();
        sessions = Arrays.stream(o.get("sessioni").split(";")).filter(s -> !s.isBlank()).map(s -> Path.of(s.strip())).toList();
        timeLimit = Integer.parseInt(o.getOrDefault("tempo", "60"));
        seed = Integer.parseInt(o.getOrDefault("seed", "42"));
        keepWorkspace = o.containsKey("keep-workspace");
        mvn = new MavenRunner(o.getOrDefault("mvn", "mvn"), Integer.parseInt(o.getOrDefault("mvn-timeout", "1800")));
    }

    public static int main(String[] args) throws Exception {
        Map<String, String> o = new HashMap<>();
        for (int i = 0; i < args.length; i++) {
            if (!args[i].startsWith("--")) throw new IllegalArgumentException("Argomento inatteso: " + args[i]);
            String k = args[i].substring(2);
            if (k.equals("keep-workspace")) { o.put(k, "true"); continue; }
            if (i + 1 >= args.length) throw new IllegalArgumentException("Manca il valore di --" + k);
            o.put(k, args[++i]);
        }
        RandoopRun r = new RandoopRun(o);
        if (!Files.isRegularFile(r.randoopJar)) throw new IllegalArgumentException("Jar di Randoop non trovato: " + r.randoopJar);
        return r.runAll();
    }

    /** project|source -> metodi delle sessioni, nell'ordine in cui compaiono e senza doppioni. */
    private Map<String, List<String>> readSessions() throws IOException {
        Map<String, List<String>> byClass = new LinkedHashMap<>();
        for (Path s : sessions) {
            for (String line : Files.readAllLines(s)) {
                line = line.strip();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] p = line.split("\\|");
                if (p.length != 3) throw new IOException("Riga non valida in " + s + ": " + line);
                List<String> ms = byClass.computeIfAbsent(p[0].strip() + "|" + p[1].strip(), k -> new ArrayList<>());
                if (!ms.contains(p[2].strip())) ms.add(p[2].strip());
            }
        }
        return byClass;
    }

    private int runAll() throws IOException, InterruptedException {
        Map<String, List<String>> byClass = readSessions();
        Files.createDirectories(outDir);
        Path riep = outDir.resolve("riepilogo.txt");
        if (!Files.exists(riep)) Files.writeString(riep, GenerationRun.SUMMARY_HEADER + System.lineSeparator());
        int methods = byClass.values().stream().mapToInt(List::size).sum();
        System.out.println("Confronto con Randoop (v" + Main.VERSION + ", " + randoopJar.getFileName() + ", " + timeLimit
                + " s a classe, seme " + seed + "): " + byClass.size() + " classi, " + methods + " metodi");
        int done = 0;
        for (Map.Entry<String, List<String>> e : byClass.entrySet()) {
            String[] k = e.getKey().split("\\|");
            List<String> rows = runClass(Path.of(k[0]), k[1], e.getValue());
            if (rows == null) continue;
            for (String row : rows) Files.writeString(riep, row + System.lineSeparator(), StandardOpenOption.APPEND);
            done++;
        }
        System.out.println();
        System.out.println("Fatte " + done + " classi. Riepilogo in " + riep);
        return 0;
    }

    /** Una classe: Randoop, misura, potatura; restituisce le righe del riepilogo (null se gia' fatta). */
    private List<String> runClass(Path project, String source, List<String> methods) throws IOException, InterruptedException {
        SourceReader.Target target = new SourceReader().read(project, source, methods.get(0));
        String pkg = target.packageName(), simple = target.className();
        String fqn = pkg.isEmpty() ? simple : pkg + "." + simple;
        String proj = project.getFileName().toString();
        Path classDir = outDir.resolve(proj).resolve(fqn);
        if (Files.isDirectory(classDir)) {
            try (Stream<Path> s = Files.list(classDir)) {
                if (s.anyMatch(p -> Files.exists(p.resolve("result.json")))) {
                    System.out.println("[" + fqn + "] gia' fatta, salto");
                    return null;
                }
            }
        }
        String start = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        String tag = "randoop" + timeLimit;
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMdd-HHmmss"));
        Path runDir = classDir.resolve(stamp + "_v" + Main.VERSION.replace(".", "") + "_" + tag + "_" + simple);
        Files.createDirectories(runDir);
        long t0 = System.currentTimeMillis();
        System.out.println();
        System.out.println("===== [" + start + "] Randoop " + timeLimit + " s  " + proj + "  " + fqn + "  metodi " + methods + " =====");
        System.out.println("Cartella della prova: " + runDir);

        ObjectNode res = JSON.createObjectNode();
        res.put("prototypeVersion", Main.VERSION);
        res.put("tool", randoopJar.getFileName().toString());
        res.put("timeLimitSeconds", timeLimit);
        res.put("seed", seed);
        res.put("project", proj);
        res.put("class", fqn);
        ArrayNode mj = res.putArray("methods");
        methods.forEach(mj::add);

        Path ws = runDir.resolve("workspace");
        Files.createDirectories(ws);
        WorkspaceCopier.copy(project, ws);
        String added = addJUnit4(ws.resolve("pom.xml"));
        if (added != null) {
            System.out.println("      aggiunte al pom della copia di lavoro: " + added + " (i test di Randoop sono JUnit 4)");
            res.put("junit4Added", added);
        }

        // 1. compilazione del progetto: Randoop lavora sulle classi compilate
        System.out.println("      compilo il progetto ...");
        MavenRunner.Run c = mvn.goals(ws, List.of("-B", "-DskipTests", "compile"));
        Files.writeString(runDir.resolve("maven_compile.txt"), c.output());
        if (c.timedOut() || !c.output().contains("BUILD SUCCESS")) {
            System.out.println("      la compilazione del progetto non riesce: vedi maven_compile.txt");
            return finish(res, runDir, ws, start, proj, simple, methods, "BUILD_ERROR", t0, 0, 0, "NOT_APPLICABLE", 0, null);
        }

        // 2. Randoop
        List<String> helpers = helperClasses(project, target);
        res.putArray("helperClasses").addAll(helpers.stream().map(h -> JSON.getNodeFactory().textNode(h)).toList());
        Path gen = runDir.resolve("randoop_out");
        Files.createDirectories(gen);
        String base = simple + "RandoopTest";
        // v0.8.2: classpath con le dipendenze del progetto (petclinic usa Spring, JPA...; Lang e CLI non ne hanno),
        // passato in un file di argomenti (java @file) perche' su Windows la riga di comando ha un limite di lunghezza
        Path cpFile = runDir.resolve("classpath_dipendenze.txt");
        MavenRunner.Run dc = mvn.goals(ws, List.of("-B", "-q", "dependency:build-classpath",
                "-Dmdep.outputFile=" + cpFile, "-Dmdep.includeScope=runtime"));
        String deps = Files.exists(cpFile) ? Files.readString(cpFile).strip() : "";
        if (!Files.exists(cpFile)) Files.writeString(runDir.resolve("maven_classpath.txt"), dc.output());
        res.put("dependencyJars", deps.isEmpty() ? 0 : deps.split(Pattern.quote(File.pathSeparator)).length);
        String classpath = randoopJar + File.pathSeparator + ws.resolve("target").resolve("classes")
                + (deps.isEmpty() ? "" : File.pathSeparator + deps);
        Path argFile = runDir.resolve("randoop_classpath.args");
        Files.writeString(argFile, "-classpath \"" + classpath.replace("\\", "\\\\") + "\"\n");
        List<String> cmd = new ArrayList<>(List.of("java", "@" + argFile,
                "randoop.main.Main", "gentests", "--testclass=" + fqn));
        for (String h : helpers) cmd.add("--testclass=" + h);
        cmd.addAll(List.of("--time-limit=" + timeLimit, "--randomseed=" + seed, "--no-error-revealing-tests=true",
                "--junit-output-dir=" + gen, "--junit-package-name=" + pkg, "--regression-test-basename=" + base));
        res.put("randoopCommand", String.join(" ", cmd));
        System.out.println("      Randoop su " + simple + (helpers.isEmpty() ? "" : " (con " + helpers.size() + " classi di appoggio: "
                + String.join(", ", helpers.stream().map(h -> h.substring(h.lastIndexOf('.') + 1)).toList()) + ")") + ", " + timeLimit + " s ...");
        long r0 = System.currentTimeMillis();
        String rout = runProcess(cmd, runDir, timeLimit + 300);
        long randoopSec = (System.currentTimeMillis() - r0) / 1000;
        Files.writeString(runDir.resolve("randoop.txt"), rout);
        res.put("randoopSeconds", randoopSec);

        // file generati -> cartella dei test della copia di lavoro (pacchetto della classe); la suite si toglie,
        // altrimenti Surefire eseguirebbe ogni test due volte
        Path testDir = ws.resolve("src/test/java").resolve(pkg.replace('.', '/'));
        Files.createDirectories(testDir);
        List<Path> testFiles = new ArrayList<>();
        try (Stream<Path> s = Files.walk(gen)) {
            for (Path p : s.filter(f -> f.getFileName().toString().matches(Pattern.quote(base) + "\\d+\\.java")).sorted().toList()) {
                Path dst = testDir.resolve(p.getFileName().toString());
                Files.copy(p, dst, StandardCopyOption.REPLACE_EXISTING);
                testFiles.add(dst);
            }
        }
        int generated = 0;
        for (Path f : testFiles) generated += Pruner.testMethodNames(Files.readString(f)).size();
        res.put("testFiles", testFiles.size());
        res.put("testsGenerated", generated);
        System.out.println("      Randoop: " + generated + " test in " + testFiles.size() + " file (" + randoopSec + " s)");
        if (generated == 0) {
            System.out.println("      nessun test generato: vedi randoop.txt");
            return finish(res, runDir, ws, start, proj, simple, methods, "NO_TESTS", t0, 0, 0, "NOT_APPLICABLE", 0, null);
        }

        // 3. misura con JaCoCo; 4. potatura dei test che falliscono (si tolgono: sono JUnit 4, @Disabled non vale)
        String internal = (pkg.isEmpty() ? "" : pkg.replace('.', '/') + "/") + simple;
        boolean pomHasJacoco = Files.readString(ws.resolve("pom.xml")).contains("jacoco-maven-plugin");
        Measure before = measure(ws, base, pomHasJacoco, internal, methods, runDir.resolve("maven_1.txt"), runDir.resolve("jacoco_prima.xml"));
        if (!before.compiled()) {
            System.out.println("      i test di Randoop non compilano o Maven non finisce: vedi maven_1.txt");
            return finish(res, runDir, ws, start, proj, simple, methods, "COMPILE_ERROR", t0, generated, 0, "NOT_APPLICABLE", 0, null);
        }
        int passedBefore = before.total() - before.failingCount();
        System.out.println("      prima: " + passedBefore + " test su " + before.total() + " passano");
        writeCoverage(res.putObject("coverageBefore"), before, methods);
        Measure m = before;
        String prune = "NOT_NEEDED";
        int removed = 0, round = 0;
        while (m.failingCount() > 0 && round < 3) {
            round++;
            for (Map.Entry<String, Set<String>> fe : m.failing().entrySet()) {
                Path f = testDir.resolve(fe.getKey() + ".java");
                if (!Files.exists(f)) continue;
                Pruner.Result pr = Pruner.prune(Files.readString(f), fe.getValue());
                Files.writeString(f, pr.code());
                removed += pr.removed().size();
            }
            System.out.println("      potatura, giro " + round + ": tolti " + m.failingCount() + " test che falliscono; rilancio Maven ...");
            m = measure(ws, base, pomHasJacoco, internal, methods, runDir.resolve("maven_" + (round + 1) + ".txt"), runDir.resolve("jacoco_dopo.xml"));
            if (!m.compiled()) break;
        }
        if (round > 0) prune = (m.compiled() && m.failingCount() == 0 && m.total() > 0) ? "PRUNED_PASS" : (m.total() == 0 ? "NOTHING_LEFT" : "PRUNE_FAILED");
        int kept = m.compiled() ? m.total() - m.failingCount() : 0;
        res.put("testsPassedBefore", passedBefore);
        res.put("testsRemovedFailing", removed);
        res.put("testsKept", kept);
        res.put("pruning", prune);
        writeCoverage(res.putObject("coverage"), m, methods);
        String outcome = before.failingCount() == 0 ? "PASS" : "TEST_FAILURE";
        return finish(res, runDir, ws, start, proj, simple, methods, outcome, t0, generated, passedBefore, prune, kept,
                prune.equals("NOT_NEEDED") || prune.equals("PRUNED_PASS") ? m : null);
    }

    /** Righe del riepilogo, result.json, pulizia della copia di lavoro. */
    private List<String> finish(ObjectNode res, Path runDir, Path ws, String start, String proj, String simple, List<String> methods,
                                String outcome, long t0, int generated, int passed, String prune, int kept, Measure m) throws IOException {
        long total = (System.currentTimeMillis() - t0) / 1000;
        res.put("outcome", outcome);
        res.put("totalSeconds", total);
        res.put("workspaceKept", keepWorkspace || !GenerationRun.deleteTree(ws));
        JSON.writeValue(runDir.resolve("result.json").toFile(), res);
        List<String> rows = new ArrayList<>();
        for (String method : methods) {
            JacocoReport.Coverage cov = m == null ? null : m.coverage().get(method);
            String line = pct(cov, true), branch = pct(cov, false);
            String row = String.join("  ", start, "randoop", "v" + Main.VERSION.replace(".", ""), "randoop-" + timeLimit + "s", "-",
                    proj, simple, method, outcome, "1", total + " s", String.valueOf(generated), String.valueOf(passed), prune,
                    String.valueOf(kept), line, branch, String.valueOf(m == null ? 0 : kept), "-", runDir.getFileName().toString());
            rows.add(row);
            System.out.println("    " + method + ": righe " + line + ", branch " + branch);
        }
        System.out.println("ESITO " + simple + ": " + outcome + ", test tenuti " + kept + " su " + generated + " (" + total + " s)");
        return rows;
    }

    /** Esito di una misura: test per classe di test che falliscono, totale, copertura per metodo. */
    private record Measure(boolean compiled, int total, Map<String, Set<String>> failing, Map<String, JacocoReport.Coverage> coverage) {
        int failingCount() { return failing.values().stream().mapToInt(Set::size).sum(); }
    }

    private Measure measure(Path ws, String base, boolean pomHasJacoco, String internal, List<String> methods,
                            Path log, Path jacocoCopy) throws IOException, InterruptedException {
        Path target = ws.resolve("target");
        GenerationRun.deleteTree(target.resolve("surefire-reports"));
        GenerationRun.deleteTree(target.resolve("site").resolve("jacoco"));
        Files.deleteIfExists(target.resolve("jacoco.exec"));
        MavenRunner.Run r = mvn.testWithCoverage(ws, base + "*", pomHasJacoco);
        Files.writeString(log, r.output());
        if (r.timedOut() || r.output().contains("COMPILATION ERROR")) return new Measure(false, 0, Map.of(), Map.of());
        int total = 0;
        Map<String, Set<String>> failing = new TreeMap<>();
        Path reports = target.resolve("surefire-reports");
        if (Files.isDirectory(reports)) {
            try (DirectoryStream<Path> ds = Files.newDirectoryStream(reports, "TEST-*" + base + "*.xml")) {
                for (Path f : ds) {
                    String fn = f.getFileName().toString();
                    String cls = fn.substring(fn.lastIndexOf('.', fn.length() - 5) + 1, fn.length() - 4);
                    for (SurefireReport.TestCase tc : SurefireReport.parse(f)) {
                        total++;
                        if (tc.failing()) failing.computeIfAbsent(cls, k -> new TreeSet<>()).add(tc.name());
                    }
                }
            }
        }
        Path xml = target.resolve("site").resolve("jacoco").resolve("jacoco.xml");
        if (Files.exists(xml)) Files.copy(xml, jacocoCopy, StandardCopyOption.REPLACE_EXISTING);
        Map<String, JacocoReport.Coverage> cov = new LinkedHashMap<>();
        for (String mth : methods) cov.put(mth, JacocoReport.read(xml, internal, mth));
        return new Measure(true, total, failing, cov);
    }

    private static void writeCoverage(ObjectNode n, Measure m, List<String> methods) {
        for (String mth : methods) {
            JacocoReport.Coverage c = m.coverage().get(mth);
            if (c != null) c.writeTo(n.putObject(mth));
        }
    }

    private static String pct(JacocoReport.Coverage c, boolean line) {
        if (c == null) return "-";
        Double p = (line ? c.methodLine() : c.methodBranch()).pct();
        return p == null ? "n/a" : p + "%";
    }

    /**
     * Classi del progetto (stesso albero src/main/java) che compaiono nei parametri dei metodi e costruttori non
     * privati della classe: Randoop ne ha bisogno per creare gli argomenti (es. Options e Option per DefaultParser).
     */
    static List<String> helperClasses(Path project, SourceReader.Target t) throws IOException {
        Path root = project.resolve("src/main/java");
        Map<String, String> fqnByName = new HashMap<>();
        if (Files.isDirectory(root)) {
            try (Stream<Path> s = Files.walk(root)) {
                s.filter(p -> p.toString().endsWith(".java") && !p.getFileName().toString().equals("package-info.java")).forEach(p -> {
                    String rel = root.relativize(p).toString().replace(File.separatorChar, '.').replace('/', '.');
                    fqnByName.putIfAbsent(p.getFileName().toString().replaceFirst("\\.java$", ""), rel.replaceFirst("\\.java$", ""));
                });
            }
        }
        String src = t.classSource().replaceAll("(?s)/\\*.*?\\*/|//[^\\n]*", "");
        Matcher m = Pattern.compile("(?m)^[ \\t]*((?:(?:public|protected|private|static|final|synchronized)\\s+)*)[\\w<>\\[\\],.? ]*?\\b\\w+\\s*\\(([^)]*)\\)\\s*(?:throws[^{;]*)?\\{").matcher(src);
        Set<String> out = new LinkedHashSet<>();
        while (m.find()) {
            if (m.group(1).contains("private")) continue;
            Matcher id = Pattern.compile("\\b([A-Z][A-Za-z0-9_]*)\\b").matcher(m.group(2));
            while (id.find()) {
                String n = id.group(1);
                if (!n.equals(t.className()) && fqnByName.containsKey(n)) out.add(fqnByName.get(n));
            }
        }
        return new ArrayList<>(out);
    }

    /**
     * I test di Randoop sono JUnit 4: nella copia di lavoro si aggiungono junit 4.13.2 e il vintage engine di JUnit 5
     * (versione presa dal BOM di JUnit del progetto, come in commons-parent). L'originale non viene toccato.
     */
    static String addJUnit4(Path pom) throws IOException {
        String s = Files.readString(pom);
        StringBuilder add = new StringBuilder();
        List<String> what = new ArrayList<>();
        if (!s.contains("<artifactId>junit-vintage-engine</artifactId>")) {
            add.append("\n    <dependency>\n      <groupId>org.junit.vintage</groupId>\n      <artifactId>junit-vintage-engine</artifactId>\n"
                    + "      <scope>test</scope>\n    </dependency>");
            what.add("junit-vintage-engine");
        }
        if (!Pattern.compile("<groupId>junit</groupId>\\s*<artifactId>junit</artifactId>").matcher(s).find()) {
            add.append("\n    <dependency>\n      <groupId>junit</groupId>\n      <artifactId>junit</artifactId>\n"
                    + "      <version>4.13.2</version>\n      <scope>test</scope>\n    </dependency>");
            what.add("junit 4.13.2");
        }
        if (what.isEmpty()) return null;
        // blocco <dependencies> fuori da <dependencyManagement>
        Matcher m = Pattern.compile("</dependencies>").matcher(s);
        while (m.find()) {
            String before = s.substring(0, m.start());
            if (before.lastIndexOf("<dependencyManagement>") > before.lastIndexOf("</dependencyManagement>")) continue;
            if (before.lastIndexOf("<plugin>") > before.lastIndexOf("</plugin>")) continue; // dipendenze di un plugin
            Files.writeString(pom, s.substring(0, m.start()) + add + "\n  " + s.substring(m.start()));
            return String.join(", ", what);
        }
        throw new IOException("Nel pom non trovo il blocco <dependencies> del progetto: " + pom);
    }

    /** Lancia un processo, raccoglie l'output; lo ferma dopo timeoutSec. */
    private static String runProcess(List<String> cmd, Path dir, int timeoutSec) throws IOException, InterruptedException {
        ProcessBuilder pb = new ProcessBuilder(cmd).directory(dir.toFile()).redirectErrorStream(true);
        Process p = pb.start();
        var buf = new java.io.ByteArrayOutputStream();
        Thread reader = new Thread(() -> { try { p.getInputStream().transferTo(buf); } catch (IOException ignored) {} });
        reader.start();
        boolean done = p.waitFor(timeoutSec, TimeUnit.SECONDS);
        if (!done) p.destroyForcibly().waitFor();
        reader.join(5000);
        String out = buf.toString(StandardCharsets.UTF_8);
        return done ? out + "\n[uscita " + p.exitValue() + "]\n" : out + "\n[FERMATO dopo " + timeoutSec + " s]\n";
    }
}
