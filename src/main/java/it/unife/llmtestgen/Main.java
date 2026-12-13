package it.unife.llmtestgen;

import java.io.IOException;
import java.util.Arrays;

public class Main {

    /** Versione del programma: entra nel nome delle cartelle delle prove e in result.json. */
    public static final String VERSION = "0.8.3";

    public static void main(String[] args) throws Exception {
        if (args.length == 0 || args[0].equals("--help") || args[0].equals("-h")) {
            System.out.println("llm-unit-test-gen versione " + VERSION + "\n");
            System.out.println(Config.USAGE);
            System.out.println(RandoopRun.USAGE);
            System.out.println(MockitoAnalysis.USAGE);
            return;
        }
        args = Config.newNames(args);
        // v0.8.0: confronto con Randoop, opzioni proprie (non usa il modello)
        if (Arrays.asList(args).contains("--randoop")) {
            try {
                System.exit(RandoopRun.main(args));
            } catch (IllegalArgumentException e) {
                System.err.println("Errore: " + e.getMessage() + "\n\n" + RandoopRun.USAGE);
                System.exit(2);
            }
            return;
        }
        // v0.8.3: analisi dell'uso di Mockito nei test gia' generati (non usa il modello ne' Maven)
        if (Arrays.asList(args).contains("--mockito-analysis")) {
            try {
                System.exit(MockitoAnalysis.main(args));
            } catch (IllegalArgumentException e) {
                System.err.println("Errore: " + e.getMessage() + "\n\n" + MockitoAnalysis.USAGE);
                System.exit(2);
            }
            return;
        }
        Config cfg;
        try {
            cfg = Config.parse(args);
        } catch (IllegalArgumentException e) {
            System.err.println("Errore: " + e.getMessage() + "\n\n" + Config.USAGE);
            System.exit(2);
            return;
        }
        try {
            if (cfg.reevaluate() != null) {
                new Reevaluation(cfg).runAll();
                System.exit(0);
            }
            if (cfg.dryRun()) {
                new DryRun(cfg).run();
                System.exit(0);
            }
            Outcome o = new GenerationRun(cfg).run();
            System.exit(o == Outcome.PASS ? 0 : 1);
        } catch (IOException e) {
            System.err.println("Errore: " + e.getMessage());
            System.exit(3);
        }
    }
}
