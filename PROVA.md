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
  attemptN_*.java        il test estratto
  attemptN_maven.txt     output completo di Maven
  FINAL_*.java           solo se un tentativo passa
  workspace\             copia del progetto (l'originale non viene toccato)
