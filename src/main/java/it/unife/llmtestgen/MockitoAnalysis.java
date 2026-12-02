package it.unife.llmtestgen;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * v0.8.3: analisi dell'uso di Mockito nei test validi gia' generati (criterio della mail del 2/11: i test
 * "isolano le dipendenze tramite mock dove necessario"). Non chiama il modello e non usa Maven: legge il testo
 * della classe di test finale di ogni prova e conta, solo sui test validi (quelli non disattivati e non tolti):
 *  - se la classe usa i mock (@Mock, @InjectMocks, @Spy, mock(...), spy(...)) e quali tipi simula;
 *  - quanti test preparano il comportamento di un mock (when, doReturn, doThrow, doNothing, doAnswer, given);
 *  - quanti test verificano le chiamate alle dipendenze (verify);
 *  - se c'e' uno stub nel setup (@BeforeEach), che vale per tutti i test.
 * Classe di test finale: potatura/<classe>_con_disabled (se c'e' stata potatura), altrimenti
 * recupero_compilazione/<classe>_recuperata (recupero v0.7.0), altrimenti il tentativo valutato.
 * Uso: --analisi-mockito "<cartella1;cartella2>" --out <file>
 */
public final class MockitoAnalysis {

    public static final String USAGE = """
            Analisi dell'uso di Mockito (v0.8.3): legge i test validi gia' generati e conta mock, stub e verify.
              java -jar llm-unit-test-gen.jar --analisi-mockito "<cartella delle prove>[;<altra cartella>...]" --out <file>
            """;

    private static final ObjectMapper JSON = new ObjectMapper();
    private static final Pattern USES_MOCK = Pattern.compile("@Mock\\b|@InjectMocks\\b|@Spy\\b|\\bmock\\s*\\(|\\bspy\\s*\\(");
    private static final Pattern MOCK_FIELD = Pattern.compile("@Mock\\b[^;=]*?\\s([A-Z][\\w.]*(?:<[^;=]*?>)?)\\s+\\w+\\s*;");
    private static final Pattern MOCK_CALL = Pattern.compile("\\bmock\\s*\\(\\s*([A-Z][\\w.]*)\\.class");
    private static final Pattern STUB = Pattern.compile("\\b(when|doReturn|doThrow|doNothing|doAnswer|given)\\s*\\(");
    private static final Pattern VERIFY = Pattern.compile("\\bverify\\s*\\(");

    /** Una riga dell'analisi. */
    record Row(String project, String cls, String method, String model, String version, int valid, boolean usesMock,
               Set<String> mockedTypes, int withStub, int withVerify, boolean setupStub, String folder) {}

