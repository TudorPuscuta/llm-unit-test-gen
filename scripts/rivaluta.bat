@echo off
rem v0.7.0: rivaluta le prove gia' fatte che non compilavano, togliendo i test che non compilano (recupero).
rem Non chiama il modello: riprende codice e output di Maven dell'ultimo tentativo con COMPILE_ERROR.
rem Uso, dalla cartella C:\dev\llm-unit-test-gen (dopo mvn -q -DskipTests package):
rem   scripts\rivaluta.bat <cartella delle prove>     es. scripts\rivaluta.bat runs\finali\v0.6.3
rem Risultati: runs\finali\v0.7.0-rivalutate\<progetto>\<classe>\<prova>_v070r_..., riepilogo.txt nella stessa cartella
rem   (stesse colonne degli script delle prove; esito, tentativi e durata sono quelli della prova originale).
rem Le prove gia' rivalutate si saltano: rilanciando si riparte da dove ci si era fermati.
rem --mvn: stesse opzioni di prove_finali.bat (vedi le spiegazioni li').

set JAR=target\llm-unit-test-gen.jar
set OUT=C:\dev\llm-unit-test-gen\runs\finali\v0.7.0-rivalutate
if "%~1"=="" (
  echo Uso: scripts\rivaluta.bat ^<cartella delle prove^>
  exit /b 1
)
if not exist "%~1" (
  echo Cartella non trovata: %~1
  exit /b 1
)
if not exist "%JAR%" (
  echo Manca %JAR%: lancia prima  mvn -q -DskipTests package  dalla cartella del prototipo.
  exit /b 1
)
java -jar %JAR% --rivaluta "%~1" --progetti C:\dev\progetti-input --out "%OUT%" --mvn "mvn -Drat.skip=true -Dcheckstyle.skip=true -Danimal.sniffer.skip=true -P-jacoco -Dmaven.compiler.testRelease=17"
