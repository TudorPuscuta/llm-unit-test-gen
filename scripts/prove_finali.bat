@echo off
setlocal EnableDelayedExpansion
rem Prove finali con il prototipo v0.8.3: metodi di progetti open source, prompt v4, modelli 7B e 9B.
rem Le prove finali della relazione sono state fatte con la v0.8.1 (runs\finali\v0.8.1, script con VER=v081).
rem I test che falliscono restano nella classe disattivati con @Disabled e il motivo (indicazione del professore).
rem v0.7.0: se nessun tentativo compila, si tolgono i test che non compilano e si valuta il resto (potatura RESCUED_...).
rem Uso, dalla cartella C:\dev\llm-unit-test-gen:
rem   scripts\prove_finali.bat <file della sessione> [gruppo]
rem     gruppo: tutto (default), 7b o 9b
rem   es.  scripts\prove_finali.bat sessioni\sessione1.txt
rem File della sessione: una riga per metodo,  progetto|percorso della classe nel progetto|metodo
rem   es.  C:\dev\progetti-input\commons-text|src/main/java/org/apache/commons/text/WordUtils.java|capitalize
rem   le righe che iniziano con # sono commenti. Circa 10 metodi per sessione (20 prove, 3-3,5 ore).
rem Ordine: prima tutti i metodi con il 7B, poi tutti con il 9B (un solo caricamento per modello).
rem Risultati: runs\finali\v0.8.3\<progetto>\<classe>\<cartella della prova>  (la classe nel percorso evita
rem   confusioni tra metodi con lo stesso nome in classi diverse); riepilogo.txt e log_prove.txt in runs\finali\v0.8.3.
rem VER deve essere la versione del jar (java -jar target\llm-unit-test-gen.jar --help): serve per saltare le prove
rem   gia' fatte e per trovare la cartella della prova da scrivere nel riepilogo.
rem Ripresa: le prove con result.json vengono saltate; rilanciando lo stesso comando si riparte da dove ci si era fermati.
rem Interrompere: Ctrl+C, poi S. La prova in corso verra' rifatta al prossimo lancio.

set JAR=target\llm-unit-test-gen.jar
set VER=v083
set P=v4
set OUT=C:\dev\llm-unit-test-gen\runs\finali\v0.8.3
set LOG=%OUT%\log_prove.txt
set RIEP=%OUT%\riepilogo.txt
rem --mvn: salta i controlli Apache (licenze RAT, checkstyle, animal-sniffer) che bloccano la build sui file generati.
rem   Non toccano compilazione, test e JaCoCo; sui progetti senza questi plugin vengono ignorati (prova pilota 18/11).
rem   -P-jacoco spegne il JaCoCo del pom padre Apache (versione diversa: doppio agente, la JVM dei test non parte);
rem   resta solo il JaCoCo 0.8.16 aggiunto dal programma, uguale per tutti i progetti. Si usa il meno e non il punto esclamativo (espansione ritardata).
rem   testRelease=17 (v0.6.2): solo i test si compilano in Java 17 (es. Map.of), il codice del progetto resta Java 8.
rem -Dspring-javaformat.skip=true (01/12): spring-petclinic controlla la formattazione e rifiuterebbe i test generati;
rem   per Lang e CLI non cambia nulla (non hanno quel plugin).
set COMMON=--num-ctx 7168 --num-predict 3072 --mvn "mvn -Drat.skip=true -Dcheckstyle.skip=true -Danimal.sniffer.skip=true -P-jacoco -Dmaven.compiler.testRelease=17 -Dspring-javaformat.skip=true"

set SESS=%~1
if "%SESS%"=="" (
  echo Uso: scripts\prove_finali.bat ^<file della sessione^> [tutto^|7b^|9b]
  exit /b 1
)
if not exist "%SESS%" (
  echo File della sessione non trovato: %SESS%
  exit /b 1
)
set SNAME=%~n1
set GROUP=%~2
if "%GROUP%"=="" set GROUP=tutto
if /i not "%GROUP%"=="tutto" if /i not "%GROUP%"=="7b" if /i not "%GROUP%"=="9b" (
  echo Gruppo sconosciuto: %GROUP%  ^(usa tutto, 7b o 9b^)
  exit /b 1
)
if not exist "%JAR%" (
  echo Manca %JAR%: lancia prima  mvn -q -DskipTests package  dalla cartella del prototipo.
  exit /b 1
)
rem controllo iniziale: se Ollama non risponde lo avvio io in un'altra finestra e aspetto fino a 30 secondi
ollama list >nul 2>&1
if not errorlevel 1 goto ollama_ok
echo Ollama non risponde: lo avvio ^(finestra "Ollama", da lasciare aperta^) ...
start "Ollama" /min ollama serve
for /l %%i in (1,1,15) do (
  ping -n 3 127.0.0.1 >nul
  ollama list >nul 2>&1 && goto ollama_ok
)
echo Ollama non e' partito: avvia l'app Ollama dal menu Start e rilancia lo stesso comando.
exit /b 1
:ollama_ok
if not exist "%OUT%" mkdir "%OUT%"
if not exist "%RIEP%" echo inizio  sessione  versione  modello  prompt  progetto  classe  metodo  esito  tentativi  durata  test-generati  test-che-passano  potatura  test-tenuti  righe-metodo  branch-metodo  test-validi  sospetti  cartella>"%RIEP%"
echo [%date% %time:~0,8%] Sessione %SNAME% ^(%SESS%^), gruppo %GROUP%, prompt %P%, programma %VER%

