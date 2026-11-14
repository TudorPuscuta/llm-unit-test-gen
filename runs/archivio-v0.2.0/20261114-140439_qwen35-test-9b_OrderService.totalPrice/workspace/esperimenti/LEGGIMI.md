# Esperimenti con Ollama su `OrderService.totalPrice`

Prove del 12-13 novembre 2026, un solo metodo (`OrderService.totalPrice`), **un solo lancio per prova**.
Ogni cartella contiene prompt, Modelfile, output del modello e, dove c'è, il codice del test e l'output di Maven.
I numeri completi, con note e limiti, sono nel foglio **Diario** del registro delle ore.

## Condizioni comuni
- Ollama su Windows, solo CPU (nessuna GPU), PC con 16 GB di RAM.
- Parametri dei Modelfile: `temperature 0`, `seed 42`, `num_ctx 4096`; nessun `TEMPLATE` modificato.
- Lancio: `ollama run <modello> < prompts\<prompt>.txt > prompts\out_<...>.txt`
- Test: JUnit 5 + Mockito, JaCoCo 0.8.16, Maven (Surefire 3.5.5); esito letto dalle righe "Tests run/Failures".
- Con temperatura 0 e seed fisso, due lanci identici danno lo stesso testo: ripetere non misura la variabilità.

## Modelli (verificati con `ollama show`)
| Modello | Tag Ollama | Quantizzazione | Note |
|---|---|---|---|
| Qwen2.5-Coder 3B | `qwen2.5-coder:3b` | Q4_K_M | 3,1B parametri; licenza Qwen RESEARCH (solo non commerciale); messaggio di sistema predefinito |
| Qwen2.5-Coder 7B | `qwen2.5-coder:7b` | Q4_K_M | 7,6B parametri; Apache 2.0; messaggio di sistema predefinito |
| Granite Code 3B instruct | `granite-code:3b-instruct-128k-q4_K_M` | Q4_K_M | 3,5B parametri; Apache 2.0; nessun messaggio di sistema |

## Prove

| Cartella | Modello | Prompt | Risultato |
|---|---|---|---|
| `3b_v1` | Qwen 3B | v1 | Tentativi 1-4: compila; tentativo 2 passa 3/3 (`run2.java.txt`), tentativi 3 e 4 falliscono 1 test, 1000 invece di 800 (`run3.java.txt`, `out_run3.txt`, `out_run4.txt`). Con v1 pulito (senza `"""`): 3/3 (`v1_clean.java.txt`) |
| `3b_v2fix` | Qwen 3B | v2_fix (correzione a mano) | il modello restituisce lo stesso codice (nessun cambiamento) |
| `3b_v3fix` | Qwen 3B | v3_fix (correzione a mano) | il modello inventa classi |
| `3b_v4` | Qwen 3B | v4 (regole generiche) | 0/5; 2/5 dopo rimozione manuale di `openMocks` (solo diagnostica) |
| `3b_v6` | Qwen 3B | v6 (regola generica sui casi limite) | 1/7 |
| `7b_v1` | Qwen 7B | v1 | 3/3; copertura 55/55 istruzioni, 4/4 branch, 12/12 linee |
| `7b_v4` | Qwen 7B | v4 | 5/5; stessa copertura. Rilancio del 13/11 con il codice originale (dopo i mutanti): 5/5, output in `7b_v4_baseline_maven.txt` (prova di funzionamento di riferimento per il prototipo) |
| `7b_v6` | Qwen 7B | v6 | 5/5; stessa copertura |
| `granite3b_v1` | Granite 3B | v1 | **non compila** (3 errori `cannot find symbol: method when`, manca `import static org.mockito.Mockito.when;`). Diagnostica con l'import aggiunto a mano: 2/3 (`expected: <300> but was: <400>`) |

## Velocità di generazione (prompt v1, una esecuzione per modello)
| Modello | Token generati | Token/s |
|---|---|---|
| Qwen 3B | 330 | 13,71 |
| Granite 3B | 434 | 8,52-8,87 (due esecuzioni, non a caldo) |
| Qwen 7B | 365 | 6,48 |

I token non sono confrontabili tra famiglie (tokenizer diversi).

## Controllo con mutanti (test del 7B con prompt v4)
4 mutanti di `OrderService.totalPrice` (`-=`, `+` al posto di `*`, `return 0L` al posto del `throw`, totale iniziale 1): tutti e 4 uccisi.
Gli output di Maven dei mutanti non sono salvati in questa cartella: i risultati sono nel Diario.

## Da fare / mancante
- Output di Maven per il 3B (v1, v4, v6), per Granite e per i mutanti: non salvati (i numeri sono nel Diario; i lanci sono riproducibili).
- `jacoco.csv` dei singoli lanci: non salvati (la cartella `target\site\jacoco` tiene solo l'ultimo).
- Il codice generato con v4 sul 3B non è in un file a parte: sta dentro `3b_v4\out_v4_run1.txt`. Idem per il codice del v6 (`3b_v6\out_v6_run1.txt`).
- In `generated\` (originali, non toccati) `before_v4.java.txt`, `v4_original.java.txt` e `test_v1.txt` risultano **identici** a `v1_clean.java.txt` (verificato con `fc`): sono copie di sicurezza del test v1 pulito, non codice nuovo.
- `run2.java.txt` e `run3.java.txt` sono assegnati ai tentativi 2 e 3 della serie con v1 per data, ora di modifica e dimensione (run3 = 1517 byte contro i 1518 di `out_run3.txt`): ipotesi non confermata aprendo i file.
- Da ora salvare ogni output di Maven in `results\` (per esempio `mvn clean test > results\<prova>_maven.txt`).