    public static int main(String[] args) throws IOException {
        String roots = null, out = null;
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("--analisi-mockito") && i + 1 < args.length) roots = args[++i];
            else if (args[i].equals("--out") && i + 1 < args.length) out = args[++i];
            else throw new IllegalArgumentException("Argomento inatteso: " + args[i]);
        }
        if (roots == null || out == null) throw new IllegalArgumentException("Servono --analisi-mockito e --out");
        List<Row> rows = new ArrayList<>();
        for (String r : roots.split(";")) {
            if (r.isBlank()) continue;
            Path root = Path.of(r.strip()).toAbsolutePath().normalize();
            if (!Files.isDirectory(root)) { System.out.println("Cartella non trovata, salto: " + root); continue; }
            List<Path> runs;
            try (Stream<Path> s = Files.walk(root, 4)) {
                runs = s.filter(p -> p.getFileName().toString().equals("result.json")).map(Path::getParent).sorted().toList();
            }
            for (Path run : runs) {
                Row row = analyse(run);
                if (row != null) rows.add(row);
            }
        }
        StringBuilder sb = new StringBuilder("progetto  classe  metodo  modello  versione  test-validi  usa-mock  tipi-simulati  "
                + "test-con-stub  test-con-verify  stub-nel-setup  cartella\n");
        for (Row r : rows)
            sb.append(String.join("  ", r.project(), r.cls(), r.method(), r.model(), r.version(), String.valueOf(r.valid()),
                    r.usesMock() ? "si" : "no", r.mockedTypes().isEmpty() ? "-" : String.join(",", r.mockedTypes()),
                    String.valueOf(r.withStub()), String.valueOf(r.withVerify()), r.setupStub() ? "si" : "no", r.folder())).append('\n');
        sb.append("\nRiepilogo per progetto e modello (solo le prove con test validi):\n");
        sb.append("progetto  modello  prove  prove-con-mock  test-validi  test-con-stub  test-con-verify\n");
        Map<String, int[]> agg = new TreeMap<>();
        for (Row r : rows) {
            if (r.valid() == 0) continue;
            int[] a = agg.computeIfAbsent(r.project() + "  " + r.model(), k -> new int[5]);
            a[0]++; if (r.usesMock()) a[1]++; a[2] += r.valid(); a[3] += r.withStub(); a[4] += r.withVerify();
        }
        for (var e : agg.entrySet()) {
            int[] a = e.getValue();
            sb.append(e.getKey()).append("  ").append(a[0]).append("  ").append(a[1]).append("  ").append(a[2]).append("  ")
                    .append(a[3]).append(" (").append(pct(a[3], a[2])).append(")  ").append(a[4]).append(" (")
                    .append(pct(a[4], a[2])).append(")\n");
        }
        Path o = Path.of(out).toAbsolutePath().normalize();
        if (o.getParent() != null) Files.createDirectories(o.getParent());
        Files.writeString(o, sb.toString());
        System.out.print(sb);
        System.out.println("\nScritto in " + o);
        return 0;
    }

    private static String pct(int a, int b) {
        return b == 0 ? "-" : Math.round(1000.0 * a / b) / 10.0 + "%";
    }

    /** Analizza una prova dei modelli; null se non e' una prova dei modelli (es. Randoop). */
    static Row analyse(Path run) throws IOException {
        JsonNode res = JSON.readTree(run.resolve("result.json").toFile());
        if (!res.hasNonNull("model")) return null;
        String project = run.getParent().getParent().getFileName().toString();
        String model = res.path("model").asText(), method = res.path("method").asText(), cls = res.path("class").asText();
        String version = res.path("prototypeVersion").asText();
        int valid = res.path("evaluation").path("testsValid").asInt(0);
        Path file = finalTestFile(run, res);
        if (valid == 0 || file == null)
            return new Row(project, cls, method, model, version, 0, false, Set.of(), 0, 0, false, run.getFileName().toString());
        String code = stripComments(JavaOutline.maskLiterals(Files.readString(file)));
        boolean usesMock = USES_MOCK.matcher(code).find();
        Set<String> types = new TreeSet<>();
        for (Matcher m = MOCK_FIELD.matcher(code); m.find(); ) types.add(m.group(1).replaceAll("<.*", ""));
        for (Matcher m = MOCK_CALL.matcher(code); m.find(); ) types.add(m.group(1));
        int stub = 0, verify = 0;
        boolean setupStub = false;
        for (Pruner.MethodRange mr : Pruner.methods(code)) {
            String body = code.substring(mr.start(), mr.end());
            if (mr.isTest()) {
                if (mr.disabled()) continue;
                if (STUB.matcher(body).find()) stub++;
                if (VERIFY.matcher(body).find()) verify++;
            } else if (body.contains("@BeforeEach") && STUB.matcher(body).find()) setupStub = true;
        }
        return new Row(project, cls, method, model, version, valid, usesMock, types, stub, verify, setupStub,
                run.getFileName().toString());
    }

    /** Classe di test finale della prova (vedi il commento della classe). */
    static Path finalTestFile(Path run, JsonNode res) throws IOException {
        Path pot = run.resolve("potatura");
        Path f = firstMatching(pot, "_con_disabled.java.txt");
        if (f != null) return f;
        f = firstMatching(run.resolve("recupero_compilazione"), "_recuperata.java.txt");
        if (f != null && "RESCUED".equals(res.path("compileRescue").path("status").asText())) return f;
        int n = res.path("evaluatedAttempt").asInt(res.path("attemptsUsed").asInt(0));
        try (Stream<Path> s = Files.list(run)) {
            String pre = "attempt" + n + "_";
            return s.filter(p -> {
                String name = p.getFileName().toString();
                return name.startsWith(pre) && name.endsWith(".java.txt");
            }).findFirst().orElse(null);
        }
    }

    private static Path firstMatching(Path dir, String suffix) throws IOException {
        if (!Files.isDirectory(dir)) return null;
        try (Stream<Path> s = Files.list(dir)) {
            return s.filter(p -> p.getFileName().toString().endsWith(suffix)).findFirst().orElse(null);
        }
    }

    /** Toglie i commenti tenendo la lunghezza (le posizioni restano quelle di Pruner). */
    private static String stripComments(String s) {
        Matcher m = Pattern.compile("(?s)/\\*.*?\\*/|//[^\\n]*").matcher(s);
        StringBuilder out = new StringBuilder(s);
        while (m.find()) for (int i = m.start(); i < m.end(); i++) if (out.charAt(i) != '\n') out.setCharAt(i, ' ');
        return out.toString();
    }
}
