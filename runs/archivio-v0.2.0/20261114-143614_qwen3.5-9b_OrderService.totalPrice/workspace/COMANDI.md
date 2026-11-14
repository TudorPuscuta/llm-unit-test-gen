# Comandi usati negli esperimenti

## Ollama (cartella C:\dev\ollama-eval)
Modello con parametri fissi: prompts\Modelfile
    FROM qwen2.5-coder:3b
    PARAMETER temperature 0
    PARAMETER seed 42
    PARAMETER num_ctx 4096

Creazione (una volta sola):
    ollama create qwen-test-v1 -f prompts\Modelfile

Lancio da file (ogni prompt, processo pulito):
    ollama run qwen-test-v1 < prompts\v1.txt > prompts\out_v1_run3.txt

Utili:
    ollama list      modelli disponibili
    ollama ps        modello caricato in memoria
    ollama stop qwen2.5-coder:3b    scarica il modello

## Maven (cartella del progetto)
    mvn clean test
Report di copertura: target\site\jacoco\index.html

## Randoop (cartella C:\dev\randoop-test)
    run-randoop2.bat
(con classlist2.txt, 20 secondi, output in out\)

## Per recuperare i comandi che hai già scritto nella finestra del Prompt dei comandi aperta ora, puoi usare:
doskey /history > C:\dev\ollama-eval\storia_comandi.txt


mvn clean test > results\v6_run1_maven.txt 2>&1

-Dmaven.test.failure.ignore=true

echo %time% & ollama run qwen-test-7b < prompts\v1.txt > NUL & echo %time%


ollama run qwen35-test-9b --think=false --verbose < prompts\v1.txt > prompts\out_q35_9b_v1.txt