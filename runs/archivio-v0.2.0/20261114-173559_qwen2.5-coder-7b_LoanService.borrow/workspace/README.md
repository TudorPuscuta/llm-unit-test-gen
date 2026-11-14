# biblioteca-dev

Piccolo progetto Maven (Java puro, senza Spring) usato come **insieme di sviluppo** per il prototipo
llm-unit-test-gen: serve a tarare prompt, ciclo di riparazione e parametri su codice nuovo (non presente
nei dati di addestramento dei modelli). Non contiene test: li genera il prototipo.

Dominio: prestiti di una biblioteca. Pacchetto it.unife.biblioteca. Il comportamento corretto di ogni
metodo e' descritto nel suo Javadoc.

| # | Classe.metodo | Tipo di difficolta' |
|---|---------------|---------------------|
| 1 | LoanService.borrow | 3 repository da simulare, 2+1 eccezioni, limite diverso per PREMIUM, verifica dei salvataggi |
| 2 | LoanService.returnBook | collaboratore (FeeCalculator), eccezioni, giorni di ritardo calcolati |
| 3 | LoanService.renew | stato: rinnovi massimi, scadenza (oggi ancora valido), prenotazione |
| 4 | FeeCalculator.lateFee | logica pura: tolleranza di 2 giorni (<=), tetto, arrotondamento, switch |
| 5 | MemberService.register | validazione di input, email malformata, duplicato, trim/minuscolo |
| 6 | BookCatalog.search | collezioni: null, vuota, maiuscole, ordinamento, query nulla anche con lista vuota |
| 7 | DiscountPolicy.membershipFee | switch su enum, arrotondamento |
| 8 | IsbnValidator.isValid | stringhe, cifra di controllo ISBN-10/13, null senza eccezione |
| 9 | ReportService.overdueSummary | cicli e raggruppamento, "scade oggi" non e' scaduto |
| 10 | ReminderService.sendReminders | metodo void: si verificano le chiamate al Notifier |

Comandi: `mvn -q -DskipTests compile` (compila), `mvn test` (nessun test: BUILD SUCCESS).
