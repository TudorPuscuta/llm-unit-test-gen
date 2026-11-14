package it.unife.llmtestgen;

/** Esito di un tentativo. */
public enum Outcome {
    /** La risposta e' arrivata al limite di token (num_predict): probabile ciclo di ripetizione o testo incompleto. */
    TRUNCATED,
    /** Il modello non ha prodotto codice Java utilizzabile. */
    NO_CODE,
    /** mvn test-compile fallisce. */
    COMPILE_ERROR,
    /** Compila ma almeno un test fallisce (assert o eccezione). */
    TEST_FAILURE,
    /** Compila e tutti i test passano. */
    PASS,
    /** v3: il prompt non sta nel budget di token nemmeno al livello di contesto piu' ridotto; il modello non viene chiamato. */
    SKIPPED_CONTEXT,
    /** Maven non ha prodotto un esito riconoscibile (timeout, errore di configurazione...). */
    BUILD_ERROR
}
