package it.unife.llmtestgen;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** --reevaluate: recupero e valutazione delle prove gia' fatte che non compilavano, senza chiamare il modello. */
class Reevaluation {

    private final Config cfg;
    private final Evaluation evaluation;
    private final CompileRescue compileRescue;
    private final ObjectMapper json = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

    Reevaluation(Config cfg) {
        this.cfg = cfg;
        MavenRunner mvn = new MavenRunner(cfg);
        this.evaluation = new Evaluation(cfg, mvn);
        this.compileRescue = new CompileRescue(mvn);
    }

    /**
     * v0.7.0, --reevaluate: applica il recupero dei test che compilano alle prove gia' fatte che non compilavano, senza
     * chiamare il modello. Cerca le prove in cfg.reevaluate() (struttura progetto/classe/prova), riprende il codice e
     * l'output di Maven dell'ultimo tentativo con COMPILE_ERROR e rifa' solo recupero e valutazione su una copia nuova
     * del progetto (cfg.inputs()/progetto). Il risultato e' quello che la v0.7.0 avrebbe dato con le stesse risposte
     * del modello, perche' il ciclo di generazione e riparazione non cambia. Le prove gia' rivalutate si saltano.
     */
    void runAll() throws IOException, InterruptedException {
        List<Path> runs;
        try (var s = Files.walk(cfg.reevaluate(), 4)) {
            runs = s.filter(p -> p.getFileName().toString().equals("result.json")).map(Path::getParent)
                    .filter(p -> !p.getFileName().toString().contains("_dryrun_")).sorted().toList();
        }
        Files.createDirectories(cfg.outDir());
        Path riep = cfg.outDir().resolve("riepilogo.txt");
        if (!Files.exists(riep)) Files.writeString(riep, RunNames.SUMMARY_HEADER + System.lineSeparator());
        System.out.println("Rivalutazione v" + Main.VERSION + " di " + cfg.reevaluate() + ": " + runs.size() + " prove trovate");
        int done = 0;
        for (Path old : runs) {
            String row = reevaluate(old);
            if (row == null) continue;
            Files.writeString(riep, row + System.lineSeparator(), StandardOpenOption.APPEND);
            done++;
        }
        System.out.println("Rivalutate " + done + " prove. Riepilogo in " + riep);
    }

    /** Rivaluta una prova; null se non serve (compilava gia', nessun COMPILE_ERROR) o se e' gia' stata rivalutata. */
    private String reevaluate(Path old) throws IOException, InterruptedException {
        JsonNode res = json.readTree(old.resolve("result.json").toFile());
        String oldName = old.getFileName().toString();
        if (res.path("evaluation").path("compiles").asBoolean(false)) return null;
        int ce = -1;
        for (JsonNode a : res.path("attempts"))
            if ("COMPILE_ERROR".equals(a.path("outcome").asText())) ce = a.path("attempt").asInt();
        if (ce < 0) return null;
        Path codeFile = null;
        try (var s = Files.list(old)) {
            String pre = "attempt" + ce + "_";
            for (Path p : s.toList()) {
                String f = p.getFileName().toString();
                if (f.startsWith(pre) && f.endsWith(".java.txt")) codeFile = p;
            }
        }
        Path mavenFile = old.resolve("attempt" + ce + "_maven.txt");
        if (codeFile == null || !Files.exists(mavenFile)) {
            System.out.println("[" + oldName + "] mancano i file del tentativo " + ce + ": salto");
            return null;
        }
        String cls = old.getParent().getFileName().toString();
        String proj = old.getParent().getParent().getFileName().toString();
        String newName = oldName.replaceFirst("_v\\d+_", "_" + RunNames.versionTag() + "r_");
        Path dir = cfg.outDir().resolve(proj).resolve(cls).resolve(newName);
        if (Files.exists(dir.resolve("result.json"))) {
            System.out.println("[" + oldName + "] gia' rivalutata, salto: " + newName);
            return null;
        }
        String code = Files.readString(codeFile);
        Matcher pm = Pattern.compile("(?m)^\\s*package\\s+([\\w.]+)\\s*;").matcher(code);
        String pkg = pm.find() ? pm.group(1) : "";
        String source = "src/main/java/" + (pkg.isEmpty() ? "" : pkg.replace('.', '/') + "/") + cls + ".java";
        String method = res.path("method").asText();
        Path project = cfg.inputs().resolve(proj);
        String start = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        System.out.println();
        System.out.println("[" + start + "] rivaluto " + oldName + " (" + res.path("model").asText() + ", " + cls + "." + method
                + ", esito originale " + res.path("finalOutcome").asText() + ")");
        SourceReader.Target target = new SourceReader().read(project, source, method);
        Path ws = dir.resolve("workspace");
        Files.createDirectories(ws);
        WorkspaceCopier.copy(project, ws);
        String mockitoJupiter = WorkspaceCopier.addMockitoJunitJupiter(ws.resolve("pom.xml"));
        Path testDir = ws.resolve("src/test/java").resolve(target.packageName().replace('.', '/'));
        Files.createDirectories(testDir);
        Path testFile = testDir.resolve(CodeExtractor.className(code) + ".java");
        Files.writeString(testFile, code);

        ObjectNode summary = json.createObjectNode();
        summary.put("prototypeVersion", Main.VERSION);
        summary.put("reevaluatedFrom", old.toString());
        summary.put("originalVersion", res.path("prototypeVersion").asText());
        if (mockitoJupiter != null) summary.put("mockitoJunitJupiterAdded", mockitoJupiter);
        summary.put("model", res.path("model").asText());
        summary.put("class", cls);
        summary.put("method", method);
        summary.put("promptVersion", res.path("promptVersion").asText());
        summary.put("finalOutcome", res.path("finalOutcome").asText());
        summary.put("attemptsUsed", res.path("attemptsUsed").asInt());
        summary.put("totalSeconds", res.path("totalSeconds").asLong());
        long e0 = System.currentTimeMillis();
        CompileRescue.Rescue rescue = compileRescue.run(summary.putObject("compileRescue"), code, Files.readString(mavenFile), ce, testFile, ws, dir);
        String line = evaluation.evaluate(summary.putObject("evaluation"), Outcome.COMPILE_ERROR, testFile, ws, dir, target, method, rescue);
        summary.put("evaluationSeconds", (System.currentTimeMillis() - e0) / 1000);
        if (!cfg.keepWorkspace()) summary.put("workspaceKept", !FileUtils.deleteTree(ws));
        else summary.put("workspaceKept", true);
        json.writeValue(dir.resolve("result.json").toFile(), summary);
        // stesse colonne di riepilogo.txt degli script: esito, tentativi e durata sono quelli della prova originale
        String[] parts = oldName.split("_");
        String shortModel = parts.length > 2 ? parts[2] : "?", prompt = parts.length > 3 ? parts[3] : "?";
        String row = String.join("  ", start, "rivalutazione", RunNames.versionTag() + "r", shortModel, prompt, proj, cls, method,
                res.path("finalOutcome").asText(), String.valueOf(res.path("attemptsUsed").asInt()),
                res.path("totalSeconds").asLong() + " s", line.replace("|", "  "), newName);
        System.out.println("    " + row);
        return row;
    }
}
