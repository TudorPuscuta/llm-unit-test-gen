package it.unife.llmtestgen;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/** Parametri di una esecuzione, letti dalla riga di comando. */
public record Config(
        Path project, String sourceFile, String method, String model,
        int maxAttempts, Boolean think, double temperature, int seed,
        int numCtx, int numPredict, String ollamaUrl, String mvn,
        Path outDir, int mvnTimeoutSec, int llmTimeoutSec, String promptVersion, boolean dryRun, boolean keepWorkspace, boolean noPrune,
        Path reevaluate, Path inputs) {

    public static final String USAGE = """
            Uso: java -jar llm-unit-test-gen.jar --project <cartella> --source <file .java> --method <nome> [opzioni]

            Obbligatori:
              --project <dir>       progetto Maven di input (NON viene modificato: si lavora su una copia)
              --source <file>       classe da testare, relativo al progetto (es. src/main/java/it/x/OrderService.java)
              --method <nome>       metodo da testare
            Opzionali:
              --model <nome>        modello Ollama (default qwen2.5-coder:7b)
              --max-attempts <n>    tentativi totali, il primo e' la generazione (default 3)
              --think <true|false>  invia think=true/false a Ollama (default: non inviato)
              --temperature <x>     default 0
              --seed <n>            default 42
              --num-ctx <n>         default 4096
              --num-predict <n>     default 2048
              --ollama-url <url>    default http://localhost:11434
              --mvn <comando>       default mvn
              --out <dir>           cartella dei risultati (default ./runs)
              --mvn-timeout <sec>   default 300
              --llm-timeout <sec>   default 900
              --prompt <v1|v2|v3|v4> versione dei prompt (default v2; v1 = prime prove; v3 = contesto adattivo;
                                    v4 = v3 + classe da testare sempre vera, Mockito solo con dipendenze, date fisse)
              --dry-run             costruisce e salva solo il prompt con la stima dei token, senza modello e Maven
              --keep-workspace      non cancella a fine prova la copia del progetto (cartella workspace)
              --no-prune            non toglie i test che falliscono (misura solo la copertura con tutti i test)

            Rivalutazione (v0.7.0): applica il recupero dei test che compilano alle prove gia' fatte, senza modello
              java -jar llm-unit-test-gen.jar --reevaluate <cartella delle prove> --inputs <cartella dei progetti> --out <dir> [--mvn ...]
              --reevaluate <dir>    prove da rivalutare (struttura progetto/classe/prova, es. runs\\finali\\v0.6.3)
              --inputs <dir>        cartella con i progetti di input (es. C:\\dev\\progetti-input)

            Nomi di prima ancora accettati: --rivaluta, --progetti, --sessioni, --tempo, --analisi-mockito.
            """;

    /** Nomi delle opzioni usati prima (in italiano), ancora accettati: vengono sostituiti con quelli nuovi. */
    static final Map<String, String> OLD_NAMES = Map.of("--rivaluta", "--reevaluate", "--progetti", "--inputs",
            "--sessioni", "--sessions", "--tempo", "--time-limit", "--analisi-mockito", "--mockito-analysis");

    static String[] newNames(String[] args) {
        return Arrays.stream(args).map(a -> OLD_NAMES.getOrDefault(a, a)).toArray(String[]::new);
    }

    /** Opzioni senza valore e opzioni con valore: le altre sono rifiutate (un errore di battitura non passa inosservato). */
    private static final Set<String> FLAGS = Set.of("dry-run", "keep-workspace", "no-prune");
    private static final Set<String> OPTIONS = Set.of("project", "source", "method", "model", "max-attempts", "think",
            "temperature", "seed", "num-ctx", "num-predict", "ollama-url", "mvn", "out", "mvn-timeout", "llm-timeout",
            "prompt", "reevaluate", "inputs");

    public static Config parse(String[] args) {
        Map<String, String> m = new HashMap<>();
        for (int i = 0; i < args.length; i++) {
            String a = args[i];
            if (!a.startsWith("--")) throw new IllegalArgumentException("Argomento inatteso: " + a);
            String k = a.substring(2);
            if (FLAGS.contains(k)) { m.put(k, "true"); continue; }
            if (!OPTIONS.contains(k)) throw new IllegalArgumentException("Opzione sconosciuta: " + a);
            if (i + 1 >= args.length) throw new IllegalArgumentException("Manca il valore di " + a);
            m.put(k, args[++i]);
        }
        boolean reeval = m.containsKey("reevaluate");
        if (reeval && !m.containsKey("inputs")) throw new IllegalArgumentException("Con --reevaluate serve anche --inputs");
        if (!reeval)
            for (String req : new String[]{"project", "source", "method"})
                if (!m.containsKey(req)) throw new IllegalArgumentException("Manca --" + req);
        String prompt = m.getOrDefault("prompt", "v2");
        if (!prompt.matches("v[1234]")) throw new IllegalArgumentException("--prompt deve essere v1, v2, v3 o v4");
        Boolean think = m.containsKey("think") ? Boolean.parseBoolean(m.get("think")) : null;
        return new Config(
                Path.of(m.getOrDefault("project", ".")).toAbsolutePath().normalize(),
                m.get("source"), m.get("method"),
                m.getOrDefault("model", "qwen2.5-coder:7b"),
                Integer.parseInt(m.getOrDefault("max-attempts", "3")),
                think,
                Double.parseDouble(m.getOrDefault("temperature", "0")),
                Integer.parseInt(m.getOrDefault("seed", "42")),
                Integer.parseInt(m.getOrDefault("num-ctx", "4096")),
                Integer.parseInt(m.getOrDefault("num-predict", "2048")),
                m.getOrDefault("ollama-url", "http://localhost:11434"),
                m.getOrDefault("mvn", "mvn"),
                Path.of(m.getOrDefault("out", "runs")).toAbsolutePath().normalize(),
                Integer.parseInt(m.getOrDefault("mvn-timeout", "300")),
                Integer.parseInt(m.getOrDefault("llm-timeout", "900")),
                prompt,
                m.containsKey("dry-run"),
                m.containsKey("keep-workspace"),
                m.containsKey("no-prune"),
                reeval ? Path.of(m.get("reevaluate")).toAbsolutePath().normalize() : null,
                reeval ? Path.of(m.get("inputs")).toAbsolutePath().normalize() : null);
    }
}