if /i "%GROUP%"=="9b" goto g9b

:g7b
set MODEL=qwen2.5-coder:7b
set SHORT=q25c-7b
set EXTRA=
call :checkmodel
if errorlevel 1 goto next_7b
for /f "usebackq eol=# tokens=1-3 delims=|" %%a in ("%SESS%") do call :run "%%a" "%%b" "%%c"
ollama stop %MODEL%
:next_7b
if /i "%GROUP%"=="7b" goto fine

:g9b
set MODEL=qwen3.5:9b
set SHORT=q35-9b
set EXTRA=--think false
call :checkmodel
if errorlevel 1 goto next_9b
for /f "usebackq eol=# tokens=1-3 delims=|" %%a in ("%SESS%") do call :run "%%a" "%%b" "%%c"
ollama stop %MODEL%
:next_9b

:fine
echo.
echo [%date% %time:~0,8%] Sessione %SNAME% finita. Riepilogo in %RIEP%, output completo in %LOG%
exit /b 0

rem ---- il modello deve essere installato in Ollama, altrimenti si salta il gruppo ----
:checkmodel
ollama list | findstr /b /c:"%MODEL% " >nul
if errorlevel 1 (
  echo [%date% %time:~0,8%] modello %MODEL% non trovato in Ollama ^(ollama list^): salto il gruppo
  exit /b 1
)
exit /b 0

rem ---- una prova: %1 = cartella del progetto, %2 = percorso della classe nel progetto, %3 = metodo ----
:run
set PROJ=%~1
set SRCF=%~2
set METH=%~3
rem per il controllo del file servono le barre di Windows
set SRCW=%SRCF:/=\%
for %%X in ("%PROJ%") do set PNAME=%%~nxX
for %%X in ("%SRCF%") do set CLS=%%~nX
set DIR=%OUT%\%PNAME%\%CLS%
set START=%date% %time:~0,8%
if not exist "%PROJ%\%SRCW%" (
  echo [!START!] file non trovato, salto: %PROJ%\%SRCW%
  >>"%RIEP%" echo !START!  %SNAME%  %VER%  %SHORT%  %P%  %PNAME%  %CLS%  %METH%  file-non-trovato
  exit /b 0
)
set DONE=
for /d %%D in ("%DIR%\*_%VER%_%SHORT%_%P%_%METH%") do if exist "%%D\result.json" set DONE=%%~nxD
if defined DONE (
  echo [!START!] gia' fatta, salto: %SHORT% %CLS%.%METH%  [!DONE!]
  exit /b 0
)
if not exist "%DIR%" mkdir "%DIR%"
echo.
echo [!START!] %VER%  %MODEL%  prompt %P%  %PNAME%  %CLS%.%METH%
java -jar %JAR% %COMMON% --project "%PROJ%" --out "%DIR%" --source %SRCF% --method %METH% --model %MODEL% --prompt %P% %EXTRA% > "%OUT%\_ultima_prova.txt" 2>&1
echo ===== [!START!] %SNAME%  %VER%  %MODEL%  prompt %P%  %PNAME%  %CLS%.%METH% =====>> "%LOG%"
type "%OUT%\_ultima_prova.txt" >> "%LOG%"
set LAST=
for /f "delims=" %%D in ('dir /b /ad /o:d "%DIR%\*_%VER%_%SHORT%_%P%_%METH%" 2^>nul') do set LAST=%%D
rem la riga RIEPILOGO|... la scrive il prototipo alla fine: esito|tentativi|secondi|generati|passano|potatura|tenuti|righe|branch|validi|sospetti
set R=
for /f "tokens=2-12 delims=|" %%a in ('findstr /b /c:"RIEPILOGO|" "%OUT%\_ultima_prova.txt"') do set R=%%a  %%b  %%c s  %%d  %%e  %%f  %%g  %%h  %%i  %%j  %%k
if not defined R set R=nessun-riepilogo-vedi-log
echo     !R!  [!LAST!]
>>"%RIEP%" echo !START!  %SNAME%  %VER%  %SHORT%  %P%  %PNAME%  %CLS%  %METH%  !R!  !LAST!
exit /b 0
