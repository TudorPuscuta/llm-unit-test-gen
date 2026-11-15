@echo off
setlocal EnableDelayedExpansion
rem Prove di sviluppo v0.2.1 (15/11/2026): 5 metodi di biblioteca-dev.
rem   prompt v3 con qwen2.5-coder:7b, qwen3:8b, qwen3.5:9b + prompt v2 col solo 7B (confronto v2/v3).
rem   LoanService.borrow col 7B (v2 e v3) e' gia' stato fatto il 14/11 e non si ripete.
rem Uso, dalla cartella C:\dev\llm-unit-test-gen:
rem   scripts\prove_sviluppo.bat          tutte le prove (7B, poi 8B, poi 9B)
rem   scripts\prove_sviluppo.bat 7b       solo il gruppo del 7B (anche 8b o 9b)
rem Ripresa: le prove che hanno gia' un result.json nella cartella vengono saltate, quindi rilanciando
rem   lo stesso comando si riparte da dove ci si era fermati.
rem Interrompere: Ctrl+C, poi S. La prova in corso resta senza result.json: verra' rifatta al prossimo lancio
rem   (la sua cartella incompleta si puo' cancellare a mano).
rem Risultati: una cartella per prova in OUT, riepilogo.txt (una riga per prova), log_prove.txt (output completo).

set JAR=target\llm-unit-test-gen.jar
set PROJECT=C:\dev\progetti-input\biblioteca-dev
set SRC=src/main/java/it/unife/biblioteca
set OUT=C:\dev\llm-unit-test-gen\runs\archivio-v0.2.1
set LOG=%OUT%\log_prove.txt
set RIEP=%OUT%\riepilogo.txt
set COMMON=--project %PROJECT% --num-ctx 6144 --out %OUT%

if not exist "%JAR%" (
  echo Manca %JAR%: lancia prima  mvn -q -DskipTests package  dalla cartella del prototipo.
  exit /b 1
)
if not exist "%OUT%" mkdir "%OUT%"
if not exist "%RIEP%" echo data ora  modello  prompt  metodo  esito  tentativi  durata  cartella>"%RIEP%"

set GROUP=%1
if "%GROUP%"=="" set GROUP=tutto
if /i "%GROUP%"=="tutto" goto g7b
if /i "%GROUP%"=="7b" goto g7b
if /i "%GROUP%"=="8b" goto g8b
if /i "%GROUP%"=="9b" goto g9b
echo Gruppo sconosciuto: %GROUP%  (usa tutto, 7b, 8b o 9b)
exit /b 1

:g7b
set MODEL=qwen2.5-coder:7b
set SHORT=q25c-7b
set EXTRA=
call :run FeeCalculator lateFee v3
call :run IsbnValidator isValid v3
call :run ReminderService sendReminders v3
call :run ReportService overdueSummary v3
call :run FeeCalculator lateFee v2
call :run IsbnValidator isValid v2
call :run ReminderService sendReminders v2
call :run ReportService overdueSummary v2
ollama stop %MODEL%
if /i not "%GROUP%"=="tutto" goto fine

:g8b
set MODEL=qwen3:8b
set SHORT=q3-8b
set EXTRA=--think false
call :run FeeCalculator lateFee v3
call :run IsbnValidator isValid v3
call :run LoanService borrow v3
call :run ReminderService sendReminders v3
call :run ReportService overdueSummary v3
ollama stop %MODEL%
if /i not "%GROUP%"=="tutto" goto fine

:g9b
set MODEL=qwen3.5:9b
set SHORT=q35-9b
set EXTRA=--think false
call :run FeeCalculator lateFee v3
call :run IsbnValidator isValid v3
call :run LoanService borrow v3
call :run ReminderService sendReminders v3
call :run ReportService overdueSummary v3
ollama stop %MODEL%

:fine
echo.
echo [%date% %time:~0,8%] Finito. Riepilogo in %RIEP%, output completo in %LOG%
exit /b 0

rem ---- una prova: %1 = classe, %2 = metodo, %3 = versione dei prompt ----
rem Le cartelle hanno il nome <data-ora>_<modello abbreviato>_<prompt>_<metodo> (GenerationRun.shortModel).
:run
set DONE=
for /d %%D in ("%OUT%\*_%SHORT%_%3_%2") do if exist "%%D\result.json" set DONE=%%~nxD
if defined DONE (
  echo [%date% %time:~0,8%] gia' fatta, salto: %SHORT% %3 %2  [!DONE!]
  exit /b 0
)
echo.
echo [%date% %time:~0,8%] %MODEL%  prompt %3  %1.%2
java -jar %JAR% %COMMON% --source %SRC%/%1.java --method %2 --model %MODEL% --prompt %3 %EXTRA% > "%OUT%\_ultima_prova.txt" 2>&1
echo ===== [%date% %time:~0,8%] %MODEL%  prompt %3  %1.%2 =====>> "%LOG%"
type "%OUT%\_ultima_prova.txt" >> "%LOG%"
set LAST=
for /f "delims=" %%D in ('dir /b /ad /o:d "%OUT%\*_%SHORT%_%3_%2" 2^>nul') do set LAST=%%D
set ESITO=nessun-result.json
set SECS=?
set ATT=?
if defined LAST if exist "%OUT%\!LAST!\result.json" (
  for /f "tokens=2 delims=:," %%A in ('findstr /c:"\"finalOutcome\"" "%OUT%\!LAST!\result.json"') do set ESITO=%%A
  for /f "tokens=2 delims=:," %%A in ('findstr /c:"\"totalSeconds\"" "%OUT%\!LAST!\result.json"') do set SECS=%%A
  for /f "tokens=2 delims=:," %%A in ('findstr /c:"\"attemptsUsed\"" "%OUT%\!LAST!\result.json"') do set ATT=%%A
)
set ESITO=!ESITO:"=!
set ESITO=!ESITO: =!
set SECS=!SECS: =!
set ATT=!ATT: =!
echo     esito !ESITO!, tentativi !ATT!, durata !SECS! s  [!LAST!]
>>"%RIEP%" echo %date% %time:~0,8%  %SHORT%  %3  %2  !ESITO!  !ATT!  !SECS! s  !LAST!
exit /b 0
