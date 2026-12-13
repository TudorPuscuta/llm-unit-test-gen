# llm-unit-test-gen

Prototipo a riga di comando che genera test di unità JUnit 5 per un metodo Java usando un modello linguistico
eseguito in locale con Ollama. Dato un progetto Maven, una classe e un metodo, il programma chiede i test al
modello, li compila e li esegue con Maven, rimanda al modello gli errori per farli correggere e misura la
copertura del metodo con JaCoCo. Per le dipendenze della classe i test usano Mockito.

Internato #61 «Generazione automatica di Test di Unità guidata da Modelli Generativi (LLM-based Unit Testing)»,
Università di Ferrara. Relatore: Prof. Alessandro Lazzarini.

## Stato

Versione 0.8.3. Le prove finali sono state fatte su metodi di Apache Commons Lang, Apache Commons CLI e
spring-petclinic, con due modelli (qwen2.5-coder:7b e qwen3.5:9b) e con Randoop come termine di confronto.

## Come funziona

Per ogni metodo il programma esegue questi passi.

1. Copia il progetto in una cartella di lavoro, così l'originale non viene mai modificato.
2. Costruisce il prompt con il codice del metodo e il contesto della classe. Se il prompt supera il limite di
   token, il contesto viene ridotto per livelli (da L1 a L5); il metodo da testare non viene mai tolto.
3. Invia il prompt al modello tramite Ollama ed estrae dalla risposta la classe di test.
4. Aggiunge in modo automatico gli import mancanti, senza usare un tentativo del modello.
5. Esegue `mvn test` sulla sola classe di test generata.
6. Se il test non compila o fallisce, rimanda al modello il test e un riassunto degli errori di Maven, fino al
   numero massimo di tentativi (3 in modo predefinito).
7. Alla fine valuta il tentativo migliore. I test che falliscono non vengono cancellati, ma disattivati con
   `@Disabled("Fallisce sul codice attuale: <motivo>")`, così restano visibili e si possono controllare.
   Se nessun tentativo compila, toglie i soli metodi di test che non compilano e valuta il resto.
8. Misura con JaCoCo la copertura di righe e branch del metodo, prima e dopo la disattivazione dei test che
   falliscono, e salva tutto nella cartella della prova.

## Requisiti

- JDK 21 o successivo (le prove sono state fatte con Temurin 25)
- Maven nel PATH
- Ollama in esecuzione, con il modello da usare già scaricato (per esempio `ollama pull qwen2.5-coder:7b`)
- Solo per il confronto: Randoop 4.3.4 (`randoop-all-4.3.4.jar`)

