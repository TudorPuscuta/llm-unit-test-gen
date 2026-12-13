@echo off
setlocal EnableDelayedExpansion
rem Script storico della v0.5.0: con il jar attuale le cartelle si chiamano _v083_ e la ripresa non le riconosce.
rem Prove di sviluppo con il prototipo v0.5.0 (17/11/2026): 5 metodi di biblioteca-dev, 3 modelli, potatura e JaCoCo,
rem   valutazione del miglior tentativo, limite di generazione 3072 token (num_ctx 7168: il budget del prompt resta 4032).
rem Uso, dalla cartella C:\dev\llm-unit-test-gen:
rem   scripts\prove_sviluppo.bat <gruppo> <prompt>
rem     gruppo: tutto, 7b, 8b o 9b      prompt: v3 o v4 (default v4)
rem   es.  scripts\prove_sviluppo.bat tutto v3      (le 15 prove con il prompt v3, circa 3 ore)
rem        scripts\prove_sviluppo.bat tutto v4      (le 15 prove con il prompt v4)
rem Le cartelle delle prove si chiamano <data-ora>_v050_<modello>_<prompt>_<metodo>: versione del programma e del prompt sono nel nome.
rem Versioni precedenti (dal 18/11 tutte in runs\sviluppo\): runs\archivio-v0.2.1 (15/11, senza potatura), runs\archivio-v0.3.0 (16/11, potatura, prompt v3),
rem   runs\archivio-v0.4.0 (16-17/11, prompt v3 e v4, limite 2048 token).
rem Ripresa: le prove che hanno gia' un result.json nella cartella vengono saltate, quindi rilanciando
rem   lo stesso comando si riparte da dove ci si era fermati.
rem Interrompere: Ctrl+C, poi S. La prova in corso resta senza result.json: verra' rifatta al prossimo lancio.
rem Risultati: una cartella per prova in OUT, riepilogo.txt (una riga per prova), log_prove.txt (output completo).
rem Prima di lanciare: Ollama avviato (app dal menu Start) e  mvn -q -DskipTests package  dopo ogni modifica al codice.

set JAR=target\llm-unit-test-gen.jar
set PROJECT=C:\dev\progetti-input\biblioteca-dev
set SRC=src/main/java/it/unife/biblioteca
set VER=v050
set OUT=C:\dev\llm-unit-test-gen\runs\sviluppo\archivio-v0.5.0
set LOG=%OUT%\log_prove.txt
set RIEP=%OUT%\riepilogo.txt
set COMMON=--project %PROJECT% --num-ctx 7168 --num-predict 3072 --out %OUT%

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
if not exist "%RIEP%" echo inizio  versione  modello  prompt  metodo  esito  tentativi  durata  test-generati  test-che-passano  potatura  test-tenuti  righe-metodo  branch-metodo  test-validi  sospetti  cartella>"%RIEP%"

set GROUP=%1
if "%GROUP%"=="" set GROUP=tutto
set P=%2
if "%P%"=="" set P=v4
if /i not "%P%"=="v3" if /i not "%P%"=="v4" (
  echo Prompt sconosciuto: %P%  ^(usa v3 o v4^)
  exit /b 1
)
if /i "%GROUP%"=="tutto" goto g7b
if /i "%GROUP%"=="7b" goto g7b
if /i "%GROUP%"=="8b" goto g8b
if /i "%GROUP%"=="9b" goto g9b
echo Gruppo sconosciuto: %GROUP%  (usa tutto, 7b, 8b o 9b)
exit /b 1

:g7b
set MODEL=qwen2.5-coder:7b
set SHORT=q25c-7b
call :checkmodel
if errorlevel 1 goto next_q25c_7b
set EXTRA=
call :run FeeCalculator lateFee %P%
call :run IsbnValidator isValid %P%
call :run LoanService borrow %P%
call :run ReminderService sendReminders %P%
call :run ReportService overdueSummary %P%
ollama stop %MODEL%
:next_q25c_7b
if /i not "%GROUP%"=="tutto" goto fine

:g8b
set MODEL=qwen3:8b
set SHORT=q3-8b
call :checkmodel
if errorlevel 1 goto next_q3_8b
set EXTRA=--think false
call :run FeeCalculator lateFee %P%
call :run IsbnValidator isValid %P%
call :run LoanService borrow %P%
call :run ReminderService sendReminders %P%
call :run ReportService overdueSummary %P%
ollama stop %MODEL%
:next_q3_8b
if /i not "%GROUP%"=="tutto" goto fine

:g9b
set MODEL=qwen3.5:9b
set SHORT=q35-9b
call :checkmodel
if errorlevel 1 goto next_q35_9b
set EXTRA=--think false
call :run FeeCalculator lateFee %P%
call :run IsbnValidator isValid %P%
call :run LoanService borrow %P%
call :run ReminderService sendReminders %P%
call :run ReportService overdueSummary %P%
ollama stop %MODEL%
:next_q35_9b

:fine
echo.
echo [%date% %time:~0,8%] Finito. Riepilogo in %RIEP%, output completo in %LOG%
exit /b 0

rem ---- il modello del gruppo deve essere installato in Ollama, altrimenti si salta il gruppo ----
:checkmodel
ollama list | findstr /b /c:"%MODEL% " >nul
if errorlevel 1 (
  echo [%date% %time:~0,8%] modello %MODEL% non trovato in Ollama ^(ollama list^): salto il gruppo
  exit /b 1
)
exit /b 0

rem ---- una prova: %1 = classe, %2 = metodo, %3 = versione dei prompt ----
rem Le cartelle hanno il nome <data-ora>_<modello abbreviato>_<prompt>_<metodo> (GenerationRun.shortModel).
:run
set DONE=
for /d %%D in ("%OUT%\*_%VER%_%SHORT%_%3_%2") do if exist "%%D\result.json" set DONE=%%~nxD
if defined DONE (
  echo [%date% %time:~0,8%] gia' fatta, salto: %VER% %SHORT% %3 %2  [!DONE!]
  exit /b 0
)
set START=%date% %time:~0,8%
echo.
echo [!START!] %VER%  %MODEL%  prompt %3  %1.%2
java -jar %JAR% %COMMON% --source %SRC%/%1.java --method %2 --model %MODEL% --prompt %3 %EXTRA% > "%OUT%\_ultima_prova.txt" 2>&1
echo ===== [!START!] %VER%  %MODEL%  prompt %3  %1.%2 =====>> "%LOG%"
type "%OUT%\_ultima_prova.txt" >> "%LOG%"
set LAST=
for /f "delims=" %%D in ('dir /b /ad /o:d "%OUT%\*_%VER%_%SHORT%_%3_%2" 2^>nul') do set LAST=%%D
rem la riga RIEPILOGO|... la scrive il prototipo alla fine: esito|tentativi|secondi|generati|passano|potatura|tenuti|righe|branch|validi|sospetti
set R=
for /f "tokens=2-12 delims=|" %%a in ('findstr /b /c:"RIEPILOGO|" "%OUT%\_ultima_prova.txt"') do set R=%%a  %%b  %%c s  %%d  %%e  %%f  %%g  %%h  %%i  %%j  %%k
if not defined R set R=nessun-riepilogo-vedi-log
echo     !R!  [!LAST!]
>>"%RIEP%" echo !START!  %VER%  %SHORT%  %3  %2  !R!  !LAST!
exit /b 0
