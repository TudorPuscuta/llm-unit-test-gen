@echo off
rem v0.8.3: analisi dell'uso di Mockito nei test validi gia' generati (non usa il modello ne' Maven, pochi secondi).
rem Conta per ogni prova: se la classe usa i mock, quali tipi simula, quanti test hanno stub (when/doReturn/...) e verify.
rem Uso, dalla cartella C:\dev\llm-unit-test-gen (dopo mvn -q -DskipTests package):
rem   scripts\analisi_mockito.bat
rem Risultati:
rem   runs\finali\v0.8.1\mockito.txt          petclinic (dove Mockito serve)
rem   runs\finali\mockito_lang_cli.txt         conteggio veloce su Lang e CLI (tutte le prove finali con test validi;
rem                                            puo' contare due volte un metodo rifatto in versioni diverse)

set JAR=target\llm-unit-test-gen.jar
set F=C:\dev\llm-unit-test-gen\runs\finali
if not exist "%JAR%" (
  echo Manca %JAR%: lancia prima  mvn -q -DskipTests package  dalla cartella del prototipo.
  exit /b 1
)
java -jar %JAR% --mockito-analysis "%F%\v0.8.1" --out "%F%\v0.8.1\mockito.txt"
java -jar %JAR% --mockito-analysis "%F%\v0.6.2;%F%\v0.6.3;%F%\v0.7.0;%F%\v0.7.0-rivalutate" --out "%F%\mockito_lang_cli.txt"
