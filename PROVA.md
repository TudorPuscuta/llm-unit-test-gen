# Prima prova (smoke test)

> **Nota (18/11/2026):** le cartelle `ollama-eval`, `_esperimenti` e `_revisione-v030/v040` sono state spostate in `C:\dev\_archivio\`. I comandi delle prime sezioni che usano `C:\dev\ollama-eval` vanno letti come `C:\dev\_archivio\ollama-eval`. I progetti di prova sono tutti in `C:\dev\progetti-input\`.

> **Nota (18/11/2026):** le prove fatte durante lo sviluppo (archivio-v0.2.0 ... v0.5.0, prova-v030, prova-v060, prova-script-finali, pilota-v0.6.0) sono in `runs\sviluppo\`; le prove finali della tesi sono in `runs\finali\v0.6.0\`. I percorsi `runs\archivio-...` e `runs\prova-...` scritti nelle sezioni precedenti vanno letti con `sviluppo\` davanti; il comando `move runs\finali-v0.6.0 runs\prova-script-finali` qui sotto e' gia' stato eseguito.

Prerequisiti: Ollama avviato, modello scaricato, `mvn` nel PATH, JDK 21+ (verifica con `java -version`).

## 1. Compilare il prototipo
    cd C:\dev\llm-unit-test-gen
    mvn -q -DskipTests package
(crea target\llm-unit-test-gen.jar)

## 2. Lanciare sul progetto di prova
    ollama stop qwen2.5-coder:7b
    java -jar target\llm-unit-test-gen.jar --project C:\dev\ollama-eval --source src/main/java/it/unife/prova/OrderService.java --method totalPrice --model qwen2.5-coder:7b --out C:\dev\llm-unit-test-gen\runs

Per Qwen3 / Qwen3.5 aggiungi `--think false`.

## 3. Dove trovi i risultati
runs\<data>_<modello>_OrderService.totalPrice\
  result.json            esito, token/s, tempi, import aggiunti
  attemptN_prompt.txt    cosa e' stato chiesto al modello
  attemptN_response.txt  cosa ha risposto
  attemptN_*.java.txt    il test estratto (vedi nota sotto)
  attemptN_maven.txt     output completo di Maven
  FINAL_*.java.txt       solo se un tentativo passa
  workspace\             copia del progetto (l'originale non viene toccato)

---
# Appunti e comandi (aggiornato a ogni nuova istruzione)

## Cosa fa `mvn -q -DskipTests package`
- `package`: fase di Maven che compila, copia i prompt e crea target\llm-unit-test-gen.jar
  (il plugin shade ci mette dentro anche Jackson). Maven esegue tutte le fasi fino a quella.
- `-DskipTests`: salta i test del prototipo (per ora non ce ne sono).
- `-q`: stampa solo gli errori. Nessun output = ok; controlla che esista il jar.
- Diverso da `mvn test`: quello esegue i test ma non crea il jar. Il prototipo lancia `mvn test`
  da solo sul progetto indicato con --project.
- La prima volta scarica librerie (serve internet), poi e' piu' veloce.

## Come funzionano i prompt
I file in src/main/resources/prompts/ sono modelli di testo. I segnaposto {{NOME}}
vengono sostituiti dal programma a ogni esecuzione; non vanno compilati a mano.

generate_v1.txt (primo tentativo)
  {{CLASS}}          nome della classe
  {{METHOD}}         nome del metodo (--method)
  {{PACKAGE_RULE}}   regola sul package del test
  {{CLASS_SOURCE}}   codice completo della classe
  {{METHOD_SOURCE}}  codice del solo metodo
  {{CONTEXT}}        codice delle altre classi del progetto usate dalla classe

repair_v1.txt (tentativi successivi): gli stessi, piu'
  {{PROBLEM}}, {{FEEDBACK_TITLE}}  non compila / test falliti
  {{FEEDBACK}}                     errori di Maven, accorciati
  {{TEST_CODE}}                    il test scritto dal modello

Il prompt realmente inviato si trova in runs/<prova>/attemptN_prompt.txt.
Se si modifica il testo dei modelli bisogna ricompilare (mvn -q -DskipTests package),
perche' finiscono dentro il jar. Cambiare un prompt cambia la condizione sperimentale:
le prove con prompt diversi non vanno confrontate senza dirlo (per questo il suffisso _v1).

## Git (da terminale)
    cd C:\dev\llm-unit-test-gen
    echo runs/>> .gitignore
    git status
    git add .
    git commit -m "Prototipo v0.1: ciclo genera, compila/esegui, ripara con Ollama"

## Nota: nomi dei file nella cartella runs\<prova>\
attemptN_<Classe>.java.txt e FINAL_<Classe>.java.txt sono solo copie da leggere. Hanno estensione .txt
perche' una classe pubblica Java deve stare in un file con lo stesso nome della classe: con un nome
diverso (attempt1_...) l'editor segnala "class ... is public, should be declared in a file named ...".
Il test vero, quello eseguito da Maven, sta in runs\<prova>\workspace\src\test\java\...\<Classe>.java.
(Dopo questa modifica serve ricompilare: mvn -q -DskipTests package. Le prove fatte prima hanno ancora i .java.)

## Esempio da ricordare: un test che passa ma e' debole
Prova del 14/11/2026: OrderService.totalPrice, qwen2.5-coder:7b, prompt v1 generico, 1 tentativo.
Esito PASS (4 test, 0 falliti, Maven 14 s; LLM 110 s, 6,63 tok/s). "PASS" vuol dire solo che il test
compila e passa, non che sia un buon test:
- ZeroValues usa due ordini che danno entrambi 0 (0*100 e 3*0): non distingue il codice giusto da uno
  che ignora la quantita'. Meglio un ordine a zero e uno con valore diverso da zero.
- reset(repository) nel @BeforeEach e' inutile (MockitoExtension resetta gia' i mock); import non usati.
- Buono: Mockito per il repository, caso normale, lista vuota, cliente non trovato con assertThrows.
Per la relazione: e' il motivo per cui servono copertura (JaCoCo) e mutazione (PIT) oltre al "passa/non passa".

## Prove con piu' modelli (stesso metodo, stesse condizioni)
Prima di ogni modello: ollama stop <modello precedente> (la memoria sotto pressione falsa i tempi).
Controlla i nomi con: ollama list

    java -jar target\llm-unit-test-gen.jar --project C:\dev\ollama-eval --source src/main/java/it/unife/prova/OrderService.java --method totalPrice --model <nome> --think false --out C:\dev\llm-unit-test-gen\runs

- Qwen3 8B: --model qwen3:8b --think false  (oppure il tuo modello creato col Modelfile)
- Qwen3.5 9B: usa il tuo modello creato col Modelfile (es. qwen35-test-9b): ha presence_penalty 0.
  Il prototipo NON invia presence_penalty, quindi col nome "qwen3.5:9b" crudo avrebbe il default 1.5
  del modello e la prova non sarebbe confrontabile con le tue di ieri.
- Da confrontare nel result.json: finalOutcome, attemptsUsed, tokensPerSecond, llmSeconds, importsAdded.

## Prova del 14/11/2026: confronto a parita' di condizioni (OrderService.totalPrice, prompt v1 generico)
Condizioni uguali per tutti: temperature 0, seed 42, num_ctx 4096, num_predict 2048, max 3 tentativi, think false (Qwen3/3.5).
| modello                | esito              | test | tok/s     | tempo totale |
| qwen2.5-coder:7b       | PASS al 1o         | 4/4  | 6,63      | 124 s        |
| qwen3:8b               | PASS al 1o         | 7/7  | 5,16      | 177 s        |
| qwen35-test-9b (pen. 0)| FALLITO (3 tent.)  | 0/2  | 5,06-5,50 | 1019 s       |

Cosa e' successo al 9B (da tenere come dato, a pari condizioni):
- Tentativo 1: ciclo di ripetizione, la riga "import ...CloseableResource;" ripetuta fino a 2048 token (408 s), nessun codice.
- Tentativo 2: il prompt di riparazione conteneva la risposta piena di ripetizioni; stesso ciclo (1723 token, 437 s).
- Tentativo 3: test corto senza @ExtendWith(MockitoExtension.class): @Mock non inizializzato, NullPointerException
  (2 errori); classe chiamata OrderServiceTest invece di OrderServiceLlmTest.
- Ipotesi (NON verificata): decodifica deterministica (temperature 0) con presence_penalty 0 favorisce i cicli.
- Difetti del prototipo emersi: (a) la risposta senza codice viene rimandata al modello nel prompt di riparazione;
  (b) una risposta tagliata dal limite di token non e' distinta da "nessun codice". Correzioni proposte, non ancora applicate.

## Prova con condizioni "ideali" per il 9B (una sola variabile cambiata: presence_penalty)
Si usa il modello originale, che ha presence_penalty 1,5 di default (il tuo qwen35-test-9b lo aveva messo a 0):
    ollama stop qwen35-test-9b
    java -jar target\llm-unit-test-gen.jar --project C:\dev\ollama-eval --source src/main/java/it/unife/prova/OrderService.java --method totalPrice --model qwen3.5:9b --think false --out C:\dev\llm-unit-test-gen\runs
Controlla il nome esatto con ollama list. Non e' un confronto alla pari: va riportata a parte, dichiarando la differenza.

## RAM del portatile (controllo del 14/11/2026)
2 slot SODIMM, entrambi occupati: 2 x 8 GB Samsung M471A1K43EB1-CWE (DDR4-3200). MaxCapacity dichiarata da Windows: 32 GB.
Aggiornare significherebbe sostituire entrambi i moduli (2 x 16 GB DDR4-3200 SODIMM). Prima di comprare controllare il manuale
del modello esatto del portatile: il valore di Windows puo' essere sbagliato. Non serve per il nucleo del tirocinio.

## Modifiche v0.1.1 (14/11/2026, dopo la prova del 9B)
- Nuovo esito TRUNCATED: se la risposta arriva al limite di token (num_predict) viene scartata, senza lanciare Maven.
- Dopo TRUNCATED o NO_CODE il tentativo successivo riparte dal prompt di generazione (con una riga in piu'),
  invece di rimandare al modello la risposta sbagliata.
- result.json registra promptTokens per ogni tentativo; se prompt + num_predict superano num_ctx compare
  contextWarning e un avviso in console (il prompt potrebbe essere stato tagliato).
- Dopo la modifica: mvn -q -DskipTests package. Le prove precedenti restano valide: con risposta normale il comportamento non cambia.

## Risultato della prova "ideale" del 9B (14/11/2026, qwen3.5:9b con presence_penalty di default 1,5)
Esito: PASS al 3o tentativo, 6 test, 585 s totali (LLM 189 + 202 + 179 s; 822 / 841 / 811 token; 5,5-6,1 tok/s).
promptTokens 504 / 1227 / 1357: sempre dentro num_ctx 4096 (nessun contextWarning). Nessun ciclo di ripetizione.
- Tentativo 1: usa @ParameterizedTest/@ValueSource ma junit-jupiter-params non e' nel pom di ollama-eval: COMPILE_ERROR.
  ImportFixer ha aggiunto MockitoExtension.
- Tentativo 2: il modello rimanda quasi lo stesso codice (stessi import params): ancora COMPILE_ERROR. La riparazione non ha avuto effetto.
- Tentativo 3: toglie il test parametrico e passa. Il feedback conteneva "cannot find symbol ... class ParameterizedTest".
- Con 1 prova per modello non e' provato che la causa del fallimento precedente sia solo presence_penalty 0, ma e' l'unica
  differenza di impostazione tra le due prove (il resto: temperature 0, seed 42, num_ctx 4096, num_predict 2048, think false).
Tabella riassuntiva (stesso metodo, prompt v1 generico):
| qwen2.5-coder:7b            | PASS 1o tentativo | 4 test | 124 s  |
| qwen3:8b                    | PASS 1o tentativo | 7 test | 177 s  |
| qwen35-test-9b (pen. 0)     | FALLITO           | 0/2    | 1019 s |
| qwen3.5:9b (pen. default)   | PASS 3o tentativo | 6 test | 585 s  |
Problemi del prototipo emersi (non ancora corretti): feedback con righe duplicate (ogni errore compare 2 volte nell'output di Maven)
e percorso accorciato male ("/OrderServiceLlmTest.java:[8,32]"); il prompt non dice quali librerie sono disponibili.

## Modifiche v0.1.2 (14/11/2026): decisioni dopo la prova del 9B
1. Parametri dei modelli: per il confronto principale si usano i modelli ORIGINALI (non quelli creati col Modelfile), cosi'
   ogni modello mantiene i suoi parametri di default (per es. presence_penalty 1,5 del Qwen3.5). Il prototipo imposta solo
   temperature 0, seed 42, num_ctx 4096, num_predict 2048. Tag da usare: qwen2.5-coder:7b, qwen3:8b (--think false), qwen3.5:9b (--think false).
   La prova con qwen35-test-9b (penalty 0) resta come dato a parte (ciclo di ripetizione).
2. Feedback di compilazione: usa solo il primo blocco di errori di Maven (niente duplicati), tiene le righe symbol/location,
   toglie i percorsi (OrderServiceLlmTest.java:[8,32] ...). Verificato sugli output reali dei tuoi tentativi.
3. Prompt v2: come v1 piu' la riga "Use only JUnit 5 (org.junit.jupiter.api), Mockito and the Java standard library. Do not use any
   other library or JUnit module (for example, no @ParameterizedTest)." (anche nel prompt di riparazione).
   Nuova opzione --prompt v1|v2 (default v2). Le prove fatte finora sono tutte v1: per ripeterle uguali usa --prompt v1.
   result.json registra promptVersion.
Dopo la modifica: mvn -q -DskipTests package.

## CRITICITA' PER LA RELAZIONE: lunghezza del prompt e contesto (14/11/2026)
Emersa preparando il progetto di sviluppo biblioteca-dev (non da una prova su un modello).
- Fatto: con num_ctx 4096 e num_predict 2048 restano ~2000 token per il prompt. Il prompt v2 contiene la classe intera, il metodo
  (duplicato, e' gia' dentro la classe) e le classi correlate. Misurato su OrderService: 504 token per circa 2160 caratteri (~4,3 car/token).
- Stima (caratteri / 4, NON misurata con Ollama): i 3 metodi di LoanService (borrow, returnBook, renew) hanno prompt di ~2300 token;
  gli altri 7 metodi di biblioteca-dev tra ~640 e ~1200. Per LoanService prompt + num_predict supera num_ctx: rischio di taglio del
  prompt da parte di Ollama. Il prompt di riparazione e' piu' lungo (include il test scritto dal modello).
- Perche' conta: classi reali sono spesso piu' lunghe di quelle di prova; con modelli locali e contesto piccolo il prompt non puo' contenere
  tutto. Un prompt tagliato in silenzio falserebbe i risultati. Il prototipo (v0.1.1) segnala il rischio con contextWarning e promptTokens
  in result.json, ma non riduce il contesto.
- Opzioni valutate: A) contesto adattivo (ridurre a gradini); B) alzare num_ctx a 8192 (costo di memoria: il 9B sta gia' a 13-14 GB su 16);
  C) escludere i metodi lunghi. Scelta: A.
- Riferimento: "Adaptive Focal Context" di ChatUniTest, paper arXiv 2305.04764, sez. 3.2 (https://arxiv.org/html/2305.04764v2).
  Dal paper: il contesto parte dal metodo e dalla sua classe; puo' aggiungere le firme di metodi e classi da cui dipende; se il prompt supera
  il limite di token elimina i dati meno rilevanti (le ultime parti). Il paper non indica il file di implementazione.
  Codice: https://github.com/ZJU-ACES-ISE/chatunitest-core (MIT). Dal README: PromptGenerator (generateMessages), PromptInfo,
  PromptTemplate, PromptFile: sono candidate, il punto esatto NON e' verificato (da cercare con git clone + findstr).
- Correzione: una frase precedente ("passa solo firme e campi del resto della classe") non e' supportata dal paper; vale quanto sopra.
- Nella relazione: dichiarare che la nostra versione e' "ispirata a" ChatUniTest, con livelli di riduzione propri, e che il livello usato
  per ogni tentativo e' registrato (contextLevel) cosi' si sa quando un risultato dipende da un contesto ridotto.
- Limite da dichiarare: stima dei token basata sui caratteri; scansione delle parentesi graffe invece di un parser Java completo.

## Letto il codice di ChatUniTest (chatunitest-core, 14/11/2026): dove sta il "contesto focale adattivo"
(Aggiorna la nota precedente: il punto ora e' verificato. Repository clonato in C:\dev\letteratura\chatunitest-core; copie dei file letti in C:\dev\letteratura\estratti.)
- Punto esatto: zju/cst/aces/prompt/template/PromptTemplate.java, metodo renderTemplate (commento nel codice "adaptive foal context", sic),
  righe ~81-103 della copia letta.
- Come funziona (dalla lettura del codice, non provato): il metodo cerca nel template FreeMarker i segnaposto semplici ${nome}, nell'ordine in cui
  compaiono. Genera il prompt; se supera maxPromptTokens, svuota il segnaposto che compare PER ULTIMO nel template e rigenera, finche' sta nel limite
  o non restano segnaposto. Quindi "meno rilevante" = "piu' in fondo nel file .ftl".
- Contesto di base (prompt/initial.ftl): il metodo focale intero (full_fm, preso da PromptInfo.context = solo metodo focale), le FIRME degli altri
  metodi della classe (other_method_sigs), una descrizione breve delle classi da cui dipende (c_deps: nel costruttore; m_deps: nei parametri e nel corpo),
  e, se esistono, esempi di uso del metodo nel progetto. La classe NON viene passata per intero: la riduzione e' gia' nella costruzione di base.
- Limite di token: Config.maxPromptTokens, default 2600; quando e' noto il modello vale 2/3 della lunghezza di contesto (il resto e' per la risposta).
  I token sono contati con la libreria jtokkit e il tokenizer di GPT-3.5 (OpenAI): per modelli locali e' solo una stima.
- Riparazione (PromptGenerator.processRepair): budget per il messaggio di errore = maxPromptTokens meno i token di test + firma + classe + contesto,
  con un minimo (minErrorTokens, default 500); ogni riga di errore viene aggiunta solo se ci sta ancora nel budget; se una riga non ci sta viene saltata, ma il ciclo continua e prova le righe successive (piu' corte).
  Se il prompt supera comunque il limite, RepairImpl scarta il metodo ("Exceed max prompt tokens ... Skipped"), non invia un prompt tagliato.
- Altri valori: maxRounds default 5. Il parsing usa JavaParser (ClassParser, PromptInfo importa com.github.javaparser).
- Osservazioni critiche (mie, da lettura): (1) l'ordine di riduzione dipende dalla posizione nel file .ftl, fragile; (2) i segnaposto dentro i cicli
  (c_deps, m_deps) non sono riconosciuti dall'espressione regolare, quindi non vengono mai ridotti da questo ciclo; (3) se la riduzione prosegue
  arriva a svuotare anche full_fm (il metodo focale); (4) variabili di ciclo come ${key} vengono "svuotate" senza effetto e fanno rigenerare il testo.
- Per noi: riusiamo l'IDEA (base ridotta + riduzione a gradini + scarto del metodo se non sta + budget per l'errore), con ordine di riduzione scritto
  nel codice e non nel template, e registrando il livello usato. Licenza MIT: se si copiasse codice va mantenuto l'avviso; qui si scrive codice nostro "ispirato a".

## Perche' usiamo biblioteca-dev per provare la v3 (14/11/2026)
- Dimensioni: i metodi di LoanService (borrow, returnBook, renew) danno prompt da ~2300 token (STIMA chars/4, non misurata) con il codice attuale;
  con num_ctx 4096 e num_predict 2048 restano ~2000 token per il prompt -> sono i casi che mettono in crisi la v2.
  Gli altri metodi vanno da ~640 (membershipFee) a ~1180 (sendReminders) token: servono da controllo (la v3 non deve peggiorare dove la v2 funziona).
- Progetto nostro: sappiamo cosa deve fare ogni metodo, quindi possiamo giudicare se un test che passa e' buono o solo debole.
- Primo passo della v3: misurare i token veri con Ollama (prompt_eval_count) invece di fidarci della stima a caratteri.
- Piano di confronto: stessi 10 metodi con v2 e v3, stesso modello e stessi parametri; si confrontano esito, tentativi, livello di contesto
  (contextLevel in result.json) e tempo. Si parte dal 7B (piu' veloce); se i dati sono interessanti si ripete con gli altri due modelli.
- Limite da dichiarare nella relazione: un solo progetto piccolo e inventato da noi non basta per dire che la v3 funziona in generale;
  dopo la risposta del professore (lunedi') serve almeno un progetto reale.
- Posizione: C:\dev\progetti-input\biblioteca-dev, con repository Git proprio (git init fatto da te in terminale).

## v0.2.0: prompt v3 con contesto adattivo (14/11/2026)
Decisioni (approvate): v3 e' una versione nuova (--prompt v3), v1/v2 restano identiche (verificato: stessi prompt v2 byte per byte sui 10 metodi
di biblioteca-dev, 184.376 caratteri confrontati). Default resta v2 finche' la v3 non e' provata. Stima token = caratteri / 3,5 (prudente).
- Livelli (ordine scritto nel codice, ContextBuilder.java; il metodo da testare non viene mai tolto):
  L1 import + classe ridotta (campi, costruttori interi, metodo intero, firme degli altri metodi) + classi collegate intere
  L2 come L1 ma classi collegate ridotte a firme
  L3 come L2 ma solo le classi collegate usate dal metodo (tipi nominati nel metodo + tipi dei campi che il metodo usa)
  L4 come L3 senza le firme degli altri metodi
  Se nemmeno L4 sta nel budget -> esito SKIPPED_CONTEXT, il modello non viene chiamato.
- Budget = num_ctx - num_predict - 64 (con i valori di default: 4096 - 2048 - 64 = 1984 token).
- Riparazione: il test conta nel budget; se il prompt non sta, si accorcia l'errore riga per riga (minimo 300 token, come
  minErrorTokens di ChatUniTest); se nemmeno cosi' c'e' spazio si scende di livello; oltre L4 -> SKIPPED_CONTEXT.
- result.json, per ogni tentativo: estimatedTokens, contextLevel, budget, levelsTried (stima per ogni livello provato),
  piu' promptTokens (quelli veri contati da Ollama) -> servono per verificare la stima.
- JavaOutline.java: legge la classe contando le graffe, ignorando commenti, stringhe, caratteri e text block; gestisce CRLF.
  NON e' un parser Java completo (limite da dichiarare). Provato su tutti i file di biblioteca-dev e del prototipo.
- --dry-run: costruisce e salva solo il prompt di generazione (prompt.txt + result.json in runs\<data>_dryrun-<versione>_<Classe>.<metodo>),
  senza chiamare il modello ne' Maven. Esempio:
  java -jar target\llm-unit-test-gen.jar --project C:\dev\progetti-input\biblioteca-dev --source src/main/java/it/unife/biblioteca/LoanService.java --method borrow --prompt v3 --dry-run --out C:\dev\llm-unit-test-gen\runs

### Risultati del dry-run (stime a caratteri / 3,5, non token veri)
| Metodo | v2 caratteri | v2 stima | v3 caratteri | v3 stima | livello v3 |
|---|---|---|---|---|---|
| LoanService.borrow | 9364 | 2676 | 5894 | 1684 | L1 |
| LoanService.returnBook | 9370 | 2678 | 5913 | 1690 | L1 |
| LoanService.renew | 9419 | 2692 | 5964 | 1704 | L1 |
| FeeCalculator.lateFee | 2954 | 844 | 2013 | 576 | L1 |
| MemberService.register | 3719 | 1063 | 2514 | 719 | L1 |
| BookCatalog.search | 3112 | 890 | 2146 | 614 | L1 |
| DiscountPolicy.membershipFee | 2548 | 728 | 1833 | 524 | L1 |
| IsbnValidator.isValid | 2932 | 838 | 1653 | 473 | L1 |
| ReportService.overdueSummary | 3808 | 1088 | 3254 | 930 | L1 |
| ReminderService.sendReminders | 4713 | 1347 | 3798 | 1086 | L1 |
- Osservazioni: in generazione tutti stanno al livello 1 (v3 riduce il prompt di circa il 37% sui metodi di LoanService, 15-44% sugli altri).
  I livelli 2-4 riducono poco su questo progetto (borrow, provato con budget piu' piccoli: L1 1684, L2 1354, L3 1306, L4 1263): il grosso e' la classe stessa.
- PROBLEMA trovato: in riparazione, con un test di ~3.900 caratteri, il prompt di borrow NON sta in 1984 token a nessun livello
  (stima L4 senza errore ~2.360) -> con num_ctx 4096 la v3 salterebbe le riparazioni di LoanService. Anche la v2 non ci sta:
  manda un prompt troppo lungo e Ollama lo taglia (contextWarning). Decisione da prendere su num_ctx (vedi opzioni nel messaggio del 14/11).
- DECISIONE (14/11, opzione A): nelle nuove prove si usa --num-ctx 6144 sia per v2 sia per v3 (budget v3 = 6144 - 2048 - 64 = 4032 token).
  Il default nel codice resta 4096, cosi' le prove gia' fatte restano riproducibili: il 6144 si passa sempre esplicitamente.
  Prima prova col 7B; durante la prova controllare la RAM con:  ollama ps   (colonna SIZE) e Gestione attivita'.
  Se col 9B la RAM non basta, per quel modello si valuta l'opzione C (ripartire dalla generazione con un riassunto dell'errore).
- Applicata il 14/11/2026. Dopo ogni modifica al codice: mvn -q -DskipTests package
  Prima prova v3 (7B, num_ctx 6144):
  java -jar target\llm-unit-test-gen.jar --project C:\dev\progetti-input\biblioteca-dev --source src/main/java/it/unife/biblioteca/LoanService.java --method borrow --model qwen2.5-coder:7b --prompt v3 --num-ctx 6144 --out C:\dev\llm-unit-test-gen\runs
  Stessa prova con v2 per il confronto: stesso comando con --prompt v2.

## Prima prova v3 vs v2 (14/11/2026, qwen2.5-coder:7b, num_ctx 6144, LoanService.borrow, 1 prova per versione)
| | v3 | v2 |
|---|---|---|
| Esito | TEST_FAILURE dopo 3 tentativi | TEST_FAILURE dopo 3 tentativi |
| promptTokens veri (gen / rip.) | 1377 / 2180 | 2177 / 2933-2942 |
| Stima a 3,5 car/token (gen / rip.) | 1684 / 2574 | 2676 / 3619-3634 |
| Tempo totale | 667 s | 884 s |
| Livello di contesto | L1 sempre | - |
- Calibrazione: i token veri corrispondono a 4,1-4,3 caratteri per token -> la stima a 3,5 sovrastima del 18-23%: e' prudente, la teniamo.
- v3 manda il 37% di token in meno in generazione e il 26% in meno in riparazione; tempo totale -25%. MA il tempo dipende anche da
  quanti token scrive il modello (839 vs 970): con una prova sola e' un'indicazione, non un risultato.
- RAM: ollama ps -> qwen2.5-coder:7b 5,3 GB con CONTEXT 6144; sistema 13,6/15,8 GB (86%). Il 9B con 6144 e' da verificare.
- Causa del fallimento (uguale in v2 e v3, non dipende dal contesto): Mockito "strict stubs". Gli stub messi in @BeforeEach non usati
  da un test fanno fallire il test (UnnecessaryStubbingException); in piu' loans.save(...) non e' stubbato, quindi restituisce null e
  assertNotNull(loan) fallisce.
- Due difetti NOSTRI emersi:
  1. Feedback troppo povero: FeedbackBuilder prende solo le righe [ERROR], quindi il modello ha visto solo "UnnecessaryStubbing";
     le righe sotto (quali stub, a che riga, "remove unnecessary stubbings or use 'lenient' strictness") venivano scartate.
     Inoltre le righe citate (LoanServiceLlmTest.java:41) non sono riconoscibili per il modello, che non vede i numeri di riga.
  2. Tentativi sprecati: in v3 il test e' IDENTICO nei 3 tentativi (verificato con confronto dei file); con temperatura 0 e lo stesso
     prompt la risposta e' sempre la stessa, quindi il 3o tentativo era inutile in partenza (~170-250 s). In v2 il 3o e' uguale al 2o.
  Il carattere "�" nel feedback e' la freccia "»" di Maven letta con la codifica sbagliata (cosmetico).
- Proposte (da approvare): F1 feedback con il dettaglio dell'eccezione e il testo della riga citata; F2 se il codice non cambia,
  il tentativo successivo riceve una nota "il codice non e' cambiato"; se si ripete, ci si ferma.

## v0.2.1: F1 feedback piu' ricco, F2 codice ripetuto (14/11/2026)
Valgono per tutte le versioni dei prompt: da qui le prove v2/v3 vanno rifatte per un confronto equo (finora erano 2).
- F1 (FeedbackBuilder): per i test falliti si prende il blocco di dettaglio di Maven ("[ERROR] Classe.test -- Time elapsed ... <<< FAILURE!"):
  eccezione con nome semplice e messaggio, righe di Mockito sugli stub inutili, posizione nella classe di test; si tolgono le righe dello
  stack e le frasi inutili ("click to navigate", "Clean & maintainable...", "More info..."). Se il formato non e' riconosciuto si usa il
  riepilogo come prima. Per ogni riga citata del test (anche negli errori di compilazione, es. [50,9]) si aggiunge il testo della riga
  ("line 50: assertNotNull(loan);"), perche' il modello non vede i numeri di riga. Limite invariato: 1800 caratteri.
  Provato sull'output Maven reale della prima prova v3 (prima il modello vedeva solo "UnnecessaryStubbing"). Esempio:
    testBorrow_NormalCase: AssertionFailedError: expected: not <null>  (at LoanServiceLlmTest.java:50)
        line 50: assertNotNull(loan);
    testBorrow_LimitReached: UnnecessaryStubbingException:
      unnecessary stubbing in setUp, LoanServiceLlmTest.java:42
        line 42: when(books.findById(102L)).thenReturn(...)
- F2 (GenerationRun): se il codice estratto e' identico a quello del tentativo precedente -> "sameCodeAsPrevious": true in result.json;
  il prompt di riparazione successivo riceve in fondo "Important: Your previous fix did not change the code and the same errors remain.
  You must change the code to fix them." Se il codice e' ancora identico -> ci si ferma ("stopReason" in result.json).
- Il carattere "»" letto male ("�") compariva solo nel riepilogo finale di Maven, che ora si usa solo come riserva.
- F3 (GenerationRun, Config): a fine prova la cartella workspace (copia del progetto + target di Maven) viene cancellata; restano prompt,
  risposte, test (.java.txt), output Maven, FINAL_ e result.json ("workspaceKept" dice se e' rimasta). Con --keep-workspace la si tiene
  (utile per rilanciare a mano mvn test sulla copia). Se Windows non riesce a cancellare qualche file, il programma lo scrive e va avanti.
- Applicate il 14/11/2026. Le prove fatte prima (v0.2.0 e precedenti) sono in runs\archivio-v0.2.0:
  mkdir C:\dev\llm-unit-test-gen\runs\archivio-v0.2.0
  move C:\dev\llm-unit-test-gen\runs\2026* C:\dev\llm-unit-test-gen\runs\archivio-v0.2.0\
  (il dry-run 20261114-165228_dryrun-v3_LoanService.borrow si puo' cancellare: rmdir /s /q <cartella>)

## Prova v0.2.1 (F1+F2+F3) e conclusioni del 14/11/2026 (qwen2.5-coder:7b, num_ctx 6144, LoanService.borrow)
| | v3 | v2 |
|---|---|---|
| Esito | TEST_FAILURE (fermato da F2 al 3o tentativo) | TEST_FAILURE dopo 3 tentativi |
| promptTokens veri (gen / rip.) | 1377 / 2491-2516 | 2177 / 3258-3273 |
| Codice uguale al precedente | tentativi 2 e 3 | tentativo 3 |
| Tempo totale | 541 s | 892 s |
- F1 funziona: il modello ora riceve stub inutili, righe di codice citate e il suggerimento "remove ... or use 'lenient'".
- F2 funziona come rilevazione: in v3 il codice del 2o tentativo e' identico al 1o; il 3o riceve l'avviso ma il modello restituisce
  ancora lo stesso codice -> stopReason. Con max 3 tentativi non fa risparmiare tempo (il 3o era gia' l'ultimo); servira' con piu' tentativi.
- F3 funziona: workspaceKept false, cartelle delle prove senza copia del progetto.
- Riproducibilita': con temperatura 0 e seed 42 la generazione e' identica tra prove ripetute (stessi token e stesso codice).
- Calibrazione: 4,0-4,3 caratteri per token in tutte le prove -> la stima a 3,5 resta prudente.
- CONCLUSIONE: su questo caso il collo di bottiglia non e' piu' il feedback ne' il contesto: il 7B non corregge gli stub in @BeforeEach
  nemmeno con indicazioni esplicite e tende a ricopiare il test che riceve. v3 non peggiora l'esito e costa ~40% di tempo in meno,
  ma con UNA prova su UN metodo non si puo' dire nulla sulla qualita'.
- Idee per domani (da decidere):
  1. stessa prova con qwen3:8b e qwen3.5:9b (--think false): un modello che ragiona meglio corregge gli stub?
  2. prevenire il problema in generazione con una regola nel prompt ("stub inside each test only what that test uses; do not put
     when(...) in @BeforeEach"), come nuova versione dei prompt per non perdere il confronto;
  3. quando il codice si ripete, riprovare con temperatura > 0 o seed diverso invece di fermarsi;
  4. lanciare v3 sugli altri 9 metodi di biblioteca-dev per vedere se il problema e' solo di borrow.
- DA RIVEDERE DOMANI (15/11) con gli altri metodi di biblioteca-dev: (a) il 7B che non corregge e ricopia il test, (b) la v3 con ~40% di
  tempo in meno a parita' di esito, (c) la ripetibilita' con temperatura 0 e seed 42. Oggi sono conclusioni su UNA prova di UN metodo.

## v0.2.2 (15/11/2026): nomi corti delle cartelle e script delle prove di sviluppo
- Nomi delle cartelle delle prove: <MMdd-HHmmss>_<modello abbreviato>_<prompt>_<metodo>, es. 1115-143012_q25c-7b_v3_lateFee.
  Abbreviazioni (GenerationRun.shortModel): qwen2.5-coder:7b -> q25c-7b, qwen3:8b -> q3-8b, qwen3.5:9b -> q35-9b.
  La classe non e' nel nome (e' in result.json). Con progetti reali potrebbero esserci metodi omonimi in classi diverse:
  le cartelle non si sovrascrivono (ora con i secondi), ma allora conviene rimettere la classe. Dry-run: <data-ora>_dryrun_<prompt>_<metodo>.
- Metodi scelti per lo sviluppo (15/11, insieme di sviluppo, NON un campione: da dichiarare nella relazione):
  FeeCalculator.lateFee (logica pura, casi limite, nessun mock), IsbnValidator.isValid (algoritmo con molti rami),
  LoanService.borrow (molte dipendenze, eccezioni, prompt lungo), ReminderService.sendReminders (void, si verifica con verify),
  ReportService.overdueSummary (Map ordinata, lista vuota). Esclusi perche' ripetono aspetti gia' coperti: membershipFee, search,
  register, returnBook, renew.
- Script scripts\prove_sviluppo.bat (da lanciare dalla cartella del prototipo, dopo mvn -q -DskipTests package):
  scripts\prove_sviluppo.bat          tutte (7B v3+v2 sui 4 metodi nuovi, poi 8B v3 e 9B v3 sui 5 metodi; 18 prove)
  scripts\prove_sviluppo.bat 7b       solo un gruppo (anche 8b, 9b); es. sera: scripts\prove_sviluppo.bat 9b & scripts\prove_sviluppo.bat 8b
  Risultati in runs\archivio-v0.2.1: riepilogo.txt (una riga per prova), log_prove.txt (output completo).
  Ripresa: salta le prove che hanno gia' result.json, quindi dopo un'interruzione basta rilanciare lo stesso comando.
  Ctrl+C (poi S) per fermare. Limiti gia' nel prototipo: 15 min per risposta del modello, 5 min per Maven -> nessuna prova resta bloccata.
  Prima di lasciarlo girare da solo: Impostazioni > Sistema > Alimentazione > Sospensione "Mai" con l'alimentatore collegato.
  Stima consumo (non misurata): 30-45 W -> ~0,3 kWh per 8 h, circa 10-15 centesimi.
- Ore: il tempo in cui si seguono le prove va nel Registro come EXTRA al 50% (durata vera), in righe separate, da togliere se non servono.

## Prove di sviluppo del 15/11/2026: gruppo 7B (qwen2.5-coder:7b, num_ctx 6144, script prove_sviluppo.bat 7b)
| metodo | v3 | v2 |
|---|---|---|
| FeeCalculator.lateFee | PASS al 1o (6 test, 104 s) | PASS al 1o (5 test, 85 s) |
| IsbnValidator.isValid | FALLITO (291 s) | FALLITO, fermato da F2 (512 s) |
| ReminderService.sendReminders | FALLITO (526 s) | FALLITO, fermato da F2 (629 s) |
| ReportService.overdueSummary | PASS al 2o (350 s) | PASS al 2o (237 s) |
| (14/11) LoanService.borrow | FALLITO (541 s) | FALLITO (892 s) |
- Lo script funziona (riepilogo.txt e log corretti). Difetto minore: nel log e nel riepilogo l'ora scritta e' quella di FINE della prova.
- v3 e v2 danno lo STESSO esito su tutti e 5 i metodi. Tempo totale sui 4 metodi nuovi: v3 1271 s, v2 1463 s (-13%), ma metodo per metodo
  e' misto (lateFee e overdueSummary piu' veloci con v2). -> Il "~40% in meno" visto su borrow NON si generalizza: la v3 conta sulle classi
  grandi (LoanService), sulle piccole il prompt cambia poco e il tempo dipende soprattutto da quanto scrive il modello. Esito: v3 non peggiora.
- I fallimenti sono TUTTI valori attesi sbagliati calcolati dal modello (problema dell'oracolo), il codice e' corretto (verificato a mano):
  isValid v3: assertFalse("123456789X") ma e' un ISBN-10 valido (somma pesata 220, multiplo di 11);
  isValid v2: assertTrue("030640615X") ma non e' valido (resto 8); sendReminders: giorni di ritardo contati male (scadenza ieri -> "1 giorni",
  il test si aspetta 2) e promemoria atteso per un prestito che scade oggi (il codice avvisa solo a 2 giorni dalla scadenza).
  Il feedback mostra il valore vero ("Actual invocations ... scaduto da 1 giorni"), ma il 7B ripete il test (F2 scatta 3 volte su 4 fallimenti)
  o lo peggiora: in sendReminders v3 ha cambiato un'aspettativa GIUSTA (1 giorno) in una sbagliata (3 giorni).
- isValid v3, tentativi 1-2: import sbagliato org.mockito.MockitoExtension (giusto: org.mockito.junit.jupiter.MockitoExtension).
  ImportFixer non lo corregge perche' l'import (sbagliato) c'e' gia'. Dopo l'avviso di F2 il modello ha cambiato il codice: F2 ha avuto effetto.
  Causa a monte: il prompt chiede SEMPRE Mockito, anche per una classe senza dipendenze come IsbnValidator.
- I test di sendReminders usano LocalDate.now(): test non ripetibili (cattiva pratica), da evitare chiedendo date fisse.
- Idee (da decidere DOPO 8B e 9B, per non cambiare il prompt a meta' delle prove):
  1. prompt v4: Mockito solo se la classe ha dipendenze; date fisse invece di LocalDate.now(); calcolare i valori attesi seguendo il codice;
  2. ImportFixer: sostituire anche gli import di classi note messi nel package sbagliato (es. MockitoExtension);
  3. script: scrivere l'ora di inizio della prova invece di quella di fine.
- Domanda di fondo per la relazione: quando un test fallisce su codice corretto, il ciclo di riparazione dovrebbe portare il test a
  descrivere il comportamento ATTUALE del codice (test di regressione, come fanno ChatUniTest e simili) o no? Se il codice avesse un bug,
  cosi' il test lo "accetterebbe". Da discutere col professore.

## Prove di sviluppo del 15/11/2026: gruppi 9B e 8B (prompt v3, num_ctx 6144, --think false) e confronto dei 3 modelli
Test che passano / test eseguiti nell'ULTIMO tentativo (CE = non compila, nessun test eseguito):
| metodo | qwen2.5-coder:7b | qwen3.5:9b | qwen3:8b |
|---|---|---|---|
| lateFee | PASS 6/6 | PASS 12/12 (2o tent.) | 10/12 |
| isValid | 7/8 | CE | 12/14 |
| borrow | 0/4 (1 fallito + 3 errori, 14/11) | 7/8 | CE |
| sendReminders | 1/4 | 4/6 | 5/12 |
| overdueSummary | PASS 4/4 (2o tent.) | 8/10 | 3/8 |
| classi PASS | 2/5 | 1/5 | 0/5 |
| test che passano | 18/26 (69%) | 31/36 (86%, piu' 1 CE) | 30/46 (65%, piu' 1 CE) |
| tempo del gruppo | ~46 min (v3+v2) | ~76 min | ~74 min |
- Contando le classi "PASS" il 7B sembra il migliore; contando i singoli test il 9B scrive piu' test e quasi tutti giusti. Basta UN test
  sbagliato per far fallire tutta la classe: l'esito "tutto o niente" nasconde la qualita' -> serve una misura per singolo test.
- Anche qui tutti i fallimenti sono errori del modello, il codice e' corretto (controllati i feedback):
  valori attesi sbagliati (lateFee 8B ignora i 2 giorni di tolleranza; ISBN inventati non validi; giorni di ritardo contati male),
  comportamenti inventati (9B: sendReminders(null) dovrebbe lanciare IllegalArgumentException; 8B: overdueSummary(null) NullPointerException),
  mock non stubbato che restituisce null (9B borrow: loans.save), chiave int invece di long in una TreeMap<Long,...> (8B: ClassCastException),
  classi interne inventate (9B isValid: IsbnValidator.Isbn13Checker), import statico mancante di assertDoesNotThrow (8B borrow).
- Il ciclo di riparazione ha corretto solo errori di COMPILAZIONE (7B overdueSummary, 9B lateFee). Nessun valore atteso sbagliato e' stato
  corretto da nessun modello: il codice resta identico (F2 scatta quasi sempre) o peggiora. Con temperatura 0 la riparazione delle asserzioni
  e' di fatto inefficace con questi modelli (dato importante per la relazione).
- Risposte arrivate al limite di 2048 token: 9B isValid e 8B borrow (1 volta ciascuno, gestite da TRUNCATED).
- 8B in sendReminders scende a 3,5 tok/s (probabile PC usato in contemporanea: da tenere presente nei tempi).
- RAM col 9B a num_ctx 6144: le prove sono finite senza blocchi.
- Idee per la prossima versione (da decidere):
  1. POTATURA: alla fine togliere i metodi di test che falliscono e tenere quelli che passano (in molti strumenti si fa qualcosa di simile,
     da verificare nelle fonti), poi misurare test tenuti e copertura JaCoCo della classe -> misura per singolo test + copertura;
  2. prompt v4: Mockito solo con dipendenze, date fisse, valori attesi calcolati seguendo il codice, non inventare eccezioni non presenti nel codice;
  3. ImportFixer: tutti gli Assertions statici (assertDoesNotThrow...) e correzione degli import nel package sbagliato;
  4. script: ora di inizio della prova.

## Potatura dei test che falliscono (progetto approvato il 15/11/2026, da scrivere)
Problema: un solo test con un valore atteso sbagliato fa fallire tutta la classe e il ciclo di riparazione non lo corregge
(15/11: 9B con 31 test giusti su 36 ma 1 sola classe su 5 "PASS"). Soluzione, passo per passo:
1. Quando: solo se a fine ciclo l'esito e' TEST_FAILURE (con COMPILE_ERROR non si sa quali test funzionerebbero).
2. Quali test: dai file XML di Maven in target/surefire-reports/TEST-*.xml (nome ed esito di ogni metodo), piu' affidabili della console.
3. Come: JavaOutline trova i metodi che falliscono e li toglie con le loro annotazioni (@Test); il resto del file non cambia.
4. Riprova: Maven sul file potato; se qualcosa si rompe (es. un metodo tolto serviva ad altri) un secondo giro; se ancora non va,
   si tiene il file originale e lo si segnala.
5. Copertura: JaCoCo da riga di comando (senza toccare il pom del progetto) sui test rimasti: righe e branch della classe e del metodo.
6. Salvataggio: FINAL_pruned, elenco dei test tolti con il messaggio d'errore, in result.json test tenuti/tolti e copertura, e accanto
   l'esito originale "tutto o niente" (non si nasconde niente).
Limite da scrivere nella relazione: se il codice avesse un bug, i test che falliscono sarebbero proprio quelli utili; per questo i test
tolti vanno elencati come segnalazioni da controllare. Domanda inviata al professore nel resoconto del 16/11.
Spiegazione completa del passaggio v1 -> v4 (cosa cambia, riscontro, risultato): tabella "Evoluzione del prototipo" nel documento del resoconto, Parte 3.

## Criteri di valutazione del professore (dalla proposta, ricopiati il 15/11/2026)
Al termine: prototipo funzionante, codice su Git e README; dato un progetto Java/Spring Boot e una classe/metodo in ingresso, genera
automaticamente una suite JUnit 5, con Mockito per le dipendenze esterne. Test "completi" =
- compilano ed eseguono senza errori;
- passano sul codice corretto;
- contengono asserzioni significative sul comportamento (non solo assenza di eccezioni);
- isolano le dipendenze tramite mock dove necessario;
- coprono i casi principali, inclusi quelli limite e di errore.
Valutazione: 30-50 metodi da 2-3 progetti OPEN SOURCE (quindi non un progetto scritto da noi; biblioteca-dev resta solo per lo sviluppo).
Metriche: % di test che compilano, % di test che passano, copertura linee e branch (JaCoCo), se c'e' tempo mutation score (PIT).
Conta anche la qualita' del codice e la chiarezza della documentazione.

Conseguenza per la potatura (decisa il 15/11): due misure separate in result.json.
- PRIMA della potatura: test generati, % che compilano, % che passano -> sono le metriche del professore (dopo la potatura sarebbero gonfiate).
- DOPO la potatura: test tenuti e tolti (con il motivo) e copertura JaCoCo della suite che passa -> e' la suite consegnata.

## Ripetibilita' delle prove (regola del corso di laurea: risultati ripetibili; 15/11/2026)
Gia' salvato per ogni prova: prompt, risposte, test generati, output di Maven, result.json (modello, parametri, tempi, esiti),
piu' riepilogo.txt e log_prove.txt dello script.
Da fare:
1. In result.json anche: versione di Ollama, digest del modello (ollama show / ollama list), versione di Java e di Maven,
   commit Git del progetto testato (proposta da descrivere insieme alla potatura, applicare solo dopo ok).
2. Backup: runs\ e' escluso da Git -> a fine giornata uno zip della cartella della versione (es. runs\archivio-v0.2.1) su disco esterno o cloud.
   Esempio da PowerShell:  Compress-Archive -Path runs\archivio-v0.2.1 -DestinationPath <destinazione>\archivio-v0.2.1_2026-11-15.zip
3. Mai cancellare le prove usate nella relazione: si spostano in archivio.

## v0.3.0 (16/11/2026): potatura, copertura JaCoCo, versioni per la ripetibilita'
Nuovi file: Pruner.java (toglie i metodi di test indicati, lavorando sul testo originale: graffe contate ignorando commenti,
stringhe e text block), SurefireReport.java (esito di ogni test da target/surefire-reports/TEST-*.xml), JacocoReport.java
(copertura di righe/branch/istruzioni della classe e del metodo da target/site/jacoco/jacoco.xml; DTD non scaricato),
EnvInfo.java (versioni). Modificati: GenerationRun, MavenRunner, OllamaClient, Config, scripts\prove_sviluppo.bat.
Dopo il ciclo normale (che non cambia):
1. "prima" (metriche del professore): test generati (@Test nel file), compila si'/no, test che passano e percentuale,
   copertura con TUTTI i test (Maven con -Dmaven.test.failure.ignore=true, cosi' JaCoCo scrive il report anche se dei test falliscono).
2. potatura se qualche test fallisce: si tolgono i metodi che falliscono, si rilancia Maven (massimo 2 giri).
   Esiti: NOT_NEEDED (passavano gia'), PRUNED_PASS, NOTHING_LEFT (falliscono tutti), PRUNE_FAILED (si torna al file originale),
   NOT_APPLICABLE (non compila), DISABLED (--no-prune).
3. "dopo": copertura della suite potata (quella consegnata).
JaCoCo: se il pom del progetto ha gia' jacoco-maven-plugin si aggiunge solo il goal report; altrimenti prepare-agent + report
(org.jacoco:jacoco-maven-plugin:0.8.16) da riga di comando, senza toccare il pom. Limite: se il pom imposta argLine di Surefire
senza @{argLine}, l'agente non si collega e la copertura risulta vuota.
File nuovi in ogni prova: copertura_prima_jacoco.xml, copertura_prima_maven.txt e la sottocartella potatura\ con
<Classe>LlmTest_potato.java.txt, test_tolti.txt (test tolti con il motivo, da controllare), copertura_dopo_jacoco.xml, giroN_maven.txt.
result.json: "environment" (versione Ollama, digest del modello, Java, Maven, sistema, commit Git del progetto testato)
e "evaluation" (testsGenerated, compiles, testsPassed, passRate, coverageBefore, pruning, coverageAfter).
Riga finale per lo script: RIEPILOGO|esito|tentativi|secondi|generati|passano|potatura|tenuti|righe%|branch% (copertura del METODO dopo).
Script: risultati in runs\archivio-v0.3.0, ora di INIZIO prova, riepilogo con le nuove colonne; si rifanno le 15 prove v3
(5 metodi x 3 modelli, anche borrow col 7B) per avere prima/dopo su tutto. La v2 non si rifa': il confronto v2/v3 e' gia' stato fatto
il 15/11 (stesso esito su 5 metodi) e la prossima versione del prompt sara' la v4.
Provato qui con un Ollama e un Maven finti (stessi formati dei file veri) su 4 casi: 2 test su 4 falliscono -> PRUNED_PASS con 2 test;
tutti falliscono -> NOTHING_LEFT; tutti passano -> NOT_NEEDED; --no-prune -> DISABLED. Lettura dei report Surefire VERI della
prova del 14/11. NON ancora provato con Maven e JaCoCo veri: va verificato alla prima prova sul PC.

## Prima prova reale della v0.3.0 (16/11/2026, 10:49): FeeCalculator.lateFee, qwen2.5-coder:7b, prompt v3, num_ctx 6144
Cartella: runs\prova-v030\1116-104859_q25c-7b_v3_lateFee
- Maven e JaCoCo veri funzionano: PASS al 1o tentativo, 6 test su 6 passano, potatura NOT_NEEDED.
- Copertura del metodo lateFee: righe 76,9%, branch 70,0% (uguale prima e dopo, perche' non c'era niente da togliere).
- Osservazione per la relazione: tutti i test passano ma non coprono tutto il metodo -> "passa" non vuol dire "completo";
  per questo il professore chiede anche la copertura di righe e branch.
- La potatura vera non e' ancora stata provata (qui non serviva): si vedra' nel gruppo del 7B (isValid e sendReminders ieri fallivano).
- Prima di lanciare le prove Ollama deve essere avviato (app Ollama dal menu Start, oppure "ollama serve" in un terminale lasciato aperto);
  altrimenti il prototipo si ferma con "Ollama non raggiungibile".

## Gruppo 7B con la v0.3.0 (16/11/2026, 10:53-11:19, runs\archivio-v0.3.0) - prima prova reale della potatura
Copertura del METODO testato (righe/branch), "prima" = con tutti i test, "dopo" = solo i test tenuti:
| metodo | test generati | passano | potatura | tenuti | copertura prima | copertura dopo |
|---|---|---|---|---|---|---|
| lateFee | 6 | 6 | NOT_NEEDED | 6 | 76,9 / 70,0 | 76,9 / 70,0 |
| isValid | 8 | 7 | PRUNED_PASS (tolto testIsValid_InvalidIsbn10) | 7 | 100 / 100 | 100 / 100 |
| borrow | 4 | 0 | NOTHING_LEFT | 0 | 100 / 83,3 | - |
| sendReminders | 4 | 1 | PRUNED_PASS (tolti 3) | 1 | 80,0 / 83,3 | 20,0 / 16,7 |
| overdueSummary | 4 | 4 | NOT_NEEDED | 4 | 100 / 100 | 100 / 100 |
- La potatura funziona sul PC vero (Maven 3.10.0, Java 25.0.3, Ollama 0.40.15; digest del modello e commit di biblioteca-dev
  salvati in result.json). Esiti uguali a quelli del 15/11 (temperatura 0): conferma della ripetibilita'.
- Metriche del professore sul 7B: 26 test generati, 26 compilano (100%), 18 passano (69%).
- ATTENZIONE, scoperta importante: la copertura "prima" conta anche i test che FALLISCONO, perche' eseguono comunque il codice.
  borrow ha 100% di righe "prima" con 0 test che passano: quel numero non vale niente. La copertura da riportare e' quella
  "dopo" (solo test che passano); quella "prima" serve solo a mostrare quanto si perde con la potatura.
- sendReminders: la potatura lascia 1 test solo e la copertura scende da 80% a 20% di righe -> la suite che resta e' debole;
  i test tolti (giorni di ritardo contati male) erano quelli che coprivano il metodo. Argomento per il prompt v4.
- isValid: tolto solo il test con l'ISBN sbagliato e la copertura resta al 100%: caso in cui la potatura funziona benissimo.

## Gruppi 9B e 8B con la v0.3.0 (16/11/2026, 11:23-14:05) e confronto dei 3 modelli
Copertura del METODO dopo la potatura (righe / branch), tra parentesi i test tenuti; CE = non compila:
| metodo | qwen2.5-coder:7b | qwen3.5:9b | qwen3:8b |
|---|---|---|---|
| lateFee | 76,9 / 70 (6) | 100 / 100 (12) | 100 / 100 (10) |
| isValid | 100 / 100 (7) | CE | 0 / 0 (12, test FINTI) |
| borrow | nessun test resta | 100 / 83,3 (7) | CE |
| sendReminders | 20 / 16,7 (1) | 100 / 100 (4) | 80 / 66,7 (5) |
| overdueSummary | 100 / 100 (4) | 100 / 100 (8) | 83,3 / 75 (3) |
| media righe sui 5 metodi | 59,4% | 80,0% | 52,7% |
Metriche del professore (prima della potatura): 7B 26 test, compilano 100%, passano 69%; 9B 48 test, compilano 75%,
passano 65%; 8B 53 test, compilano 87%, passano 57% (ma 12 dei 30 che passano sono finti, vedi sotto).
Tempi: gruppo 9B 76 min, gruppo 8B 85 min. Esiti del ciclo uguali a quelli del 15/11 (ripetibilita').
- SCOPERTA: 8B isValid ha 12 test che PASSANO ma coprono lo 0% del metodo. Il test mette @Mock sulla classe da testare
  (private IsbnValidator isbn13Validator) e chiama isValid sul mock, che restituisce sempre false: assertFalse passa senza
  eseguire il codice vero. Test che passano ma non testano niente. Solo la copertura lo rivela -> conferma che il criterio
  del professore "asserzioni significative" va misurato, e che la percentuale di test che passano da sola inganna.
- Con la potatura il 9B diventa il migliore (4 metodi su 5 con 100% di righe); senza potatura passava 1 classe su 5.
- Idee per la v4 (prompt) e per il programma:
  1. prompt: non mettere mai @Mock/@InjectMocks sulla classe da testare, creare l'oggetto vero; Mockito solo per le dipendenze;
     date fisse; niente eccezioni non presenti nel codice;
  2. programma: segnalare in automatico i casi sospetti, es. test che passano con copertura del metodo 0%
     ("test che non eseguono il metodo"), da contare a parte nelle metriche.

## v0.4.0 (16/11/2026 sera): prompt v4, correzione degli import, test sospetti, versione nel nome delle prove
Versioni: v0.x = PROGRAMMA (Main.VERSION, in result.json "prototypeVersion" e nel nome delle cartelle, es. 1116-2045_v040_q25c-7b_v4_lateFee);
v1-v4 = PROMPT (--prompt). Una nuova versione del programma vale per tutti i prompt.
1. Prompt v4 (generate_v4.txt, repair_v4.txt; contesto adattivo come la v3) con in piu':
   - mai @Mock/@Spy/mock()/spy() sulla classe da testare (oggetto vero);
   - regola su Mockito DECISA DAL PROGRAMMA (ContextBuilder.hasDependencies: campi non statici o costruttori con parametri):
     con dipendenze "@Mock per ogni dipendenza e @InjectMocks per la classe", senza dipendenze "niente Mockito, new Classe()"
     (IsbnValidator e FeeCalculator non hanno dipendenze);
   - solo eccezioni che il metodo lancia davvero; valori attesi calcolati seguendo il codice, con un breve commento;
   - date fisse, mai LocalDate.now().
   I prompt v1-v3 non cambiano (verificato: prompt v3 identici carattere per carattere a quelli della v0.3.0).
2. ImportFixer: corregge gli import nel package sbagliato (org.mockito.MockitoExtension -> org.mockito.junit.jupiter.MockitoExtension,
   e pochi altri casi noti), toglie gli import doppi, aggiunge altri statici (assertDoesNotThrow, assertInstanceOf, lenient, argThat, ...).
   Vale per tutti i prompt: e' il motivo per cui la v3 si rifa' con la v0.4.0 (confronto pulito v3/v4).
   Nota onesta: il problema era noto dal 15/11 e poteva gia' entrare nella v0.3.0.
3. Test sospetti (non cambiano gli esiti, aggiungono un'etichetta): MOCK_CLASSE_TESTATA (il test mocka la classe da testare),
   METODO_NON_ESEGUITO (restano test che passano ma la copertura del metodo e' 0 righe: allora testsValid = 0).
   result.json: "suspicious", "testsValid". RIEPILOGO|...|validi|sospetti.
4. Script: scripts\prove_sviluppo.bat <gruppo> <prompt>, es. "scripts\prove_sviluppo.bat tutto v3" (stasera, ~3 h) e
   "scripts\prove_sviluppo.bat tutto v4" (domani). Risultati in runs\archivio-v0.4.0; il riepilogo ha le colonne versione,
   test-validi e sospetti; la ripresa riconosce le prove dalla versione nel nome.
Confronti previsti: v0.3.0+v3 (16/11) -> v0.4.0+v3 = effetto della correzione degli import;
                    v0.4.0+v3 -> v0.4.0+v4 = effetto del solo prompt v4.
Provato qui: correzione degli import e import doppi; rilevazione dei test sospetti sul test vero dell'8B (isValid: entrambe le etichette)
e su un test corretto del 7B (nessuna etichetta); prompt v4 a secco sui 5 metodi (regola Mockito giusta per ognuno);
una prova completa con Ollama e Maven finti (cartella ..._v040_..._v4_isValid, riga RIEPILOGO con le nuove colonne).
- Condizioni delle prove (16/11): PC collegato alla corrente, modalita' di alimentazione "Bilanciato" (come nelle prove precedenti),
  sospensione disattivata con l'alimentazione collegata. Tenere sempre le stesse condizioni: la modalita' "Miglior efficienza
  energetica" rallenta la CPU e renderebbe i tempi non confrontabili (gli esiti, con temperatura 0, non cambiano).

## v0.4.0 + prompt v3 (16/11/2026, 20:39-23:15, runs\archivio-v0.4.0): effetto della correzione degli import
Comando: scripts\prove_sviluppo.bat tutto v3. Gruppo 7B FALLITO all'avvio (Ollama non avviato dopo il riavvio del PC:
"Ollama non raggiungibile", 5 prove da 2 s, riga "nessun-riepilogo-vedi-log"): da rifare. 8B e 9B completi.
Copertura del METODO dopo la potatura (righe / branch), tra parentesi i test tenuti; confronto con la v0.3.0:
| metodo | 8B v0.3.0 | 8B v0.4.0 | 9B v0.3.0 | 9B v0.4.0 |
|---|---|---|---|---|
| lateFee | 100 / 100 (10) | 100 / 100 (10) | 100 / 100 (12) | 100 / 100 (12) |
| isValid | 0 / 0 (12 finti) | 0 / 0 (12 finti, ora segnalati) | CE | CE |
| borrow | CE | 9,1 / 0 (1) | 100 / 83,3 (7) | 100 / 83,3 (7) |
| sendReminders | 80 / 66,7 (5) | 80 / 66,7 (5) | 100 / 100 (4) | 100 / 100 (4) |
| overdueSummary | 83,3 / 75 (3) | 83,3 / 75 (3) | 100 / 100 (8) | 100 / 100 (8) |
Metriche del professore: 8B 53 test, compilano 100% (prima 87%), passano 31 (58%), VALIDI 19 (i 12 di isValid non contano);
9B 48 test, compilano 75%, passano 31 (65%): identico alla v0.3.0.
- La correzione degli import cambia UNA sola prova su 10: 8B borrow passa da "non compila" a "compila" (al 3o tentativo
  il programma aggiunge gli import statici di Assertions, tra cui assertDoesNotThrow, nuovo nella v0.4.0). Ma resta 1 test
  su 7 che passa e la copertura e' 9,1%: compilare non basta, gli errori veri sono nei valori attesi.
- Tutte le altre 9 prove hanno esito, test e copertura IDENTICI alla v0.3.0 (temperatura 0): ripetibilita' confermata anche
  cambiando versione del programma, e la differenza v3 -> v4 di domani sara' dovuta solo al prompt.
- I test sospetti funzionano sul caso vero: 8B isValid etichettato MOCK_CLASSE_TESTATA + METODO_NON_ESEGUITO, validi = 0.
- 9B isValid non compila per un motivo che la correzione degli import non puo' risolvere: il test fa @Mock di
  IsbnValidator.Isbn13Checker e IsbnValidator.Isbn10Checker, classi interne INVENTATE ("cannot find symbol"), su una classe
  che non ha dipendenze. E' proprio il caso della regola Mockito del prompt v4 ("niente Mockito, new IsbnValidator()").
- 8B: in 4 prove su 5 il modello restituisce lo stesso codice in riparazione (avviso F2): la riparazione non aiuta l'8B.
- Tempi: gruppo 8B 78 min, gruppo 9B 77 min (v0.3.0: 85 e 76 min).

## Script: controllo di Ollama e dei modelli (16/11/2026, 23:20)
Dopo il gruppo 7B fallito: scripts\prove_sviluppo.bat ora
1. all'avvio esegue "ollama list": se Ollama non risponde si ferma con il messaggio "Ollama non risponde: avvia l'app Ollama
   dal menu Start (oppure "ollama serve" in un altro terminale)" invece di far fallire tutte le prove in 2 secondi;
2. all'inizio di ogni gruppo controlla che il modello sia installato (ollama list | findstr): se manca salta il gruppo.
Regola: NON modificare un .bat mentre e' in esecuzione (Windows lo legge riga per riga mentre gira).
Per rifare le 5 prove del 7B: cancellare le cartelle vuote e rilanciare (la ripresa salta le prove 8B/9B gia' fatte):
  for /d %d in (runs\archivio-v0.4.0\1116-2039*_v040_q25c-7b_*) do rmdir /s /q "%d"
  scripts\prove_sviluppo.bat tutto v3

## v0.4.0 + prompt v3, gruppo 7B rifatto (16/11/2026, 23:26-23:54)
Rilanciato "scripts\prove_sviluppo.bat tutto v3" dopo aver cancellato le 5 cartelle vuote: controllo di Ollama superato,
le 10 prove 8B/9B saltate dalla ripresa (funziona). Gruppo 7B: 28 minuti.
| metodo | 7B v0.3.0 | 7B v0.4.0 |
|---|---|---|
| lateFee | 76,9 / 70 (6) | 76,9 / 70 (6) |
| isValid | 100 / 100 (7) | 100 / 100 (7), etichetta MOCK_CLASSE_TESTATA |
| borrow | nessun test resta | nessun test resta |
| sendReminders | 20 / 16,7 (1) | 20 / 16,7 (1) |
| overdueSummary | 100 / 100 (4) | 100 / 100 (4) |
- Esiti IDENTICI alla v0.3.0 anche per il 7B: in tutta la serie v0.4.0+v3 cambia solo 8B borrow (vedi sopra).
- La correzione degli import interviene (isValid: org.mockito.MockitoExtension -> org.mockito.junit.jupiter.MockitoExtension)
  ma non cambia l'esito finale.
- isValid: etichetta MOCK_CLASSE_TESTATA ma copertura 100% -> c'e' un @Mock della classe testata, pero' i test usano anche
  l'oggetto vero; i 7 test restano validi (l'etichetta da sola e' un avviso, conta METODO_NON_ESEGUITO). Da controllare
  nella relazione: l'etichetta puo' segnalare casi innocui.
- 7B: riparazione con lo stesso codice in 3 prove su 5 (anche qui la riparazione non aiuta sui test che falliscono).
Totale serie v0.4.0+v3 (15 prove): 7B 26 test, compilano 100%, passano 18 (69%), validi 18; 8B 53 test, 100%, 31 (58%),
validi 19; 9B 48 test, 75%, 31 (65%), validi 31. Media copertura righe dopo la potatura: 7B 59,4%, 8B 54,5%, 9B 80,0%.

## Difficolta' e limiti emersi finora (16/11/2026 sera) - da usare nel capitolo "Limiti" della relazione
Risolti (o ridotti) dal programma:
- errori di compilazione per import mancanti o nel package sbagliato -> ImportFixer (v0.4.0); unico effetto visto: 8B borrow ora compila;
- una classe di test con pochi test sbagliati veniva scartata tutta -> potatura (v0.3.0);
- test che passano senza testare niente (@Mock sulla classe testata) -> etichette MOCK_CLASSE_TESTATA / METODO_NON_ESEGUITO (v0.4.0);
- copertura "prima" ingannevole (conta anche i test che falliscono) -> si riporta quella "dopo la potatura".
Ancora aperti:
1. PROBLEMA DELL'ORACOLO: quasi tutti i test che falliscono hanno il VALORE ATTESO sbagliato (multa, giorni di ritardo
   calcolati male). E' il limite principale anche in letteratura (ChatUniTest, TestPilot, con modelli molto piu' grandi);
   con modelli da 7-9B su CPU si puo' ridurre, non eliminare. Prova prevista: prompt v4 (valori calcolati passo per passo).
2. La RIPARAZIONE serve solo per gli errori di compilazione: sui test che falliscono l'8B restituisce lo stesso codice
   (4 prove su 5 il 16/11). Possibile soluzione: adattare l'asserzione al valore vero ("expected X but was Y") invece di
   potare il test; ma cosi' il test diventa un test di regressione (presuppone il codice corretto). Domanda fatta al
   professore nella mail: aspettare la risposta prima di farlo.
3. CLASSI E METODI INVENTATI (es. 9B isValid: IsbnValidator.Isbn13Checker, che non esiste): nessuna correzione automatica
   possibile; il prompt v4 prova a evitarli vietando Mockito sulle classi senza dipendenze.
4. La POTATURA puo' lasciare una suite debole: tiene solo i test che passano, ma la copertura puo' crollare
   (7B sendReminders 80% -> 20%; 8B borrow 1 test su 7, 9,1%). Va sempre riportata la copertura dopo la potatura.
5. HARDWARE: 16 GB di RAM, nessuna GPU -> solo modelli da 7-9B quantizzati (Q4_K_M), 4-6 token/s, 9-27 minuti per
   metodo; modelli piu' grandi non provabili. Serie di 15 prove = circa 3-4 ore. Ollama va avviato a mano dopo un riavvio.
6. Temperatura 0 e seed fisso: risultati ripetibili (verificato tra 15/11, 16/11 e tra v0.3.0 e v0.4.0), ma il modello
   tende a ripetere lo stesso codice in riparazione.
7. Progetto di sviluppo piccolo (biblioteca-dev, 5 metodi): i risultati vanno confermati sui 30-50 metodi dei progetti
   open source. Rischio di ottimizzare troppo su questi 5 metodi.
Decisione proposta: dopo la serie v4 (17/11) CONGELARE il programma e passare ai progetti open source; quello che
resta aperto diventa il capitolo "Limiti".

## Script: avvio automatico di Ollama (17/11/2026, 12:56)
Il problema "Ollama non raggiungibile" si presenta sempre dopo un riavvio del PC. Ora scripts\prove_sviluppo.bat:
se "ollama list" non risponde, avvia "ollama serve" in una finestra a parte ridotta a icona (titolo "Ollama", da lasciare
aperta durante le prove) e riprova fino a 15 volte ogni ~2 secondi (ping -n 3 127.0.0.1 come attesa); si ferma solo se
Ollama non parte nemmeno cosi'. Il controllo per gruppo (modello installato) resta uguale.

## Git: le prove restano nel repository (17/11/2026, 13:05)
Scelta: la cartella runs SI tiene su Git (circa 7,6 MB per 5 archivi): chi legge la relazione trova i risultati veri
(prompt, risposte, output di Maven, result.json). Si escludono solo le copie del progetto di input (runs/**/workspace/,
rigenerabili, restano solo con --keep-workspace).
.gitignore corretto: l'ultima riga era "*.localruns/" (due righe attaccate, non escludeva niente) -> "*.local" e "runs/**/workspace/".
Dopo ogni serie di prove (a prove finite, non mentre lo script gira):
  git ls-files runs | findstr workspace        (se stampa qualcosa: workspace committati in passato, vanno tolti da Git)
  git rm -r --cached --ignore-unmatch -- ":(glob)runs/**/workspace/**"    (li toglie da Git, NON dal disco)
  git add .gitignore runs
  git commit -m "Prove v0.4.0 (prompt v3 e v4) e .gitignore"
  git push

## Decisioni prese in autonomia (17/11/2026) - il professore non ha ancora risposto alla mail
Ogni scelta e' motivata e scritta, cosi' il professore deve solo confermarla o correggerla.
1. Tempi: per ora il piano NON cambia (obiettivo 9/12 nel registro ore). OPZIONE da attivare se entro lunedi' 23/11 il
   professore non risponde: entro il 9/12 tutto tranne la relazione (circa 125 h su 150; oggi servirebbero ~4,2 h al giorno),
   poi dal 10 al 31/12 solo relazione o poco altro, con margine (come consiglia anche il sito Unife). Solo allora si
   aggiungono al registro le righe "traguardo del 9/12" (gia' preparate: B23 =B6-B21, B24 ore al giorno sulle fasi 18-20).
2. PC di casa: si usa (le prove funzionano; condizioni annotate: corrente collegata, modalita' Bilanciato, sospensione disattivata).
3. Randoop (solo JUnit 4): si usa con il vintage engine di JUnit 5 e si dichiara il limite nella relazione.
4. Test che falliscono: la POTATURA resta il metodo principale (non presuppone che il codice sia corretto); adattare i valori
   attesi al comportamento reale, se fatto, e' una misura a parte riportata separatamente, altrimenti sviluppo futuro.
5. Ore di supervisione delle prove: EXTRA al 50%, in righe separate "da togliere se non serve".
6. Relazione: scritta gia' con la struttura della tesi Unife (frontespizio, sommario, indice, capitoli, conclusioni,
   bibliografia), cosi' va bene sia come relazione sia come tesi.
Contatto col professore: niente telefono; ricevimento (orari sulla pagina Unife) o sollecito breve via mail dopo circa una
settimana con le sole domande ancora aperte; se capita, chiedere a voce a lezione o in dipartimento.

## v0.4.0 + prompt v4 (17/11/2026, 13:06-15:56, runs\archivio-v0.4.0) e confronto con la v3
Avvio automatico di Ollama non necessario (Ollama gia' acceso). Durata della serie 2 h 50 (v3: circa 3 h).
Copertura del METODO dopo la potatura (righe / branch), tra parentesi i test tenuti; CE = non compila, TR = troncata:
| metodo | 7B v3 | 7B v4 | 8B v3 | 8B v4 | 9B v3 | 9B v4 |
|---|---|---|---|---|---|---|
| lateFee | 76,9/70 (6) | 76,9/70 (6) | 100/100 (10) | 92,3/90 (8) PASS | 100/100 (12) PASS | 100/100 (13) PASS |
| isValid | 100/100 (7) | 100/100 (7) | 0/0 (12 finti) | 100/100 (12) PASS | CE | 100/100 (17) PASS |
| borrow | nessuno | nessuno | 9,1/0 (1) | 9,1/0 (1) | 100/83,3 (7) | TR (3 risposte troncate) |
| sendReminders | 20/16,7 (1) | 100/83,3 (3) | 80/66,7 (5) | CE | 100/100 (4) | 100/100 (7) PASS |
| overdueSummary | 100/100 (4) PASS | 100/100 (3) | 83,3/75 (3) | 100/100 (7) PASS | 100/100 (8) | 16,7/0 (1) |
| media righe | 59,4% | 75,4% | 54,5% | 60,3% | 80,0% | 63,3% |
Totali: classi che passano senza potatura 3/15 (v3) -> 7/15 (v4); test VALIDI 68 -> 85 (7B 18->19, 8B 19->28, 9B 31->38);
prove con test sospetti 2 -> 0; test che passano su quelli generati: 7B 69%->68%, 8B 58%->85%, 9B 65%->83%.
- Il prompt v4 risolve il problema per cui era nato: 8B isValid da 12 test finti (copertura 0%) a 12 test veri al 100%;
  9B isValid da "non compila" (classi interne inventate) a 17 test che passano al 100%; nessuna etichetta MOCK_CLASSE_TESTATA.
- NUOVO PROBLEMA, risposte troncate: con la v4 i modelli scrivono di piu' (commenti con il calcolo passo per passo).
  Primo tentativo arrivato al limite di 2048 token: 8/15 prove (v3: 2/15); il 9B in 5 prove su 5. Ogni troncamento costa
  circa 6 minuti e un tentativo; 9B borrow perde tutti e 3 i tentativi (esito TRUNCATED, prima era 100%).
- Regressione 8B sendReminders: al 2o tentativo 12 test, 6 passavano (con la potatura sarebbero rimasti 6 test); il 3o
  tentativo e' codice incompleto ("reached end of file while parsing") e il programma valuta solo l'ULTIMO tentativo.
- Regressione 9B overdueSummary: 8 test su 9 falliscono per UNA sola riga ripetuta in ogni test,
  assertEquals(Map.class, result.getClass()) (il metodo restituisce una TreeMap); il resto dei test era probabilmente giusto,
  ma la potatura toglie i test interi -> resta 1 test, copertura 16,7%. La riparazione non corregge la riga nonostante
  il messaggio "expected: <java.util.Map> but was: <java.util.TreeMap>" ripetuto 8 volte.
Possibili interventi (da decidere, nessuno applicato):
 A. --num-predict 3072 (opzione gia' esistente, nessuna modifica al codice): meno troncamenti; il budget del prompt scende
    da 4032 a 3008 token con num_ctx 6144 (oppure num_ctx 8192: budget 5056, piu' RAM).
 B. valutare il MIGLIOR tentativo (piu' test che passano) invece dell'ultimo.
 C. potatura per asserzione (togliere solo l'asserzione che fallisce): piu' complessa -> sviluppi futuri.

## v0.5.0 (17/11/2026): valutazione del miglior tentativo, limite di generazione 3072 token
Motivo: nella serie v0.4.0+v4, 8/15 primi tentativi troncati a 2048 token e 8B sendReminders peggiorato all'ultimo tentativo.
1. GenerationRun: durante i tentativi si ricorda quello con piu' test che passano (tra quelli che compilano; a parita' il piu'
   recente). Se l'ultimo tentativo e' peggiore (non compila, troncato o meno test che passano), si rimette nel workspace il
   codice del tentativo migliore e copertura e potatura si misurano su quello. Log: "l'ultimo tentativo (X) e' peggiore del
   tentativo N (k test passano): valuto il tentativo N". result.json: "lastAttemptOutcome" (esito vero dell'ultimo tentativo),
   "evaluatedAttempt" (tentativo valutato), "finalOutcome" = esito del tentativo valutato.
2. Main.VERSION = 0.5.0 (cartelle ..._v050_...).
3. Script: VER=v050, OUT=runs\archivio-v0.5.0, --num-ctx 7168 --num-predict 3072. num_ctx alzato insieme a num_predict
   cosi' il budget del prompt resta 4032 token (7168 - 3072 - 64) come nella v0.4.0: cambia solo quanto puo' scrivere il modello.
Provato qui con Ollama e Maven finti (tentativo 1: 2 test su 3 passano; tentativo 2: codice troncato che non compila ->
valutato il tentativo 1, potatura a 2 test, budget 4032).
Confronto previsto: v0.4.0+v4 (17/11 pomeriggio) -> v0.5.0+v4 (17/11 sera). Poi il programma si CONGELA e si passa ai progetti open source.
Prima di lanciare (dalla cartella C:\dev\llm-unit-test-gen):
  mvn -q -DskipTests package
  git add src scripts PROVA.md
  git commit -m "v0.5.0: valutazione del miglior tentativo, limite di generazione 3072 token"
  scripts\prove_sviluppo.bat tutto v4

## v0.5.0 + prompt v4 (17/11/2026, 18:13-21:27, runs\archivio-v0.5.0) e confronto con v0.4.0 + v4
Durata 3 h 14 (v0.4.0+v4: 2 h 50). Copertura del METODO dopo la potatura (righe / branch), test tenuti:
| metodo | 7B v0.4.0 | 7B v0.5.0 | 8B v0.4.0 | 8B v0.5.0 | 9B v0.4.0 | 9B v0.5.0 |
|---|---|---|---|---|---|---|
| lateFee | 76,9/70 (6) | uguale | 92,3/90 (8) | uguale | 100/100 (13) | uguale |
| isValid | 100/100 (7) | uguale | 100/100 (12) | uguale | 100/100 (17) | uguale |
| borrow | nessuno | uguale | 9,1/0 (1) | uguale | TRONCATA | 81,8/66,7 (5) |
| sendReminders | 100/83,3 (3) | uguale | NON COMPILA | 100/83,3 (6) | 100/100 (7) | uguale |
| overdueSummary | 100/100 (3) | uguale | 100/100 (7) | uguale | 16,7/0 (1) | 100/100 (11) |
| media righe | 75,4% | 75,4% | 60,3% | 80,3% | 63,3% | 96,4% |
Test VALIDI: v3 68 -> v0.4.0+v4 85 -> v0.5.0+v4 106 (7B 19, 8B 34, 9B 53). Test che passano su quelli generati:
7B 68%, 8B 76%, 9B 88%. Classi che passano senza potatura: 7/15 (come v0.4.0+v4). Tutte le 15 prove hanno test utilizzabili.
- 7B identico: non arriva mai al limite di token, quindi la v0.5.0 non lo tocca (conferma: stessi risultati con le stesse condizioni).
- MIGLIOR TENTATIVO usato 2 volte: 8B sendReminders (3o tentativo non compila -> valutato il 2o: 6 test, 100% righe) e
  9B borrow (riparazione saltata perche' il prompt non stava nel budget -> valutato il 1o: 5 test, 81,8%).
- LIMITE 3072: salva 9B borrow (risposta di 2258 token) e 9B overdueSummary (3023 token: 11 test su 12 passano, prima 1).
- I troncamenti PERO' restano: primo tentativo al limite in 6 prove su 15 (prima 8), ora a 3072 token. Guardando le risposte
  (9B lateFee, 8B isValid) NON sono ripetizioni senza senso: il modello continua a scrivere test quasi uguali
  (38 @Test per lateFee, 31 per isValid, es. "GraceDaysBoundaryWithStandard", "...WithPremium") e non si ferma. Alzare il
  limite non basta: ogni troncamento ora costa 9-13 minuti invece di 6 (serie piu' lunga di 24 minuti).
- NUOVO caso: 9B borrow, la riparazione non parte perche' test generato (2258 token) + errori non stanno nel budget di 4032
  token nemmeno al livello 4 (SKIPPED_CONTEXT). Limite del contesto con classi di test lunghe.
Soluzioni possibili per i troncamenti (non applicate):
 D. RECUPERO della risposta troncata: invece di scartarla, tenere i metodi @Test completi e chiudere la classe (il Pruner
    sa gia' trovare i metodi). Nessun costo in tempo: si usa quello che il modello ha gia' scritto.
 E. prompt: "al massimo 10-12 test" -> sarebbe un prompt v5, da confrontare di nuovo con v4.

## Risposte del professore (mail del 18/11/2026)
1. Data di fine: "31/12 o 15/01", con margine; "quando finiscono le 150 ore finisce il tirocinio". Data di inizio 09/11
   accettata dal modulo. -> Modulo di internato ricompilato il 18/11: 09/11/2026 - 15/01/2027, 3 CFU internato + 3 CFU
   prova finale = 150 ore (comprendono la stesura dell'elaborato), obiettivo = titolo del progetto "Generazione automatica
   di Test di Unita' guidata da Modelli Generativi (LLM-based Unit Testing)". Registro ore: data obiettivo 15/01/2027.
   (Corregge il punto 1 delle "Decisioni prese in autonomia" del 17/11.)
2. PC di casa: "va bene da casa".
3. Randoop con il vintage engine: "lo userei cosi'".
4. Test che falliscono su codice corretto: "li terrei tracciati come test falliti"; poi alla domanda su @Disabled:
   "meglio @Disabled" -> v0.6.0 (sezione sotto).
5. Tempo delle prove: "il tempo di elaborazione non e' tempo di tirocinio" -> tolte dal registro le 6 righe EXTRA (7,6 h);
   le durate delle serie restano come dati nel foglio "Durata prove" (7 serie, 80 prove, 15,67 h), non come ore.
   Totale ore al 18/11: 25,38.
6. Relazione e tesi: "la relazione diventera' la tesi. Ci sara' da aggiungere un po' di contesto e gli elementi tipici di
   una tesi" -> un solo documento (scheletro con la struttura della tesi Unife).

## v0.6.0 (18/11/2026): i test che falliscono si disattivano con @Disabled invece di toglierli
Motivo: indicazione del professore (punto 4 sopra). Cambia solo la potatura:
- Pruner.disable: sopra l'annotazione @Test del test che fallisce aggiunge, con la stessa indentazione,
  @Disabled("Fallisce sul codice attuale: <tipo errore: prima riga del messaggio>") (motivo da Surefire, una riga, virgolette
  e barre protette, al massimo 160 caratteri) e l'import org.junit.jupiter.api.Disabled se manca; i test gia' disattivati
  non si toccano; i test attivi si contano con Pruner.activeTestMethodNames.
- GenerationRun: stessi giri (al massimo 2) e stesse misure; log "potatura, giro N: disattivati con @Disabled X test, ne
  restano attivi Y". In potatura\: test_disattivati.txt (prima test_tolti.txt) e <Classe>_con_disabled.java.txt (prima
  <Classe>_potato.java.txt, ora salvato sempre come traccia). result.json: evaluation.pruning.disabled[] (test, giro,
  motivo) e testsDisabled (prima "removed"). Esiti (PRUNED_PASS, NOTHING_LEFT, ...) e colonne del riepilogo invariati.
- Main.VERSION = 0.6.0 (cartelle ..._v060_...).
Le METRICHE NON CAMBIANO: i test disattivati non vengono eseguiti, quindi copertura "dopo", test tenuti e test validi sono
uguali alla potatura della v0.5.0. Le prove su biblioteca-dev (v0.3.0-v0.5.0) restano valide: non si rifanno.
Provato qui: disable su un file con commento che contiene @Test, due annotazioni sulla stessa riga, stringa con "}" e
messaggio con virgolette e barre (il risultato compila); prova completa con Ollama e Maven finti: 1 test disattivato,
2 attivi, PRUNED_PASS.
La v0.6.0 e' la versione CONGELATA per le prove finali (script prove_finali.bat, da applicare).
Controllo veloce sul PC (circa 5 minuti), dalla cartella C:\dev\llm-unit-test-gen:
  mvn -q -DskipTests package
  java -jar target\llm-unit-test-gen.jar --project C:\dev\progetti-input\biblioteca-dev --source src/main/java/it/unife/biblioteca/IsbnValidator.java --method isValid --model qwen2.5-coder:7b --prompt v4 --num-ctx 7168 --num-predict 3072 --out runs\prova-v060
  -> il 7B su isValid ha 1 test che fallisce: in runs\prova-v060\...\potatura\ controllare IsbnValidatorLlmTest_con_disabled.java.txt
  git add src PROVA.md runs
  git commit -m "v0.6.0: test che falliscono disattivati con @Disabled (indicazione del professore)"
  git push
Controllo fatto sul PC (18/11/2026, 13:03, runs\prova-v060\1118-130312_v060_q25c-7b_v4_isValid): stesso esito della
v0.5.0 (8 test, 7 passano, righe e branch 100%, 7 tenuti, 303 s). In potatura\IsbnValidatorLlmTest_con_disabled.java.txt
il test che falliva e' rimasto, con @Disabled("Fallisce sul codice attuale: AssertionFailedError: expected: <false> but
was: <true>") sopra @Test e l'import aggiunto: v0.6.0 funziona.
Esempio utile per la relazione (problema dell'oracolo): il test disattivato, testIsValidInvalidIsbn10, si aspetta che
"123456789X" NON sia un ISBN-10 valido, ma lo e': somma pesata 1*10+2*9+...+9*2+10*1 = 220, divisibile per 11. Sbaglia il
valore atteso del modello, non il codice: e' il caso tipico di test disattivato su codice corretto.

## Prove finali: script prove_finali.bat e sessioni (18/11/2026)
Modelli: qwen3.5:9b (principale) e qwen2.5-coder:7b (confronto). qwen3:8b escluso: nella serie v0.5.0+v4 sta in mezzo
su tutte le misure (copertura media 80,3% contro 96,4% del 9B e 75,4% del 7B; test validi 34 contro 53 e 19), costa quanto
il 9B (circa 16 min per metodo, 3 troncamenti su 5) e su 30 metodi farebbe circa 8 ore di elaborazione in piu'.
scripts\prove_finali.bat: programma v0.6.0 congelato, prompt v4, --num-ctx 7168 --num-predict 3072, prima tutti i metodi
della sessione con il 7B poi con il 9B (un solo caricamento per modello), avvio automatico di Ollama, controllo dei modelli,
ripresa automatica (salta le prove con result.json), risultati in runs\finali-v0.6.0\<progetto>\<classe>\<prova>
(la classe nel percorso distingue metodi con lo stesso nome in classi diverse), un solo riepilogo.txt e log_prove.txt in
runs\finali-v0.6.0 con le colonne in piu' sessione, progetto, classe.
File della sessione (cartella sessioni\): una riga per metodo, progetto|percorso della classe nel progetto|metodo,
righe con # = commenti; circa 10 metodi per sessione (20 prove, 3-3,5 ore). Non scegliere metodi sovraccaricati (stesso
nome con parametri diversi nella stessa classe): il programma non li distingue.
Uso, dalla cartella C:\dev\llm-unit-test-gen:
  scripts\prove_finali.bat sessioni\esempio.txt          (prova dello script: lateFee e isValid, 4 prove, circa 35 min)
  scripts\prove_finali.bat sessioni\sessione1.txt        (7B e 9B)
  scripts\prove_finali.bat sessioni\sessione1.txt 9b     (un solo modello)
Interrompere: Ctrl+C poi S; rilanciando lo stesso comando si riprende. Il PC puo' essere usato per altro durante le prove
(i tempi misurati crescono un po', i risultati no): annotarlo nelle condizioni delle prove.
Prova dello script (18/11/2026, 13:19-13:53, scripts\prove_finali.bat sessioni\esempio.txt): 4 prove in 34 minuti, tutto
come previsto: sessione e versione v060 nel riepilogo, colonne progetto e classe, cartelle runs\finali-v0.6.0\biblioteca-dev\
FeeCalculator\ e ...\IsbnValidator\, prima il 7B poi il 9B. Esiti identici alla v0.5.0 (7B lateFee 6 test 76,9%, isValid 7
tenuti + 1 @Disabled al 100%; 9B lateFee 13 test e isValid 17 test al 100%). Il 9B tronca il primo tentativo anche qui
(3072 token) ma passa al secondo.
Le prove di esempio NON vanno mescolate con quelle finali: prima della prima sessione vera spostarle con
  move runs\finali-v0.6.0 runs\prova-script-finali


## Riordino delle cartelle e prove pilota (18/11/2026)

Cartelle in C:\dev: llm-unit-test-gen (prototipo), progetti-input (biblioteca-dev, commons-lang, commons-cli),
letteratura, _archivio (ollama-eval, _esperimenti con Randoop, _revisione-v030, _revisione-v040).
Cartelle in runs: sviluppo\ (tutte le prove fatte durante lo sviluppo) e finali\v0.6.0\ (solo prove della tesi).
prove_finali.bat scrive ora in runs\finali\v0.6.0; prove_sviluppo.bat in runs\sviluppo\archivio-v0.5.0.

Progetti finali (clone fermo sulla release, "detached HEAD" e "is not a commit" sono avvisi normali dei tag annotati):
    cd C:\dev\progetti-input
    git clone --depth 1 --branch rel/commons-lang-3.22.0 https://github.com/apache/commons-lang.git
    git clone --depth 1 --branch rel/commons-cli-1.11.0 https://github.com/apache/commons-cli.git
Dal pom: entrambi Java 1.8, JUnit 5 e Mockito; Lang ha i sorgenti in ISO-8859-1, CLI in UTF-8. JaCoCo arriva dal pom
padre di Apache (file src/site/resources/profile.jacoco), non dal pom del progetto: il prototipo non lo vede e aggiunge
il suo prepare-agent. Da controllare con la prova pilota che la copertura venga misurata.

Prova pilota (solo 7B, un metodo per progetto, sessione sessioni\pilota.txt):
    cd C:\dev\llm-unit-test-gen
    scripts\prove_finali.bat sessioni\pilota.txt 7b
Dopo il controllo, spostare i risultati fuori dalle prove finali:
    move runs\finali\v0.6.0 runs\sviluppo\pilota-v0.6.0
Al commit usare git add -A runs (registra gli spostamenti delle cartelle gia' committate).

Prova pilota, 1o giro (18/11/2026, 15:01-15:06, solo 7B): BUILD_ERROR su entrambi i metodi, 1 tentativo ciascuno.
Causa: Apache RAT (apache-rat-plugin:check, fase validate) controlla che ogni sorgente abbia l'intestazione della
licenza Apache; il test generato (CharUtilsLlmTest.java, UtilLlmTest.java) non ce l'ha -> "Unapproved: 1" e la build
si ferma prima di compilare. BUILD_ERROR non e' un errore di compilazione, quindi niente riparazione. Non e' un limite
dei modelli ma dell'ambiente dei progetti Apache.
Il resto ha funzionato: per CLI il contesto entra tutto (livello 1, 3151 token stimati); per Lang CharUtils e' troppo
grande (livello 1 = 70.765 token, livello 2 = 18.505) e il programma scende da solo al livello 3 (1054 token).
Generazione 3 e 5 test in circa 2 minuti (6 token/s). Ambiente: Java 25.0.3, Maven 3.10.0, Ollama 0.40.15.
Correzione (solo script, programma invariato v0.6.0): in prove_finali.bat
    set COMMON=--num-ctx 7168 --num-predict 3072 --mvn "mvn -Drat.skip=true -Dcheckstyle.skip=true -Danimal.sniffer.skip=true"
L'opzione --mvn esisteva gia'; le tre proprieta' saltano solo controlli di licenza/stile/compatibilita', non la
compilazione, i test o JaCoCo. Rilancio della pilota (i risultati del 1o giro contengono solo l'errore di RAT):
    rmdir /s /q runs\finali\v0.6.0
    scripts\prove_finali.bat sessioni\pilota.txt 7b

Prova pilota, 2o giro (18/11/2026, 15:17-15:30, solo 7B, con --mvn che salta RAT):
- commons-lang CharUtils.isAsciiAlphanumeric: TEST_FAILURE dopo 3 tentativi (3o identico al 2o), 2 test su 3 passano,
  1 disattivato con @Disabled, copertura del metodo righe 100%, branch 100%, 356 s.
- commons-cli Util.stripLeadingHyphens: PASS al 2o tentativo (1o COMPILE_ERROR), 5 test su 5, 328 s; MA la misura con
  JaCoCo e' fallita: "0 test su 5 passano, copertura -" e' un dato FALSO.
Causa (doppio agente JaCoCo): il programma aggiunge il suo prepare-agent (0.8.16) perche' nel pom di CLI non c'e' la
scritta jacoco-maven-plugin; ma il pom padre Apache (commons-parent 91) accende il profilo "jacoco" quando trova
src/site/resources/profile.jacoco e aggiunge un secondo agente 0.8.14. Con due agenti di versioni diverse la JVM dei test
non parte: "LinkageError: duplicate class definition for java.lang.$JaCoCo" (copertura_prima_maven.txt).
Su Lang non si e' visto solo perche' il suo pom padre usa la stessa versione 0.8.16: la copertura 100% e' vera.
Correzione (solo script, programma invariato v0.6.0): aggiunto -P-jacoco a --mvn in prove_finali.bat, che spegne il
profilo del pom padre; resta solo il JaCoCo 0.8.16 del programma, uguale per tutti i progetti. Si scrive -P-jacoco e non
-P!jacoco perche' nello script e' attiva l'espansione ritardata e il ! verrebbe cancellato.
Limite da annotare: quando la misura di copertura fallisce, il programma lo riporta come "0 test passano" invece che come
errore della misura; con la correzione non succede, ma va controllato nei log (copertura_prima_maven.txt).
Altri controlli: compilazione di Lang la prima volta ~27 s (264 classi + 373 test), poi 8-13 s; CLI 10-13 s;
surefire eseguito una sola volta; nessun problema di codifica con l'ISO-8859-1 di Lang (la v0.6.1 non serve per ora).

Esempio per la tesi (eccezione inventata, 7B su CharUtils.isAsciiAlphanumeric, attempt3_CharUtilsLlmTest.java.txt):
    assertThrows(IllegalArgumentException.class, () -> charUtils.isAsciiAlphanumeric((char) 128)); // Out of ASCII range
    assertThrows(IllegalArgumentException.class, () -> charUtils.isAsciiAlphanumeric((char) -1)); // Negative value
Il metodo non lancia eccezioni: per i caratteri fuori dall'ASCII restituisce semplicemente false. Il modello non ha
rispettato la regola del prompt v4 "solo eccezioni che il codice lancia davvero" e non l'ha corretta nemmeno con il
messaggio di errore (2 riparazioni, la 3a identica alla 2a). Il test e' stato disattivato correttamente con @Disabled e
gli altri 2 test (casi normali e casi limite) tengono il 100% di copertura. Nota di stile: il modello crea un oggetto con
new CharUtils() (costruttore deprecato) per chiamare un metodo statico.
Rilancio della pilota:
    rmdir /s /q runs\finali\v0.6.0
    scripts\prove_finali.bat sessioni\pilota.txt 7b

Prova pilota, 3o giro (18/11/2026, 15:43-15:56 il 7B, 16:03-16:36 il 9B, con -P-jacoco): un solo agente JaCoCo
(0.8.16) in tutti i log, nessun avviso sul profilo.
    7B Lang CharUtils.isAsciiAlphanumeric  TEST_FAILURE 3 tent.  2 test validi (1 @Disabled)  100%/100%  361 s
    7B CLI  Util.stripLeadingHyphens       PASS 2 tent.          5 test validi                100%/100%  323 s
    9B Lang CharUtils.isAsciiAlphanumeric  PASS 3 tent.          6 test validi                100%/100%  993 s
    9B CLI  Util.stripLeadingHyphens       COMPILE_ERROR 3 tent. 0 test (18 generati)         -          923 s
Il 7B su Lang ha dato gli stessi test e la stessa copertura del 2o giro (temperatura 0, seed 42: prove ripetibili).
Il 9B su Lang: 1o tentativo troncato a 3072 token dopo 646 s, 2o con errore di compilazione (int -> char), 3o PASS.
Esempio per la tesi (riparazione riuscita, 7B su CLI): al 1o tentativo "new Util()" -> "Util() has private access";
con il messaggio di errore il modello chiama direttamente Util.stripLeadingHyphens(...) e i 5 test passano.

DIFETTO DEL PROTOTIPO trovato dal 9B su CLI: il prompt v4 chiudeva con la regola costruita dal programma
    Util has no dependencies: do not use Mockito at all, create the object with new Util().
cioe' chiedeva proprio cio' che l'errore del compilatore vietava (Util() has private access). Il 9B ha obbedito alla
regola in tutti e 3 i tentativi (il 3o identico al 2o); il 7B l'ha ignorata e per questo si e' corretto. La regola
guardava solo se la classe ha dipendenze e non se il metodo e' statico: nei progetti finali e' un caso frequente
(StringUtils, CharUtils, Util: solo metodi statici, spesso costruttore privato). Errore del prompt costruito dal
programma, non del modello.
Nel test del 9B c'erano anche stringhe non ASCII ("日本語" scritte come caratteri veri): su CLI (UTF-8)
va bene, su Lang (sorgenti ISO-8859-1) si rovinerebbero in compilazione.

## v0.6.1 (18/11/2026)

1. PromptBuilder: se il metodo e' statico (parola static nell'intestazione, commenti esclusi) la regola diventa
   "<metodo> is static: call it directly as <Classe>.<metodo>(...). Do not create a <Classe> object (its constructor
   may be private) and do not use Mockito." Per i metodi d'istanza la regola resta identica alla v4.
2. GenerationRun: dopo l'aggiunta automatica degli import ogni carattere non ASCII del test diventa \uXXXX (Java lo
   legge uguale con qualsiasi codifica); log "caratteri non ASCII convertiti in \uXXXX", result.json nonAsciiEscaped.
3. Main.VERSION 0.6.1; prove_finali.bat: VER=v061, risultati in runs\finali\v0.6.1.
Metriche, potatura con @Disabled e riepilogo invariati. Le prove finali partono tutte dalla v0.6.1.
Controllo (18/11): compilazione, 13 casi di prova su isStaticMethod/mockitoRule/escapeNonAscii, dry-run su una
classe Util con costruttore privato (la regola nuova compare nel prompt), test con escape compilato in ISO-8859-1.

Comandi:
    cd C:\dev\llm-unit-test-gen
    mvn -q -DskipTests package
    move runs\finali\v0.6.0 runs\sviluppo\pilota-v0.6.0
    scripts\prove_finali.bat sessioni\pilota.txt 9b
Dopo il controllo:
    move runs\finali\v0.6.1 runs\sviluppo\pilota-v0.6.1

Verifica della v0.6.1 (20/11/2026, 8:53-9:17, solo 9B, sessione pilota): correzione riuscita.
    9B Lang CharUtils.isAsciiAlphanumeric  PASS 1 tent.  13 test validi  100%/100%  231 s  (v0.6.0: 3 tent., 993 s)
    9B CLI  Util.stripLeadingHyphens       PASS 3 tent.   8 test validi  100%/100%  1157 s (v0.6.0: COMPILE_ERROR)
Su Lang il log mostra "caratteri non ASCII convertiti in \uXXXX": la conversione e' servita gia' alla prima prova.
Su CLI: 1o tentativo troncato a 3072 token (736 s), 2o con 2 valori attesi sbagliati, 3o PASS.
Il troncamento del 9B resta un limite aperto (2 casi su 4 nella pilota).
Risultati in runs\finali\v0.6.1; da spostare prima delle prove finali:
    move runs\finali\v0.6.1 runs\sviluppo\pilota-v0.6.1

## Prove finali: scelta dei 30 metodi e sessioni (20/11/2026)

Analizzati i sorgenti di Commons Lang 3.22.0 e Commons CLI 1.11.0 (300 file, ~4200 metodi). Criteri di scelta:
- metodo non sovraccaricato (il programma non distingue gli overload) e non deprecato;
- nessuna dipendenza dall'ambiente (ora, sistema operativo, numeri casuali, class loader, thread);
- niente metodi d'istanza di classi con costruttore privato (Fraction, Range, TextStyle): la regola v4 per i metodi
  d'istanza senza dipendenze chiede "new Classe()", che non compilerebbe;
- il programma deve trovare la dichiarazione giusta: SourceReader prende la prima riga che somiglia a una
  dichiarazione e a volte e' una chiamata ("return getValueType(ch);"). Scartati per questo
  PatternOptionBuilder.getValueType e DefaultParser.handleUnknownToken (limite del prototipo, per la tesi).
Categorie: S semplice, B molti rami, E lancia eccezioni, D metodo d'istanza con dipendenze o stato (caso Mockito).
Ogni sessione: 6 metodi di Lang e 4 di CLI, con tutte le categorie (anche 2 sessioni su 3 restano rappresentative).
    sessione1: Lang difference S, normalizeSpace B, isMixedCase B, mode S, intToHexDigitMsb0 B+E, toMap B+E;
               CLI stripLeadingAndTrailingQuotes S, indexOfWrap B+E, OptionGroup.setSelected D+E, getMatchingOptions D
    sessione2: Lang getDigits S, overlay B, ObjectUtils.isEmpty B, CharSetUtils.keep S, hexToInt E, toChronoUnit E;
               CLI OptionValidator.validate E, Option.processValue D+E, handleConcatenatedOptions D, appendList D
    sessione3: Lang rotate S, substringsBetween B, abbreviateMiddle B, toCharArray S, createBigInteger B+E,
               ArrayUtils.startsWith B; CLI help.Util.indexOfNonWhitespace S, addOptionGroup D,
               checkRequiredOptions D+E, appendHeader D+E
Tempi stimati: 7B ~6 min a metodo (1 h a sessione), 9B ~16 min a metodo (2,5-3 h a sessione).

Piano: 20/11 solo 7B sulle sessioni 1 e 2 (~2 h), poi il 9B nei giorni seguenti. Risultati tutti in
runs\finali\v0.6.1 (lo script salta le prove gia' fatte, riepilogo.txt unico con la colonna sessione).
    cd C:\dev\llm-unit-test-gen
    call scripts\prove_finali.bat sessioni\sessione1.txt 7b & call scripts\prove_finali.bat sessioni\sessione2.txt 7b
Giorno dopo (9B, ~2,5-3 h per sessione):
    scripts\prove_finali.bat sessioni\sessione1.txt 9b

Prove finali 7B, sessioni 1 e 2 con la v0.6.1 (20/11/2026, 15:45-18:16, 20 metodi): PASS 5, test falliti poi
disattivati 4, COMPILE_ERROR 9, SKIPPED_CONTEXT 2. Cause dei 9 errori di compilazione:
- 5 metodi d'istanza di CLI: "package org.mockito.junit.jupiter does not exist". Commons CLI ha solo mockito-core,
  la regola v4 chiede @ExtendWith(MockitoExtension.class). Problema dell'ambiente/prototipo, non del modello.
- ObjectUtils.isEmpty: Map.of non esiste in Java 8 (Lang compila in 1.8 e il modello non lo sa). Ambiente.
- DurationUtils.toChronoUnit: import di ChronoUnit e TimeUnit mancanti, l'ImportFixer non li conosceva. Prototipo.
- Util.stripLeadingAndTrailingQuotes: "\v" non e' un escape Java. Modello.
- Conversion.hexToInt: letterale troppo grande per un int. Modello.
SKIPPED_CONTEXT (mode, keep): anche al livello 4 le firme intere di ArrayUtils/StringUtils superano il budget
(10.599 e 6712 token). Serie conservata in runs\sviluppo\finali-7b-v0.6.1 come confronto prima/dopo.

## v0.6.2 (20/11/2026)

1. WorkspaceCopier.addMockitoJunitJupiter: nella copia di lavoro, se il pom ha mockito-core con versione esplicita
   ma non mockito-junit-jupiter, la aggiunge con la stessa versione (CLI: ${commons.mockito.version}). Log
   "aggiunta mockito-junit-jupiter ...", result.json mockitoJunitJupiterAdded. Originale intatto; Lang e
   biblioteca-dev invariati.
2. prove_finali.bat: --mvn con -Dmaven.compiler.testRelease=17 (solo i test in Java 17, progetto in Java 8);
   VER=v062, risultati in runs\finali\v0.6.2.
3. ImportFixer: aggiunti ChronoUnit, TimeUnit, Duration, HashMap, HashSet, Set, Arrays, Collections, Collection,
   BigInteger.
4. ContextBuilder: livello 5 = come L4, ma delle classi collegate solo i metodi chiamati dal metodo da testare.
   ObjectUtils.mode 10.599 -> 1224 token, CharSetUtils.keep 6712 -> 602. I livelli 1-4 non cambiano (verificato su
   difference L4 895 token e isAsciiAlphanumeric L3 1076 token, uguali alla v0.6.1).
Prompt v4 e regola su Mockito invariati. Controllo (20/11): compilazione, pom di CLI (blocco aggiunto una
volta sola), pom di Lang invariato, import su codice di prova, dry-run di mode e keep. testRelease da verificare sul PC.

Comandi:
    cd C:\dev\llm-unit-test-gen
    mvn -q -DskipTests package
    move runs\finali\v0.6.1 runs\sviluppo\finali-7b-v0.6.1
    call scripts\prove_finali.bat sessioni\sessione1.txt 7b & call scripts\prove_finali.bat sessioni\sessione2.txt 7b

Prove finali 7B, sessioni 1 e 2 con la v0.6.2 (20/11/2026, 20:41-23:08, 2,33 h): confronto con la v0.6.1
    misura (20 metodi)                 v0.6.1        v0.6.2
    PASS / test falliti / COMPILE_ERROR / saltati   5/4/9/2   9/8/3/0
    metodi con almeno un test valido   9             16
    test validi                        75            125
    copertura media righe / branch     36,1/33,5%    58,8/57,0%   (0% per i metodi senza test validi)
    Commons Lang (12)                  49,1/46,8%    83,7/82,2%
    Commons CLI (8)                    16,6/13,5%    21,4/19,3%
Cambiati per le correzioni: mode e keep (livello 5), isEmpty (testRelease 17), toChronoUnit (ImportFixer),
handleConcatenatedOptions, appendList, getMatchingOptions (mockito-junit-jupiter). Gli altri 12 metodi identici.
hexToInt: prompt identico byte per byte nelle due versioni, ma risposta diversa del 7B (636 -> 587 token): con
temperatura 0 e seed 42 Ollama e' ripetibile quasi sempre (19 su 20) ma non sempre. Limite da citare; il
miglioramento di hexToInt NON va attribuito alla v0.6.2.
Tempi reali: 7B in media 7 min a metodo (Lang 2-10 min, CLI 4-16 min: prompt fino a 3800 token); due sessioni
2,3-2,5 h. Stima 9B: 3,5-4 h a sessione, da lanciare di notte (con il 9B il PC non regge anche il browser).
Prossimi comandi:
    scripts\prove_finali.bat sessioni\sessione1.txt 9b      (di notte)
    scripts\prove_finali.bat sessioni\sessione3.txt 7b      (~1,2 h)

Prove finali 9B, sessione 1 con la v0.6.2 (21/11/2026, 19:02-22:13, 3,2 h, ~19 min a metodo):
    PASS 4, test falliti poi disattivati 2, TRUNCATED 3, SKIPPED_CONTEXT 1; 6 metodi con test validi, 56 test validi,
    copertura media righe 60,0% (7B sulla stessa sessione: 68,3%, 69 test validi, 7 metodi).
    Dove risponde il 9B arriva sempre al 100% di righe e branch (intToHexDigitMsb0 100% contro 27,8% del 7B;
    stripLeadingAndTrailingQuotes PASS dove il 7B non compilava).
CRITICITA' IMPORTANTE: 13 chiamate al 9B su 27 troncate a 3072 token (il modello ripete test quasi uguali);
mode, indexOfWrap e setSelected troncati in tutti e 3 i tentativi; ~10 min persi per ogni troncamento.
getMatchingOptions: prompt di riparazione oltre il budget anche al livello 5 (codice lungo del tentativo 2).

## v0.6.3 (21/11/2026): recupero delle risposte troncate

CodeExtractor.recoverTruncated: in una risposta troncata tiene la classe fino all'ultimo membro completo (conta le
graffe ignorando stringhe, caratteri e commenti), scarta il pezzo incompleto e chiude la classe. Se non resta
nemmeno un @Test completo si fa come prima (risposta scartata). Log "recuperati N metodi @Test completi",
result.json truncatedRecovered. Prompt v4 invariato. Senza troncamenti la v0.6.3 si comporta come la v0.6.2,
quindi si rifanno solo le prove con almeno un troncamento.
Controllo (21/11) sulle risposte troncate vere: 9B mode 24 test su 25, indexOfWrap 22/23, normalizeSpace
18/19, setSelected 14/15; 7B getMatchingOptions 51/52; 9B getMatchingOptions nessuno (solo commenti di
ragionamento: comportamento vecchio). Casi limite: classe gia' chiusa non toccata, nessun test completo -> null.
Effetto collaterale: i test recuperati sono spesso quasi duplicati (gonfiano i test validi, non la copertura).
Da chiedere al professore lunedi' 23/11: se il recupero e' un approccio corretto o se lasciare i troncamenti
come risultato; e se Commons Lang e CLI vanno bene come progetti per la tesi.
Risultati: runs\finali\v0.6.3. Dati finali = v0.6.2 per le prove senza troncamenti + v0.6.3 per il resto.
Comandi:
    cd C:\dev\llm-unit-test-gen
    mvn -q -DskipTests package
    call scripts\prove_finali.bat sessioni\rifare_v063_7b.txt 7b & call scripts\prove_finali.bat sessioni\sessione3.txt 7b
    scripts\prove_finali.bat sessioni\rifare_v063_9b.txt 9b      (~2-2,5 h, quando il PC non serve)

7B con la v0.6.3 (22/11/2026, 18:06-19:26): rifacimento di getMatchingOptions + sessione 3.
    getMatchingOptions: prompt identico byte per byte alla v0.6.2, ma niente troncamento questa volta (420 token):
    secondo caso di ripetibilita' non totale; esito uguale (TEST_FAILURE, 0 test validi).
    sessione 3: PASS 1, test falliti poi disattivati 6, COMPILE_ERROR 3; 42 test validi; righe/branch 57,2/56,4%; 1,16 h.
    Errori di compilazione tutti del modello: eccezione controllata senza throws (checkRequiredOptions), metodi
    inventati (addOptionGroup: getLongOpts(), get(int) su Collection), argomenti sbagliati (createBigInteger).
7B COMPLETO sui 30 metodi (v0.6.2 sessioni 1-2 + v0.6.3 sessione 3 e getMatchingOptions), 3,37 h:
    PASS 10, test falliti poi disattivati 14, COMPILE_ERROR 6; metodi con test validi 23/30; test validi 167;
    copertura media righe/branch 58,2/56,8% (Lang 18 metodi 80,5/77,8%, CLI 12 metodi 24,9/25,3%).
Prossimo: 9B rifacimento (sessioni\rifare_v063_9b.txt 9b), poi 9B sessioni 2 e 3 dopo la risposta del professore.

9B con la v0.6.3, parte 1 (22/11/2026, 20:04-21:21, sessioni\rifare_v063_9b_parte1.txt): verifica del recupero.
    mode         v0.6.2 TRUNCATED 0 test -> v0.6.3 24 recuperati, 22 validi, 100/100%   (1640 s)
    indexOfWrap  v0.6.2 TRUNCATED 0 test -> v0.6.3 22 recuperati, 21 validi, 84,6/71,4% (2184 s; 7B 61,5%)
    setSelected  v0.6.2 TRUNCATED 0 test -> v0.6.3 14 recuperati ma COMPILE_ERROR (AlreadySelectedException non
                 dichiarata, come il 7B); riparazione saltata: prompt 4696 token > budget 4032 anche al livello 5.
Il recupero salva 2 metodi su 3 (0 -> 43 test validi). Limiti: le risposte lunghe del 9B fanno superare il budget
anche al prompt di riparazione (gia' visto su getMatchingOptions); l'esito SKIPPED_CONTEXT in quel caso e'
fuorviante (il tentativo 1 era COMPILE_ERROR). Il tempo dei troncamenti resta (~10-15 min a risposta).
Restano da rifare con la v0.6.3 (9B): normalizeSpace, isMixedCase, stripLeadingAndTrailingQuotes,
getMatchingOptions -> scripts\prove_finali.bat sessioni\rifare_v063_9b.txt 9b (salta i 3 gia' fatti).

9B sessione 2 con la v0.6.3 (23/11/2026, 18:34-22:08, 3,6 h):
    TEST_FAILURE poi disattivati 5 (overlay 16 test 90,9%, keep 30 100%, hexToInt 23 100%, toChronoUnit 7 88,9%,
    validate 6 92,9%), COMPILE_ERROR 1 (processValue), SKIPPED_CONTEXT 4 (getDigits, isEmpty,
    handleConcatenatedOptions, appendList). Metodi con test validi 5/10 (7B: 9/10), test validi 82 (7B: 56),
    copertura media righe 47,3% (7B 59,2%), sui soli metodi con test validi 94,5% (7B 65,8%).
Causa dei 4 saltati: classi di test enormi (recuperati 42, 51, 6, 40 test) con almeno un errore di compilazione ->
tutta la classe non compila -> il prompt di riparazione con tutto il codice supera il budget anche al livello 5
(4287-5217 token contro 4032) -> metodo saltato. Stesso effetto di setSelected e getMatchingOptions.
overlay: prompt di riparazione stimato 4027 token ma reale 4237 (avviso "prompt + num_predict superano num_ctx").
Correzioni possibili (da decidere dopo la risposta del professore): 1) su COMPILE_ERROR disattivare solo i test
che non compilano (righe di javac -> metodi @Test); 2) nel prompt di riparazione solo i test con errori;
3) prompt v5 con un massimo di 10-15 test (richiede di rifare tutto). 1 e 2 cambiano anche i COMPILE_ERROR del 7B.


9B sessione 3 con la v0.6.3 (25/11/2026, 17:10-20:11, 3,0 h, scripts\prove_finali.bat sessioni\sessione3.txt 9b):
    PASS 1 (startsWith 35 test 84,6%), TEST_FAILURE poi disattivati 4 (rotate 23 test 100%, abbreviateMiddle 21 80%,
    createBigInteger 24 100%, indexOfNonWhitespace 22 100%), COMPILE_ERROR 3 (toCharArray, checkRequiredOptions,
    appendHeader), SKIPPED_CONTEXT 2 (substringsBetween, addOptionGroup). Metodi con test validi 5/10 (7B: 7/10),
    test validi 125 (7B: 42), copertura media righe 46,5% (7B 57,2%), sui soli riusciti 92,9% (7B 81,7%).
    Troncamento in 7 prime generazioni su 10. createBigInteger e indexOfNonWhitespace: riparazione saltata per budget,
    ma salvati da tentativo migliore + potatura (i test compilavano).
Analisi degli errori di compilazione (righe di javac -> metodi @Test; quanti test resterebbero con la correzione 1):
    substringsBetween     34 test su 39 con errori (tratta il risultato String[] come String)      -> ne restano 5
    addOptionGroup         6 su 8 (getOptionGroups().containsKey: e' una Collection, non una Map)   -> ne restano 2
    toCharArray            2 su 17 (char literal '𝌇': un carattere supplementare non sta in un char) -> 15
    checkRequiredOptions   1 su 3 (assertThrows con tre argomenti, usato per "non deve lanciare")  -> 2
    appendHeader           1 su 10 (IOException non dichiarata)                                   -> 9
    In tutti i casi gli errori sono dentro i metodi @Test, mai nei campi o nel setup: la correzione 1 e' applicabile
    a tutti e 5. Su toCharArray e appendHeader il modello ha ripetuto lo stesso codice nelle riparazioni.

## v0.7.0 (26/11/2026): recupero dei test che compilano

Problema (sessioni 2 e 3 del 9B): classi di test grandi con un errore di compilazione in pochi test -> tutta la classe
non compila -> il prompt di riparazione supera il budget -> metodo perso (COMPILE_ERROR o SKIPPED_CONTEXT).
Correzione (decisa il 26/11, il professore non aveva ancora risposto):
- il ciclo generazione/riparazione NON cambia; il recupero interviene solo alla fine, se nessun tentativo compila;
- dall'ultimo tentativo con COMPILE_ERROR si leggono le righe degli errori di javac (XxxLlmTest.java:[riga,col]),
  si trovano i metodi @Test che le contengono, si tolgono e si ricompila (fino a 3 giri: alcuni errori, come le
  eccezioni non dichiarate, javac li mostra solo quando gli altri sono spariti);
- non si usa @Disabled: un metodo disattivato viene compilato lo stesso;
- se un errore sta fuori dai test (import, campi, @BeforeEach, metodi di appoggio) non si tocca nulla;
- poi valutazione normale (JaCoCo, @Disabled sui test che falliscono). Nel riepilogo l'esito resta COMPILE_ERROR
  (o SKIPPED_CONTEXT), la potatura diventa RESCUED_PRUNED_PASS / RESCUED_NOT_NEEDED, test-generati resta il numero
  scritto dal modello;
- traccia nella cartella della prova: recupero_compilazione\test_tolti_non_compilano.txt (test e messaggio di javac),
  giroN_maven.txt, <classe>_recuperata.java.txt; in result.json la sezione compileRescue.

Rivalutazione delle prove gia' fatte (senza modello: riprende codice e output di Maven salvati del tentativo):
    cd C:\dev\llm-unit-test-gen
    mvn -q -DskipTests package
    scripts\rivaluta.bat runs\finali\v0.6.3
    scripts\rivaluta.bat runs\finali\v0.6.2
  Risultati in runs\finali\v0.7.0-rivalutate\<progetto>\<classe>\<prova>_v070r_..., riepilogo.txt nella stessa cartella
  (esito, tentativi e durata sono quelli della prova originale). Le prove gia' rivalutate si saltano.
  Valido perche' il ciclo non cambia: e' il risultato che la v0.7.0 avrebbe dato con le stesse risposte del modello.
  Nella tesi va scritto: "rivalutate con la v0.7.0 sulle risposte gia' prodotte".
Prove nuove: scripts\prove_finali.bat come prima, ora salva in runs\finali\v0.7.0 (VER=v070).
Verifica fatta prima di applicare: sui file della sessione 3 del 9B i test trovati con errori sono quelli
dell'analisi a mano (restano 5, 2, 15, 2, 9 test), nessun errore fuori dai test.

Rivalutazione v0.7.0 (26/11/2026, 19:51-19:58, scripts\rivaluta.bat runs\finali\v0.6.3 e v0.6.2): 18 prove rivalutate
(tutte quelle che non compilavano), meno di 7 minuti. Risultati in runs\finali\v0.7.0-rivalutate\riepilogo.txt.
  Recuperate con test validi (9): getDigits 9B 35 test 100%, isEmpty 9B 24 100%, stripLeadingAndTrailingQuotes 7B 15 83,3%,
    toCharArray 9B 14 100%, createBigInteger 7B 8 80,8%, addOptionGroup 9B 2 75%, checkRequiredOptions 9B 2 66,7%,
    checkRequiredOptions 7B 1 66,7%, appendHeader 9B 1 72,7%.
  Compilano ma nessun test passa, RESCUED_NOTHING_LEFT (4): substringsBetween 9B, appendList 9B, addOptionGroup 7B, setSelected 7B.
  Ogni test aveva un errore, NOTHING_LEFT (3): setSelected 9B, getMatchingOptions 9B (v0.6.2), processValue 7B.
  Errori fuori dai test, ERRORS_OUTSIDE_TESTS (2): handleConcatenatedOptions 9B, processValue 9B.
Confronto (prima -> v0.7.0): sessione 2 9B 5/10 -> 7/10 metodi, copertura media 47,3% -> 67,3% (7B invariato 9/10, 59,2%);
  sessione 3 7B 7/10 -> 9/10, 57,2% -> 71,9%; 9B 5/10 -> 9/10, 46,5% -> 77,9%.
  7B sui 30 metodi: 23 -> 26 metodi con test validi, 167 -> 191 test validi, copertura media 58,2% -> 65,9%.
  Con il recupero il 9B e' pari o migliore del 7B nelle sessioni 2 e 3.
Limite: il recupero salva i test che compilano, non li rende buoni (appendHeader: resta 1 test, copertura 90,9% -> 72,7%
  dopo la potatura). Nei risultati i metodi recuperati vanno distinti.
Prossimo: 9B, 4 metodi da rifare (normalizeSpace, isMixedCase, stripLeadingAndTrailingQuotes, getMatchingOptions) con la v0.7.0:
  ATTENZIONE: con VER=v070 lo script non riconosce le 3 prove gia' fatte in v0.6.3 (mode, indexOfWrap, setSelected) e
  rifarebbe tutti e 7 i metodi di rifare_v063_9b.txt: serve un file di sessione con solo i 4 metodi mancanti.
  File creato: sessioni\rifare_9b_parte2.txt (normalizeSpace, isMixedCase, stripLeadingAndTrailingQuotes, getMatchingOptions).
    cd C:\dev\llm-unit-test-gen
    scripts\prove_finali.bat sessioni\rifare_9b_parte2.txt 9b      (~2-2,5 h, di giorno; salva in runs\finali\v0.7.0)

9B, ultimi 4 metodi con la v0.7.0 (26/11/2026, 20:08-21:04, 0,9 h, sessioni\rifare_9b_parte2.txt):
    normalizeSpace TEST_FAILURE poi disattivati, 10 test 100% (tentativo 1 recuperato dal troncamento; riparazione oltre budget);
    isMixedCase 40 test 100%; stripLeadingAndTrailingQuotes PASS al primo tentativo, 39 test 100%;
    getMatchingOptions SKIPPED_CONTEXT, recupero NOTHING_LEFT (errori in tutti i test): mai riuscito con nessuna versione
    e nessun modello.
RISULTATI COMPLETI SUI 30 METODI (v0.7.0, prove vecchie rivalutate; 9B sessione 1: difference, intToHexDigitMsb0, toMap
dalla v0.6.2, mode e indexOfWrap dalla v0.6.3, gli altri dalla v0.7.0):
                                   7B        9B
    metodi con test validi         26/30     24/30
    test validi                    191       440
    copertura media righe (30)     65,9%     74,5%
    Commons Lang (18 metodi)       85,0%     91,4%
    Commons CLI (12 metodi)        37,4%     49,3%
  9B per sessione: 8/10, 7/10, 9/10 metodi; copertura 78,5%, 67,3%, 77,9%.
  Il 9B riesce su un po' meno metodi ma scrive piu' del doppio dei test e copre di piu' su entrambi i progetti.
  CLI molto piu' difficile di Lang per tutti e due (piu' stato, eccezioni controllate). getMatchingOptions 0 per entrambi.
Prove dei modelli COMPLETE. Prossimo: confronto con Randoop sugli stessi 30 metodi.

## v0.8.0 (27/11/2026): confronto con Randoop

Randoop 4.3.4 (C:\tools\randoop-4.3.4\randoop-all-4.3.4.jar) sugli stessi 30 metodi delle sessioni 1-3.
Randoop lavora per classe: i 30 metodi stanno in 16 classi (8 Lang, 8 CLI). Per ogni classe:
- copia del progetto e mvn compile (stesse opzioni Maven delle prove dei modelli);
- Randoop con --time-limit=60 --randomseed=42 --no-error-revealing-tests=true, nel pacchetto della classe
  (cosi' chiama anche i metodi protected e package-private, come i test dei modelli); oltre alla classe riceve le
  classi del progetto che compaiono nei parametri dei suoi metodi e costruttori non privati (es. DefaultParser:
  Option e Options), altrimenti non sa creare gli argomenti;
- i test sono JUnit 4: nella copia di lavoro si aggiungono junit-vintage-engine (versione dal BOM di JUnit di
  commons-parent) e junit 4.13.2; si toglie la suite RegressionTest, che farebbe girare ogni test due volte;
- JaCoCo come per i modelli; i test che falliscono si TOLGONO (fino a 3 giri; @Disabled e' di JUnit 5) e si rimisura;
- riepilogo.txt con le stesse colonne, una riga per metodo. I conteggi dei test sono della classe intera
  (StringUtils: 60 s in tutto per i suoi 8 metodi); il confronto alla pari e' sulla copertura per metodo.
Differenza con i modelli: i modelli scrivono JUnit 5 e usano Mockito se servono dipendenze; Randoop scrive JUnit 4 e
non usa Mockito. Esecuzione e misura identiche (Maven, Surefire, JaCoCo).
Comandi:
    cd C:\dev\llm-unit-test-gen
    mvn -q -DskipTests package
    scripts\prove_randoop.bat          (60 s a classe, ~40-50 min; risultati in runs\finali\randoop-60s)
    scripts\prove_randoop.bat 300      (eventuale secondo giro con 300 s a classe, ~2 h; runs\finali\randoop-300s)
Le classi gia' fatte si saltano: rilanciando si riparte da dove ci si era fermati.

Prove Randoop 60 s (27/11/2026, 14:51-15:20, 29 min, scripts\prove_randoop.bat, runs\finali\randoop-60s):
    16 classi, tutte compilano; 17.426 test generati, 3 falliti e tolti (ArrayUtils), 17.423 tenuti.
    Copertura righe media: 30 metodi 72,7% (7B 65,9%, 9B 74,5%); Lang 67,4% (7B 85,0%, 9B 91,4%);
    CLI 80,7% (7B 37,4%, 9B 49,3%).
    9B contro Randoop metodo per metodo: 9B meglio su 15, Randoop meglio su 9 (substringsBetween, indexOfWrap,
    appendList, appendHeader, setSelected, getMatchingOptions, addOptionGroup, processValue, handleConcatenatedOptions),
    pari su 6. Migliore dei due per ogni metodo: 90,7% -> approcci complementari.
    Randoop debole su input specifici di Lang: toMap 12,5%, intToHexDigitMsb0 38,9%, toCharArray 29,4%,
    createBigInteger 46,2%, toChronoUnit 0% (non pubblico: Randoop chiama direttamente solo i membri pubblici,
    "PUBLIC MEMBERS" nel log di Randoop; il pacchetto dei test non basta).
    Qualita': Randoop asserzioni di regressione e nessun mock; i modelli asserzioni sul comportamento atteso.

Prove Randoop 300 s (27/11/2026, 15:29-17:04, ~1 h 35 min, scripts\prove_randoop.bat 300, runs\finali\randoop-300s):
    97.565 test; ArrayUtils 6 falliti e tolti. Copertura righe media: 30 metodi 73,4%; Lang 76,6%; CLI 68,5%.
    TextHelpAppendable: NO_TESTS, Randoop si e' fermato ("Randoop failed", uscita 1) su una sequenza con
    setMaxWidth(1) seguito da printWrapped(...): probabile errore grave o ciclo infinito; tutto il lavoro della classe
    perso. Con i valori del giro da 60 s per quella classe: CLI 89,1%, media 81,6%. Possibile difetto di CLI, da verificare.
    Migliorano con piu' tempo: toMap 12,5 -> 87,5%, intToHexDigitMsb0 38,9 -> 77,8%, hexToInt 72,7 -> 100%,
    startsWith 69,2 -> 84,6%, setSelected/getMatchingOptions/processValue/checkRequiredOptions -> 100%.
    Non migliorano: toCharArray 29,4%, createBigInteger 46,2%, toChronoUnit 0%, difference 62,5%.
    9B contro Randoop 300 s: 9B meglio su 14, Randoop su 7, pari 9; migliore dei due 91,2%.

## Terzo progetto: spring-petclinic (01/12/2026)

Perche': i 30 metodi di Lang e CLI sono quasi tutti statici, quindi il criterio "isolano le dipendenze tramite mock" della
mail del 2/11 e' poco verificato; la mail parla di progetti Java/Spring Boot e di 30-50 metodi da 2-3 progetti. Il professore
non ha risposto (mail del 30/11), decisione presa da noi. Citato in letteratura: ASTER (Pan et al., arXiv 2409.03093) usa
Commons CLI e PetClinic e si confronta con EvoSuite.
Progetto: spring-petclinic, commit 6b2ad3e (28/11/2026), Spring Boot 4.2, Java 17, licenza Apache 2.0; Mockito gia' presente
(spring-boot-starter-webmvc-test). Clone e build:
    cd C:\dev\progetti-input
    git clone https://github.com/spring-projects/spring-petclinic.git
    cd spring-petclinic
    git checkout 6b2ad3e
    mvn -B -DskipTests -Dspring-javaformat.skip=true -Dcheckstyle.skip=true package
  (sorgenti zippati per la lettura da remoto: powershell Compress-Archive -Path src\main\java\* -DestinationPath ..\sorgenti-petclinic.zip)
prove_finali.bat: aggiunto -Dspring-javaformat.skip=true (il plugin di formattazione rifiuterebbe i test generati).
Criteri di scelta dei metodi: almeno una dipendenza esterna da simulare (repository o oggetti di Spring MVC: Model,
BindingResult, RedirectAttributes), non sovraccaricati, non deprecati, non banali (no metodi che restituiscono solo il nome di
una vista), preferiti quelli con piu' rami. 10 metodi in sessioni\sessione4.txt:
    OwnerController: processCreationForm, processFindForm, processUpdateOwnerForm, showOwner
    PetController: processCreationForm, processUpdateForm
    VisitController: loadPetWithVisit, processNewVisitForm
    VetController: showVetList;  PetTypeFormatter: parse
  Totale 40 metodi da 3 progetti. Pilota (sessioni\pilota_petclinic.txt): PetTypeFormatter.parse, OwnerController.processFindForm.
Comandi (dalla cartella del prototipo):
    scripts\prove_finali.bat sessioni\pilota_petclinic.txt 7b      (pilota, ~15 min)
    scripts\prove_finali.bat sessioni\sessione4.txt 7b             (~1 h 15)
    scripts\prove_finali.bat sessioni\sessione4.txt 9b             (~3 h, di giorno)
  Randoop sullo stesso progetto: da adattare prove_randoop.bat (oggi legge le sessioni 1-3).
Dopo le prove: misura dell'uso di Mockito (@Mock, when, verify) dai test salvati.

Pilota petclinic con la v0.8.0 (01/12/2026, 20:33-20:53, sessioni\pilota_petclinic.txt 7b, runs\finali\v0.8.0):
    PetTypeFormatter.parse: COMPILE_ERROR. I 3 test del 7B erano corretti (@Mock PetTypeRepository, @InjectMocks, when):
      mancavano solo gli import java.text.ParseException e java.util.Locale, che ImportFixer non conosceva; nelle
      riparazioni il modello ha restituito lo stesso codice; recupero v0.7.0 NOTHING_LEFT (errore in tutti i test).
    OwnerController.processFindForm: TEST_FAILURE, 0 test su 5 (PotentialStubbingProblem di Mockito in tutti):
      il modello ha preparato il mock con PageRequest.of(1, 10), il codice usa PageRequest.of(0, 5). Il calcolo sta nel
      metodo privato findPaginatedForOwnersLastName, il cui corpo NON era nel prompt (i metodi diversi da quello testato
      compaiono solo come firme); idem l'attributo "listOwners" (in addPaginationModel).
    Osservazioni per la tesi: la riparazione non corregge ne' import mancanti ne' argomenti dei mock (il 7B ripete il
    codice); la modalita' rigida di Mockito (strict stubs) fa fallire i test se gli argomenti di un mock non coincidono.

## v0.8.1 (01/12/2026): import della classe testata e metodi privati nel contesto
1. ImportFixer aggiunge gli import della classe testata e delle classi collegate quando il test usa una di quelle
   classi senza importarla (gli import sono gia' nel prompt); in piu' Locale, ParseException e classi di Spring usate
   nei test al posto dei mock (ExtendedModelMap, ConcurrentModel, BeanPropertyBindingResult, MapBindingResult,
   RedirectAttributesModelMap, PageImpl, PageRequest).
2. ContextBuilder: i metodi privati della classe chiamati dal metodo testato (anche indirettamente) compaiono per
   intero nel prompt, a tutti i livelli ("// private methods called by ... (full source)").
3. prove_finali.bat: VER=v081, risultati in runs\finali\v0.8.1.
Conseguenza su Lang e CLI: la correzione 2 cambierebbe il prompt di 8 dei 30 metodi gia' provati (overlay, keep,
validate, processValue, handleConcatenatedOptions, appendList, abbreviateMiddle, appendHeader), tra cui alcuni su
cui i modelli fallivano. NON si rifanno ora: i risultati di Lang e CLI restano quelli della v0.7.0/v0.8.0; nella tesi
va scritto che il contesto con i metodi privati e' stato introdotto per petclinic. Possibile esperimento dopo gli esami:
rifare quegli 8 metodi con la v0.8.1 e misurare l'effetto della correzione.
Comandi:
    cd C:\dev\llm-unit-test-gen
    mvn -q -DskipTests package
    scripts\prove_finali.bat sessioni\pilota_petclinic.txt 7b
Pilota petclinic con la v0.8.1 (01/12/2026, 21:00-21:16, runs\finali\v0.8.1):
    PetTypeFormatter.parse: PASS al primo tentativo, 3 test, righe e branch 100% (import aggiunti da ImportFixer).
    OwnerController.processFindForm: TEST_FAILURE, 2 test su 5 tenuti, righe 47,1%, branch 33,3%. Ora il modello usa
      PageRequest.of(0, 5) (contesto con i metodi privati); i 3 test disattivati sono errori di oracolo del modello:
      un solo proprietario dove ne servono almeno 2, id null atteso come 1, pagina 10 invece di 9 nello stub
      (UnnecessaryStubbingException). Prototipo pronto per la sessione 4:
    scripts\prove_finali.bat sessioni\sessione4.txt 7b

Sessione 4 (petclinic) con il 7B, v0.8.1 (01/12/2026, 21:18-22:33; parse e processFindForm dalla pilota v0.8.1):
    Metodi con test validi 6/10 (parse 3 test 100%, OwnerController.processCreationForm 3 100%, showOwner 2 100%,
    processFindForm 2 47,1%, loadPetWithVisit 2 50%, processNewVisitForm 1 50%); test validi 13; copertura media righe
    sui 10 metodi 44,7%. showVetList: 1 test tenuto ma sospetto (METODO_NON_ESEGUITO). NOTHING_LEFT:
    processUpdateOwnerForm, PetController.processCreationForm, PetController.processUpdateForm.
    Prima della potatura la copertura era spesso alta (100%, 70,6%, 57,9%): i test eseguono il codice, sbagliano gli oracoli.
    Errori tipici di Spring e dei mock (dai motivi della potatura):
      1. redirect con variabile: il codice restituisce letteralmente "redirect:/owners/{ownerId}", il modello si aspetta
         "redirect:/owners/1" (7 test);
      2. BindingResult simulato: rejectValue(...) sul mock non cambia hasErrors() (sempre false), il modello si aspetta
         il form di errore;
      3. entita' senza id (new Pet() senza setId) -> "Pet not found";
      4. Mockito rigido: UnnecessaryStubbingException, argomenti diversi, when() su oggetti che non sono mock.
    Riparazione quasi inutile: in 6 metodi su 8 il 7B ha restituito lo stesso codice.
    Possibile sviluppo futuro (non ora): regole specifiche per Spring nel prompt.
Prossimo: scripts\prove_finali.bat sessioni\sessione4.txt 9b (~3 h, di giorno; fa tutti e 10 i metodi),
    poi Randoop su petclinic (prove_randoop.bat da adattare alla sessione 4), poi misura dell'uso di Mockito.

Sessione 4 (petclinic) con il 9B, v0.8.1 (02/12/2026, 08:03-10:05, ~2 h):
    Metodi con test validi 5/10: showOwner 4 test 100%, parse 14 100% (recupero v0.7.0, RESCUED_NOT_NEEDED),
    loadPetWithVisit 3 100%, OwnerController.processCreationForm 2 100%, processNewVisitForm 2 25%.
    Test validi 25; copertura media righe sui 10 metodi 42,5% (7B: 6/10, 13 test, 44,7%).
    Persi: processFindForm, PetController.processCreationForm, PetController.processUpdateForm, showVetList
    (SKIPPED_CONTEXT: risposte lunghe, la riparazione non sta nel budget), processUpdateOwnerForm (COMPILE_ERROR).
    Causa (errori di javac): il 9B istanzia con new le interfacce di Spring (new BindingResult(), new RedirectAttributes(),
    new Model()) invece di usare mock(...) come il 7B, e inventa classi inesistenti (DefaultRedirectAttributes,
    pacchetto org.springframework.ui.context.support). Gli errori stanno nei campi e nel setup della classe di test,
    quindi il recupero v0.7.0 non si applica (ERRORS_OUTSIDE_TESTS in 4 casi).
    Differenza tra i modelli sui mock: il 7B usa bene Mockito e sbaglia gli oracoli; il 9B a volte non usa i mock dove
    servono e prova a istanziare le interfacce.
    Totale 40 metodi con test validi: 7B 32/40, 9B 29/40.
Prossimo: v0.8.2 (Randoop su petclinic, diff gia' mostrato) poi misura dell'uso di Mockito.

## v0.8.2 (02/12/2026): Randoop su petclinic
Cambia solo la parte di Randoop (la generazione con i modelli e' identica alla v0.8.1; i risultati dei modelli su
petclinic restano "v0.8.1").
1. RandoopRun: il classpath di Randoop include le dipendenze del progetto (mvn dependency:build-classpath, scope runtime),
   passato con un file di argomenti (java @file, randoop_classpath.args) per il limite di lunghezza della riga di comando
   di Windows. Per Lang e CLI la lista e' vuota. Lista salvata in classpath_dipendenze.txt nella cartella della prova.
2. prove_randoop.bat: secondo argomento facoltativo con le sessioni (separate da ;); senza, sessioni 1-3.
   Aggiunto -Dspring-javaformat.skip=true alle opzioni Maven.
Comandi:
    cd C:\dev\llm-unit-test-gen
    mvn -q -DskipTests package
    scripts\prove_randoop.bat 60 sessioni\sessione4.txt       (5 classi, ~10 min; risultati in runs\finali\randoop-60s)
Atteso: pochi o nessun test per i controller (OwnerRepository e' un'interfaccia, Randoop non sa crearla senza mock).

Randoop 60 s su petclinic, v0.8.2 (02/12/2026, 12:46-12:56, scripts\prove_randoop.bat 60 sessioni\sessione4.txt):
    5 classi (OwnerController 4 metodi, PetController 2, VisitController 2, VetController 1, PetTypeFormatter 1),
    10 metodi misurati; tutti i test passano (2.088 test). Copertura righe media 10,5% (7B 44,7%, 9B 42,5%);
    6 metodi a 0%: processCreationForm (Owner), processUpdateOwnerForm, loadPetWithVisit, showVetList, parse.
    Causa: i controller vogliono un repository (interfaccia) nel costruttore; Randoop passa null, il metodo si ferma
    alla prima chiamata al repository con NullPointerException, registrata come comportamento atteso. Si coprono solo
    le righe prima di quella chiamata (processFindForm 23,5%: gestione del cognome). Stesso limite visto l'11/11.
Quadro sui 40 metodi (copertura media righe):
                         7B       9B       Randoop 60 s
    Commons Lang (18)    85,0%    91,4%    67,4%
    Commons CLI (12)     37,4%    49,3%    80,7%
    petclinic (10)       44,7%    42,5%    10,5%
    Totale (40)          60,6%    66,5%    57,2%
  Randoop vince dove serve esplorare stati di oggetti autonomi (CLI); i modelli dove servono input specifici (Lang)
  e soprattutto dove ci sono dipendenze da simulare (petclinic).
Prossimo: misura dell'uso di Mockito.

## v0.8.3 (02/12/2026): analisi dell'uso di Mockito
Criterio della mail del 2/11: i test "isolano le dipendenze tramite mock dove necessario". MockitoAnalysis legge il
testo della classe di test finale di ogni prova (potatura/<classe>_con_disabled, altrimenti
recupero_compilazione/<classe>_recuperata, altrimenti il tentativo valutato) e conta, solo sui test validi:
usa-mock (@Mock, @InjectMocks, @Spy, mock(...), spy(...)), tipi simulati, test con stub (when, doReturn, doThrow,
doNothing, doAnswer, given), test con verify, stub nel @BeforeEach. Non usa il modello ne' Maven.
Comandi:
    cd C:\dev\llm-unit-test-gen
    mvn -q -DskipTests package
    scripts\analisi_mockito.bat
Risultati: runs\finali\v0.8.1\mockito.txt (petclinic) e runs\finali\mockito_lang_cli.txt (conteggio veloce su Lang
e CLI: tutte le prove finali con test validi, un metodo rifatto in versioni diverse puo' contare due volte).

Analisi Mockito (02/12/2026, scripts\analisi_mockito.bat; runs\finali\v0.8.1\mockito.txt e runs\finali\mockito_lang_cli.txt):
    Petclinic: metodi con test validi che usano i mock 7B 6/6, 9B 5/5; test con stub 7B 12/13 (92%), 9B 11/25 (44%,
    sottostimato: in parse lo stub e' nel @BeforeEach); test con verify 7B 5/13 (38%), 9B 1/25 (4%). Tipi simulati:
    OwnerRepository, PetTypeRepository, BindingResult, Model, RedirectAttributes. Il 7B scrive test di interazione,
    il 9B controlla soprattutto il valore restituito.
    Lang: nessun mock (0 prove su 37): corretto, metodi statici senza dipendenze.
    CLI: mock in 7 prove su 16, dove hanno senso (Appendable per TextHelpAppendable, Options e CommandLine per
    DefaultParser); un caso discutibile (9B simula Option e OptionGroup, oggetti di dati). Conteggio su tutte le prove
    finali con test validi: un metodo rifatto in due versioni puo' contare due volte.
    Conclusione: Mockito usato "dove necessario"; i modelli sanno quando e cosa simulare, a volte sbagliano come si
    comportano i mock (vedi analisi del 7B su petclinic).
PARTE SPERIMENTALE COMPLETA: 3 progetti, 40 metodi, 7B e 9B, Randoop 60 s (e 300 s su Lang e CLI), analisi Mockito.

## Pulizia passo 3 (06/12/2026): classe JavaText e verifica dei prompt
Cosa cambia: nuova classe JavaText con le funzioni comuni per leggere il codice Java come testo (commenti,
stringhe, graffe), prima copiate in JavaOutline, Pruner e MockitoAnalysis. Corretto il bug della regex che
vedeva "//" anche dentro le stringhe (es. "http://x") e cancellava il resto della riga. Test: da 38 a 42.

### Passo A - salvare i prompt "prima" (cmd, con il codice ancora vecchio)
    cd C:\dev\llm-unit-test-gen
    mvn -q package
    for %s in (sessioni\sessione1.txt sessioni\sessione2.txt sessioni\sessione3.txt sessioni\sessione4.txt) do @for /f "usebackq eol=# tokens=1-3 delims=|" %a in ("%s") do @java -jar target\llm-unit-test-gen.jar --dry-run --prompt v4 --num-ctx 7168 --num-predict 3072 --project "%a" --source %b --method %c --out C:\dev\_verifica\prima\%~nxa
--dry-run costruisce solo il prompt (niente modello, niente Maven). Deve stampare 40 metodi.

### Passo B - applicare la modifica salvata in un file .diff (cmd)
    git apply --check C:\dev\_verifica\v084_passo3.diff
    git apply C:\dev\_verifica\v084_passo3.diff
    git status
    mvn -q package
--check controlla soltanto, non tocca nulla. git status: 10 file modificati e 2 nuovi.
mvn -q package senza output = compila e i 42 test passano.

### Passo C - salvare i prompt "dopo" (cmd)
Stesso comando del passo A, con dopo al posto di prima alla fine.

### Passo D - confrontare (PowerShell)
    $f = { param($d) Get-ChildItem $d -Recurse -Filter prompt.txt | ForEach-Object { "{0}\{1} {2}" -f $_.Directory.Parent.Name, ($_.Directory.Name -replace '^\d{4}-\d{6}_',''), (Get-FileHash $_.FullName).Hash } | Sort-Object }
    Compare-Object (& $f C:\dev\_verifica\prima) (& $f C:\dev\_verifica\dopo); (& $f C:\dev\_verifica\dopo).Count
Risultato giusto: solo il numero 40 (prompt identici). Righe con => o <= = un prompt e' cambiato.
Risultato del 06/12/2026: 40, prompt identici.

### Passo E - commit (cmd)
    git add -A
    git status
    git commit -m "Pulizia passo 3: classe JavaText comune, corretto // dentro le stringhe, 42 test; prompt dei 40 metodi invariati"
    git push

Da rifare (passi A, C, D) dopo ogni modifica che tocca la lettura del codice o i prompt.

## Pulizia passo 4 (06/12/2026): classi Processes e FileUtils
Processes: un solo metodo per lanciare programmi esterni (Maven, git, Randoop), prima copiato in MavenRunner,
EnvInfo e RandoopRun. FileUtils: deleteTree (spostato da GenerationRun) e cleanReports (pulizia dei report prima
di una misura). Nessun test nuovo (restano 42): la verifica e' la prova vera qui sotto.
Verifiche: mvn -q package senza output; prompt dei 40 metodi identici (passi C e D della sezione precedente,
dopo aver cancellato la cartella dopo con  rmdir /s /q C:\dev\_verifica\dopo); prova vera con lo stesso risultato
della prova del 1/12 (PASS al 1o tentativo, 3 test su 3, righe e branch del metodo 100%):
    java -jar target\llm-unit-test-gen.jar --project C:\dev\progetti-input\spring-petclinic --source src/main/java/org/springframework/samples/petclinic/owner/PetTypeFormatter.java --method parse --model qwen2.5-coder:7b --prompt v4 --num-ctx 7168 --num-predict 3072 --out C:\dev\_verifica\prova_passo4 --mvn "mvn -Drat.skip=true -Dcheckstyle.skip=true -Danimal.sniffer.skip=true -P-jacoco -Dmaven.compiler.testRelease=17 -Dspring-javaformat.skip=true"
Controlli in piu' (sera del 06/12), per eseguire ogni parte modificata almeno una volta:
A) potatura con test che falliscono (7B, OwnerController.processFindForm), stesso risultato del 1/12:
   TEST_FAILURE in 3 tentativi, 5 test, 2 passano, 3 disattivati con @Disabled, dopo righe 47,1% e branch 33,3%
    java -jar target\llm-unit-test-gen.jar --project C:\dev\progetti-input\spring-petclinic --source src/main/java/org/springframework/samples/petclinic/owner/OwnerController.java --method processFindForm --model qwen2.5-coder:7b --prompt v4 --num-ctx 7168 --num-predict 3072 --out C:\dev\_verifica\prova_passo4 --mvn "mvn -Drat.skip=true -Dcheckstyle.skip=true -Danimal.sniffer.skip=true -P-jacoco -Dmaven.compiler.testRelease=17 -Dspring-javaformat.skip=true"
B) rivalutazione senza modello delle prove di petclinic: 5 prove rivalutate, esiti identici agli originali
    java -jar target\llm-unit-test-gen.jar --rivaluta runs\finali\v0.8.1 --progetti C:\dev\progetti-input --out C:\dev\_verifica\rivaluta_passo4 --mvn "(stesse opzioni di A)"
C) Randoop su una classe (file di sessione con la sola riga di PetTypeFormatter): PASS, copertura di parse 0%
   come il 2/12; i test generati cambiano (196 il 2/12, 551 oggi) perche' Randoop lavora a tempo e dipende dalla
   velocita' del PC (oggi a batteria): il numero di test di Randoop non si confronta tra una prova e l'altra.
    java -jar target\llm-unit-test-gen.jar --randoop C:\tools\randoop-4.3.4\randoop-all-4.3.4.jar --sessioni C:\dev\_verifica\sessione_passo4.txt --tempo 60 --seed 42 --out C:\dev\_verifica\randoop_passo4 --mvn "(stesse opzioni di A)"
Commit:
    git add -A
    git commit -m "Pulizia passo 4: classi Processes e FileUtils comuni, comportamento invariato"
    git push

## Pulizia passo 5 (10/12/2026): a capo dei prompt e .gitattributes
Problema: in una copia nuova del repository su Windows (clone o worktree, con core.autocrlf=true) Git scrive i
modelli dei prompt (src/main/resources/prompts/*.txt) con a capo CRLF. Il prompt inviato al modello contiene
allora un CR a fine riga (29 in piu' per generate_v4.txt): il contenuto e' lo stesso, ma per il modello il testo
e' diverso e le prove non sono piu' confrontabili con quelle gia' fatte (fatte tutte con prompt in LF).
Come si vede: il confronto dei passi C e D dava 40 righe diverse; senza i CR i prompt coincidevano.
Soluzione: file .gitattributes con  src/main/resources/prompts/*.txt text eol=lf  (i prompt restano LF in ogni
copia). Il contenuto dei prompt nel repository non cambia: erano gia' salvati in LF.
Controllo:
    git ls-files --eol src/main/resources/prompts
Ogni riga deve avere w/lf e attr/text eol=lf.

## Pulizia passo 5 (10/12/2026): divisione di GenerationRun
GenerationRun (676 righe) diviso in classi con un solo compito; codice spostato senza cambiarlo:
RepairLoop (ciclo generazione e riparazione), Evaluation (copertura, potatura, test sospetti), CompileRescue
(recupero dei test che compilano), Reevaluation (--rivaluta), DryRun (--dry-run), RunNames (nomi delle cartelle e
intestazione di riepilogo.txt, usati anche da RandoopRun). GenerationRun (120 righe) resta la prova su un metodo.
Test: restano 42 (spostati in RepairLoopTest, EvaluationTest, RunNamesTest).
Verifiche, tutte con lo stesso risultato di prima:
- mvn -q clean package senza output (clean: altrimenti restano in target i report del vecchio GenerationRunTest);
- passi C e D (40 prompt identici); prove con il 7B su parse e processFindForm (stessi comandi del passo 4, con
  --out C:\dev\_verifica\prova_passo5_finale): prompt, risposte, test e result.json identici a quelli del 6/12;
- controlli B e C del passo 4; per il controllo B le prove vanno lette dal checkout principale
  (--rivaluta C:\dev\llm-unit-test-gen\runs\finali\v0.8.1), vedi sotto;
- controllo D (nuovo): recupero con Maven e potatura senza modello, su una prova in cui il recupero riesce
  (commons-cli, Util.stripLeadingAndTrailingQuotes, 7B). Copia della prova, una volta sola:
    robocopy C:\dev\llm-unit-test-gen\runs\finali\v0.6.2\commons-cli\Util\1120-211512_v062_q25c-7b_v4_stripLeadingAndTrailingQuotes C:\dev\_verifica\recupero_input\commons-cli\Util\1120-211512_v062_q25c-7b_v4_stripLeadingAndTrailingQuotes /e
  Rivalutazione prima della modifica (--out recupero_prima) e dopo (--out recupero_dopo):
    java -jar target\llm-unit-test-gen.jar --rivaluta C:\dev\_verifica\recupero_input --progetti C:\dev\progetti-input --out C:\dev\_verifica\recupero_prima --mvn "mvn -Drat.skip=true -Dcheckstyle.skip=true -Danimal.sniffer.skip=true -P-jacoco -Dmaven.compiler.testRelease=17"
  Risultato atteso: RESCUED al 1o giro, RESCUED_PRUNED_PASS, 15 test tenuti, righe 83,3%, branch 70,0%.
  Confronto (PowerShell; result.json senza le righe con i secondi, senza log di Maven e report JaCoCo):
    $g = { param($d) Get-ChildItem $d -Recurse -File | Where-Object { $_.Name -notlike '*maven*' -and $_.Extension -ne '.xml' -and $_.Name -ne 'riepilogo.txt' } | ForEach-Object { if ($_.Name -eq 'result.json') { $t = (Get-Content $_.FullName | Where-Object { $_ -notmatch 'Seconds' }) -join "`n"; $h = [BitConverter]::ToString([Security.Cryptography.SHA256]::Create().ComputeHash([Text.Encoding]::UTF8.GetBytes($t))) } else { $h = (Get-FileHash $_.FullName).Hash }; "{0} {1}" -f $_.FullName.Substring($d.Length), $h } }
    Compare-Object (& $g C:\dev\_verifica\recupero_prima) (& $g C:\dev\_verifica\recupero_dopo); (& $g C:\dev\_verifica\recupero_dopo).Count
  Risultato giusto: solo il numero 5. Non verificate da nessuna prova: le righe del recupero per il 2o e 3o giro
  e per l'esito BUILD_ (nessuna prova salvata ha un recupero con piu' di un giro).
