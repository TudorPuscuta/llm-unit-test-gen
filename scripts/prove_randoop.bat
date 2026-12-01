@echo off
rem v0.8.0: confronto con Randoop sugli stessi 30 metodi delle prove dei modelli (sessioni 1-3).
rem Randoop lavora per classe: 16 classi, ognuna con tempo di generazione fisso e seme 42; poi JaCoCo misura
rem la copertura dei 30 metodi come per i modelli (stesse opzioni Maven di prove_finali.bat).
rem Uso, dalla cartella C:\dev\llm-unit-test-gen (dopo mvn -q -DskipTests package):
rem   scripts\prove_randoop.bat          tempo 60 s a classe
rem   scripts\prove_randoop.bat 300      tempo 300 s a classe (secondo giro, se lo decidiamo)
rem Risultati: runs\finali\randoop-<tempo>s\<progetto>\<classe>\..., riepilogo.txt nella stessa cartella.
rem Le classi gia' fatte si saltano: rilanciando si riparte da dove ci si era fermati.

set JAR=target\llm-unit-test-gen.jar
set RANDOOP=C:\tools\randoop-4.3.4\randoop-all-4.3.4.jar
set TEMPO=60
if not "%~1"=="" set TEMPO=%~1
set OUT=C:\dev\llm-unit-test-gen\runs\finali\randoop-%TEMPO%s
if not exist "%JAR%" (
  echo Manca %JAR%: lancia prima  mvn -q -DskipTests package  dalla cartella del prototipo.
  exit /b 1
)
if not exist "%RANDOOP%" (
  echo Non trovo Randoop in %RANDOOP%
  exit /b 1
)
java -jar %JAR% --randoop "%RANDOOP%" --sessioni "sessioni\sessione1.txt;sessioni\sessione2.txt;sessioni\sessione3.txt" --tempo %TEMPO% --seed 42 --out "%OUT%" --mvn "mvn -Drat.skip=true -Dcheckstyle.skip=true -Danimal.sniffer.skip=true -P-jacoco -Dmaven.compiler.testRelease=17"
