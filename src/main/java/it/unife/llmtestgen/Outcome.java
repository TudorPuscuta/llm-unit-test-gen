package it.unife.llmtestgen;

/** Esito di un tentativo. */
public enum Outcome {
    /** Il modello non ha prodotto codice Java utilizzabile. */
    NO_CODE,
    /** mvn test-compile fallisce. */
    COMPILE_ERROR,
    /** Compila ma almeno un test fallisce (assert o eccezione). */
    TEST_FAILURE,
    /** Compila e tutti i test passano. */
    PASS,
    /** Maven non ha prodotto un esito riconoscibile (timeout, errore di configurazione...). */
    BUILD_ERROR
}
