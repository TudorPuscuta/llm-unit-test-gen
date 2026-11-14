# Generazione automatica di test di unità con LLM

Prototipo a riga di comando che, dato un progetto Java/Spring Boot e una classe
o un metodo, genera automaticamente una suite di test JUnit 5, con Mockito per
le dipendenze esterne, usando un modello di linguaggio open-weight eseguito in
locale (Ollama).

Progetto di internato (150 ore), Università di Ferrara.
Relatore: Prof. Alessandro Lazzarini.

## Stato

Lavori in corso (inizio 9 novembre 2026).

## Obiettivi

- Strumento a riga di comando in Java, con test JUnit 5 e Mockito.
- Ciclo di feedback automatico: se un test non compila o fallisce, l'errore
  viene rimandato al modello per la correzione, con un numero massimo di
  tentativi.
- Modello configurabile (nome del modello come parametro), per poter
  confrontare due modelli.
- Facoltativo, solo se avanza tempo: supporto a TypeScript/Jest.
- Fuori ambito: estensione per VS Code.

## Cosa si intende per test completi

I test generati devono:

- compilare ed eseguire senza errori;
- passare sul codice corretto;
- contenere asserzioni significative sul comportamento, non solo l'assenza di
  eccezioni;
- isolare le dipendenze esterne con mock dove serve;
- coprire i casi principali, compresi i casi limite e di errore.

## Valutazione

Su 30-50 metodi tratti da 2-3 progetti open source:

- percentuale di test che compilano;
- percentuale di test che passano;
- copertura di linee e branch (JaCoCo);
- mutation score (PIT), se c'è tempo.

Contano anche la qualità del codice e la chiarezza della documentazione.

## Requisiti

- JDK (provato con Temurin 25)
- Maven
- Ollama, con un modello open-weight per il codice

## Struttura

Da definire.

## Licenza

Da definire.
