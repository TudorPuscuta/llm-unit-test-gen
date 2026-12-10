package it.unife.llmtestgen;

/** Nomi delle cartelle delle prove e intestazione di riepilogo.txt, comuni a prove, rivalutazione e Randoop. */
final class RunNames {

    private RunNames() {}

    /** Intestazione di riepilogo.txt, uguale a quella degli script delle prove. */
    static final String SUMMARY_HEADER = "inizio  sessione  versione  modello  prompt  progetto  classe  metodo  esito  tentativi  durata  "
            + "test-generati  test-che-passano  potatura  test-tenuti  righe-metodo  branch-metodo  test-validi  sospetti  cartella";

    /** "v040" per la versione 0.4.0: entra nel nome delle cartelle. */
    static String versionTag() {
        return "v" + Main.VERSION.replace(".", "");
    }

    /** Nome breve del modello per le cartelle: qwen2.5-coder:7b -> q25c-7b, qwen3:8b -> q3-8b, qwen3.5:9b -> q35-9b. */
    static String shortModel(String model) {
        return model.toLowerCase()
                .replace("qwen", "q").replace("-coder", "c").replace(".", "")
                .replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", "");
    }
}