Gli script in `scripts\` sono file `.bat` per Windows, il sistema usato per le prove.

## Compilazione

    cd C:\dev\llm-unit-test-gen
    mvn -q package

Il comando esegue anche i test del prototipo (38 test JUnit 5 in `src/test/java`) e crea
`target\llm-unit-test-gen.jar`. Se un test fallisce il jar non viene creato.
Per compilare senza eseguire i test: `mvn -q -DskipTests package`.

## Uso

Generazione dei test per un metodo:

    java -jar target\llm-unit-test-gen.jar --project C:\dev\progetti-input\commons-lang ^
      --source src/main/java/org/apache/commons/lang3/ArrayUtils.java --method rotate ^
      --model qwen2.5-coder:7b --prompt v4 --num-ctx 7168 --num-predict 3072 --out runs

Sui progetti Apache e su spring-petclinic serve anche l'opzione `--mvn` con cui gli script saltano i controlli
di licenze, stile e formattazione, che altrimenti bloccano la compilazione dei test generati (vedi
`scripts\prove_finali.bat`).

Opzioni principali (l'elenco completo si ottiene con `java -jar target\llm-unit-test-gen.jar --help`):

| Opzione | Significato | Predefinito |
| --- | --- | --- |
| `--project` | progetto Maven da testare (non viene modificato) | obbligatoria |
| `--source` | file della classe, relativo al progetto | obbligatoria |
| `--method` | metodo da testare | obbligatoria |
| `--model` | modello di Ollama | `qwen2.5-coder:7b` |
| `--prompt` | versione dei prompt (`v1`–`v4`); le prove finali usano `v4` | `v2` |
| `--max-attempts` | tentativi totali, compresa la prima generazione | 3 |
| `--num-ctx` | dimensione del contesto del modello, in token | 4096 |
| `--num-predict` | lunghezza massima della risposta, in token | 2048 |
| `--temperature`, `--seed` | parametri di esecuzione, fissati per la ripetibilità | 0, 42 |
| `--think false` | disattiva il ragionamento dei modelli Qwen3 / Qwen3.5 | non inviato |
| `--dry-run` | costruisce e salva solo il prompt, senza modello e senza Maven | |
| `--out` | cartella dei risultati | `runs` |

Altre modalità:

- `--randoop <jar> --sessions <file;...> --out <dir>`: confronto con Randoop sugli stessi metodi;
- `--reevaluate <cartella> --inputs <cartella>`: rivaluta prove già fatte senza chiamare il modello;
- `--mockito-analysis "<cartella>" --out <file>`: conta mock, stub e verify nei test già generati.

I nomi usati nelle versioni precedenti (`--sessioni`, `--tempo`, `--rivaluta`, `--progetti`, `--analisi-mockito`)
restano accettati.

## Script delle prove

Gli script si lanciano dalla cartella del prototipo, dopo la compilazione.

| Script | A cosa serve |
| --- | --- |
| `scripts\prove_finali.bat <sessione> [tutto\|7b\|9b]` | prove finali con i due modelli sui metodi di una sessione |
| `scripts\prove_randoop.bat [secondi] [sessioni]` | confronto con Randoop |
| `scripts\rivaluta.bat <cartella>` | recupero dei test che compilano nelle prove già fatte |
| `scripts\analisi_mockito.bat` | analisi dell'uso di Mockito nei test generati |
| `scripts\prove_sviluppo.bat <gruppo> <prompt>` | prove di sviluppo su un progetto piccolo (biblioteca-dev) |

Una sessione è un file di testo in `sessioni\` con una riga per metodo, nella forma
`progetto|percorso della classe|metodo`. Le prove già completate vengono saltate, quindi rilanciando lo stesso
comando si riprende da dove ci si era fermati.

## Risultati

Ogni prova ha una cartella propria, con nome `<data-ora>_<versione>_<modello>_<prompt>_<metodo>`, che contiene:

- `result.json`: esito, tentativi, tempi, test generati e validi, copertura, versioni degli strumenti;
- `attemptN_prompt.txt` e `attemptN_response.txt`: che cosa è stato chiesto al modello e che cosa ha risposto;
- `attemptN_<Classe>.java.txt` e `attemptN_maven.txt`: il test estratto e l'output di Maven;
- `FINAL_<Classe>.java.txt`: il test valutato;
- `copertura_prima_jacoco.xml`: la copertura con tutti i test;
- `potatura\`: test disattivati con il motivo, classe con `@Disabled` e copertura dopo la disattivazione;
- `recupero_compilazione\`: presente solo se nessun tentativo compilava.

Gli script aggiungono anche una riga per prova a `riepilogo.txt`. Le prove finali sono in `runs\finali\`, quelle
di sviluppo in `runs\sviluppo\`.

## Struttura del codice

Tutte le classi sono nel pacchetto `it.unife.llmtestgen`.

| Classe | Ruolo |
| --- | --- |
| `Main`, `Config` | avvio e lettura delle opzioni |
| `GenerationRun` | una prova su un metodo: copia di lavoro, ciclo, scelta del tentativo da valutare, recupero, valutazione, `result.json` |
| `RepairLoop` | ciclo generazione, compilazione ed esecuzione, riparazione |
| `CompileRescue` | recupero dei test che compilano quando nessun tentativo compila |
| `Evaluation` | copertura, disattivazione dei test che falliscono, test sospetti |
| `Reevaluation` | `--reevaluate`: recupero e valutazione delle prove già fatte, senza chiamare il modello |
| `DryRun` | `--dry-run`: costruzione del solo prompt, senza modello né Maven |
| `RunNames` | nomi delle cartelle delle prove e intestazione di `riepilogo.txt` |
| `WorkspaceCopier` | copia del progetto nella cartella di lavoro |
| `SourceReader`, `JavaOutline` | lettura della classe, estrazione del metodo e struttura essenziale delle classi |
| `ContextBuilder` | contesto adattivo a livelli L1–L5 |
| `PromptBuilder` | composizione dei prompt dai modelli in `src/main/resources/prompts` |
| `OllamaClient` | chiamata al modello tramite l'API di Ollama |
| `CodeExtractor` | estrazione del codice dalla risposta, con recupero delle risposte troncate |
| `ImportFixer` | aggiunta automatica degli import mancanti |
| `MavenRunner`, `OutcomeClassifier`, `Outcome` | esecuzione di Maven ed esito del tentativo |
| `FeedbackBuilder` | riassunto degli errori di Maven da rimandare al modello |
| `SurefireReport`, `JacocoReport` | lettura degli esiti dei test e della copertura |
| `Pruner` | disattivazione con `@Disabled` dei test che falliscono |
| `JavaText` | lettura del codice Java come testo: commenti, stringhe, graffe |
| `Processes`, `FileUtils` | avvio dei programmi esterni, cancellazione di cartelle, pulizia dei report |
| `EnvInfo` | versioni degli strumenti, salvate per la ripetibilità |
| `RandoopRun` | confronto con Randoop |
| `MockitoAnalysis` | analisi dell'uso di Mockito |

## Limiti noti

- La lettura del codice Java si basa sul conteggio delle graffe e non su un parser completo.
- I test che falliscono possono dipendere da un valore atteso sbagliato dal modello o da un difetto del codice:
  per questo vengono disattivati e non corretti in automatico.
- Senza GPU ogni prova richiede diversi minuti per metodo (fino a circa 20 minuti con il modello 9B e 3 tentativi).

## Licenza

Da definire.
