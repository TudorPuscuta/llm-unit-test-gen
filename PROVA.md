# Prima prova (smoke test)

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