Da decidere: i file di runs\ in una copia nuova del repository (clone o worktree) hanno a capo CRLF, e
--rivaluta produce classi recuperate con i CR (esiti e metriche uguali nelle 5 prove di petclinic). Si
potrebbe aggiungere runs/ al .gitattributes; finche' non si decide, le prove si rivalutano dal checkout principale.
Commit:
    git add -A
    git status
    git commit -m "Pulizia passo 5c-5f: classi Evaluation, CompileRescue, Reevaluation e RepairLoop; GenerationRun da 676 a 120 righe, comportamento invariato"

## Pulizia passo 6 (12-13/12/2026): opzioni a riga di comando e script
- --help stampa anche le opzioni di Randoop e dell'analisi di Mockito.
- Le opzioni sconosciute sono rifiutate ("Opzione sconosciuta: --num-cxt", codice di uscita 2): prima un errore
  di battitura passava inosservato e la prova partiva con il valore di default.
- Opzioni in inglese: --reevaluate (era --rivaluta), --inputs (--progetti), --sessions (--sessioni),
  --time-limit (--tempo), --mockito-analysis (--analisi-mockito). I nomi vecchi restano accettati: i comandi
  scritti nelle sezioni precedenti di questo file funzionano ancora.
- Script: prove_finali.bat con VER=v083 e risultati in runs\finali\v0.8.3 (con VER=v081 e il jar 0.8.3 la
  ripresa non trovava le prove gia' fatte); rivaluta.bat con risultati in runs\finali\v0.8.3-rivalutate e
  -Dspring-javaformat.skip=true; prove_randoop.bat e analisi_mockito.bat con i nomi nuovi.
- RandoopRun tiene il nome completo della classe per le cartelle: in commons-cli ci sono due Util (cli e
  cli.help) e con il nome semplice la seconda verrebbe saltata come gia' fatta.
Test: 45 (ConfigTest: comando valido, opzione sconosciuta, nomi vecchi).
Verifiche, tutte con lo stesso risultato di prima:
- mvn -q clean package senza output; passi C e D (40 prompt identici);
- analisi di Mockito con --analisi-mockito e con --mockito-analysis, uscita in C:\dev\_verifica: file identici
  a runs\finali\v0.8.1\mockito.txt e runs\finali\mockito_lang_cli.txt (analisi_mockito.bat scrive in runs\,
  per la verifica si lanciano i suoi due comandi con un altro --out);
- prove con il 7B su parse e processFindForm (comandi del passo 4, --out C:\dev\_verifica\prova_passo6):
  file identici a quelli del passo 5;
- controllo C con i nomi nuovi:
    java -jar target\llm-unit-test-gen.jar --randoop C:\tools\randoop-4.3.4\randoop-all-4.3.4.jar --sessions C:\dev\_verifica\sessione_passo4.txt --time-limit 60 --seed 42 --out C:\dev\_verifica\randoop_passo6 --mvn "(stesse opzioni del passo 4)"
  PASS, parse 0% (il numero di test di Randoop cambia a ogni prova).
Commit:
    git add -A
    git status
    git commit -m "Pulizia passo 6: opzioni in inglese con i nomi vecchi accettati, opzioni sconosciute rifiutate, script coerenti con la v0.8.3"
