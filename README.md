# Generazione automatica di test di unità con LLM

Prototipo a riga di comando che, dato un progetto Java/Spring Boot e un metodo,
genera test JUnit 5 con Mockito usando un modello di linguaggio locale (Ollama).

Progetto di internato (150 ore), Università di Ferrara.
Relatore: Prof. Alessandro Lazzarini.

## Stato

Lavori in corso (inizio 9 novembre 2026).

## Obiettivi

- Generare test JUnit 5 con Mockito per un metodo o una classe indicati.
- Ciclo di correzione: gli errori di compilazione e di esecuzione tornano al modello (numero massimo di tentativi).
- Modello configurabile (modelli open-weight tramite Ollama).
- Valutazione su 30-50 metodi di 2-3 progetti open source: percentuale di test che compilano e passano, copertura JaCoCo (linee e branch), mutation score con PIT se c'è tempo.

## Requisiti

- JDK (provato con Temurin 25)
- Maven
- Ollama

## Struttura

Da definire.

## Licenza

Da definire.