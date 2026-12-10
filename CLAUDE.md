# llm-unit-test-gen – istruzioni per Claude Code

Prototipo dell'internato #61 (Unife, prof. Lazzarini): genera test JUnit 5 per un metodo Java con modelli
locali via Ollama, li esegue con Maven, ripara gli errori e misura la copertura con JaCoCo.
Il README descrive il funzionamento; PROVA.md contiene tutti i comandi e la storia delle modifiche.

## Regole di lavoro (obbligatorie)

- Rispondi sempre in italiano.
- Prima di creare file o fare modifiche, descrivi l'idea e aspetta l'ok. Poi mostra la modifica (diff)
  e applicala solo dopo un secondo ok.
- Git: NON eseguire tu add, commit, push, tag. Scrivi i comandi e lascia che li lanci Tudor dal terminale
  (vuole imparare i comandi). Puoi usare liberamente i comandi di sola lettura (git status, git diff, git log).
- Comandi, spiegazioni e istruzioni da conservare vanno solo in PROVA.md, in una nuova sezione in fondo,
  e devi dire ogni volta cosa hai aggiunto. Non creare altri file di appunti.
- Ogni modifica al prototipo va segnata nel registro ore (lo tiene Tudor in un'altra chat): alla fine di ogni
  passo ricorda di chiedere quanto tempo ha lavorato davvero.
- Niente esecuzioni lunghe (prove complete con i modelli) la sera o di notte: proponi solo prove brevi.
- Correggi Tudor quando dice o propone qualcosa di sbagliato.
- Per README, commenti e testi: scrittura sobria e precisa, senza i segni tipici della scrittura generata
  dall'IA (vedi la guida Wikipedia "Signs of AI writing").

## Ambiente

- Windows, cmd e PowerShell; JDK 25 (Temurin), Maven, Ollama con qwen2.5-coder:7b e qwen3.5:9b.
- I file Java nel repository hanno a capo CRLF nella copia di lavoro (core.autocrlf): non riscrivere interi file
  cambiando gli a capo, altrimenti il diff diventa illeggibile.
- Progetti di prova in C:\dev\progetti-input (commons-lang, commons-cli, spring-petclinic, biblioteca-dev).
  Cartella per le verifiche: C:\dev\_verifica (fuori dal repository).

## Comandi principali

    mvn -q package                 compila ed esegue i 42 test del prototipo (nessun output = tutto ok)
    mvn -q -DskipTests package     solo compilazione
    java -jar target\llm-unit-test-gen.jar --help

## Vincoli della pulizia del codice

La pulizia NON deve cambiare il comportamento: le prove finali gia' fatte devono restare valide.
- La versione resta 0.8.3 (e' una pulizia, non una nuova versione per le prove).
- Non modificare i file in src/main/resources/prompts, la costruzione del contesto o del prompt, i nomi
  delle cartelle e dei file prodotti dalle prove, il formato di result.json e di riepilogo.txt.
- Non toccare la cartella runs/ (risultati delle prove).
- Descrivi il comportamento in termini di cosa fa il programma: i nomi delle classi possono cambiare, ma il
  capitolo 3 della relazione descrive il comportamento, che deve restare identico.

## Verifica obbligatoria dopo ogni passo (vedi PROVA.md, sezioni "Pulizia passo 3" e "Pulizia passo 4")

1. `mvn -q package` senza output (42 test che passano, o di piu' se ne aggiungiamo).
2. Prompt invariati: passi A, C, D di PROVA.md (dry-run dei 40 metodi delle sessioni 1-4 prima e dopo,
   confronto in PowerShell: deve stampare solo 40).
3. Prove reali brevi con lo stesso risultato di quelle gia' fatte (stessi comandi del passo 4 in PROVA.md):
   - 7B su PetTypeFormatter.parse: PASS al 1o tentativo, 3 test su 3, righe e branch 100%;
   - 7B su OwnerController.processFindForm: TEST_FAILURE in 3 tentativi, 2 test su 5, dopo la potatura
     righe 47,1% e branch 33,3%;
   - se il passo tocca Randoop o la rivalutazione: anche i controlli B e C del passo 4.
   Il codice modificato deve essere eseguito almeno una volta da una di queste verifiche.
4. Se il passo tocca recupero o valutazione: anche il controllo D (PROVA.md, "Pulizia passo 5"), rivalutazione
   della prova di Util.stripLeadingAndTrailingQuotes prima e dopo, confronto che deve stampare solo 5.

## Stato della pulizia

- Fatti: passo 1 (versioni, import, metodi inutilizzati), passo 2 (38 test JUnit 5), passo 3 (classe JavaText,
  correzione di "//" dentro le stringhe, 42 test), passo 4 (classi Processes e FileUtils), README riscritto,
  passo 5 (GenerationRun diviso in RepairLoop, Evaluation, CompileRescue, Reevaluation, DryRun, RunNames;
  .gitattributes per tenere i prompt con a capo LF).
- Da fare:
  - Passo 6: opzioni a riga di comando e script .bat coerenti; RandoopRun deve usare il nome semplice della
    classe per le cartelle.
- Decisioni ancora aperte (chiedere a Tudor prima di toccarle):
  - punto 12: lingua delle opzioni a riga di comando (oggi miste, per esempio --rivaluta e --num-ctx);
  - punto 16: i commenti con le versioni nel codice (es. "v0.6.3: ...") restano o si tolgono;
  - a capo dei file di runs/ in una copia nuova del repository (CRLF): aggiungere runs/ al .gitattributes?
    Finche' non si decide, --rivaluta si lancia sulle prove del checkout principale (PROVA.md, passo 5);
  - clone su Windows: le cartelle Randoop gia' in runs/ richiedono git -c core.longpaths=true clone.
