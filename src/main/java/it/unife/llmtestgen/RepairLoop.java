package it.unife.llmtestgen;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Ciclo genera -> compila/esegui -> riparazione, con salvataggio di tutto cio' che succede. */
class RepairLoop {

    private final Config cfg;
    private final OllamaClient llm;
    private final MavenRunner mvn;

    RepairLoop(Config cfg, OllamaClient llm, MavenRunner mvn) {
        this.cfg = cfg;
        this.llm = llm;
        this.mvn = mvn;
    }

    /**
     * Esito del ciclo: esito e test che passano dell'ultimo tentativo, file di test nella copia di lavoro,
     * tentativo migliore (v0.5.0) e ultimo tentativo con COMPILE_ERROR (v0.7.0).
     */
    record Result(Outcome outcome, int lastPassing, Path lastTestFile,
                  int bestN, int bestPassing, String bestCode, Outcome bestOutcome,
                  int ceN, String ceCode, String ceOutput) {}

    Result run(SourceReader.Target target, PromptBuilder pb, PromptBuilder.Built built, Path runDir, Path ws,
               Path testDir, ArrayNode attempts) throws IOException, InterruptedException {
        Path lastTestFile = null;
        String previousCode = null; // F2: per riconoscere quando il modello restituisce lo stesso codice
        int repeats = 0;
        Outcome outcome = Outcome.NO_CODE;
        // v0.5.0: si ricorda il tentativo migliore (piu' test che passano tra quelli che compilano)
        int bestN = 0, bestPassing = -1, lastPassing = -1;
        String bestCode = null;
        Outcome bestOutcome = null;
        // v0.7.0: ultimo tentativo con COMPILE_ERROR (codice e output di Maven), per il recupero dei test che compilano
        int ceN = 0;
        String ceCode = null, ceOutput = null;

        for (int n = 1; n <= cfg.maxAttempts(); n++) {
            ObjectNode att = attempts.addObject();
            att.put("attempt", n);
            att.put("kind", n == 1 ? "generate" : "repair");
            String prompt = built.text();
            Files.writeString(runDir.resolve("attempt" + n + "_prompt.txt"), prompt);
            att.put("estimatedTokens", built.estimatedTokens());
            if (pb.adaptive()) {
                att.put("contextLevel", built.level());
                att.put("budget", pb.budget());
                ArrayNode lt = att.putArray("levelsTried");
                built.levelsTried().forEach(lt::add);
                System.out.printf("      contesto livello %d, stima %d token (budget %d)%n", built.level(), built.estimatedTokens(), pb.budget());
            }
            if (built.skipped()) {
                outcome = Outcome.SKIPPED_CONTEXT;
                att.put("outcome", outcome.name());
                System.out.println("      il prompt non sta nel budget nemmeno al livello " + ContextBuilder.MAX_LEVEL + ": metodo saltato, il modello non viene chiamato");
                break;
            }

            System.out.printf("[%d/%d] %s: chiedo al modello %s ...%n", n, cfg.maxAttempts(), n == 1 ? "generazione" : "riparazione", cfg.model());
            OllamaClient.Reply reply = llm.chat(prompt);
            Files.writeString(runDir.resolve("attempt" + n + "_response.txt"), reply.content());
            att.put("evalTokens", reply.evalCount());
            att.put("tokensPerSecond", Math.round(reply.tokensPerSecond() * 100) / 100.0);
            att.put("llmSeconds", Math.round(reply.totalSeconds() * 10) / 10.0);
            System.out.printf("      %d token, %.2f tok/s, %.0f s%n", reply.evalCount(), reply.tokensPerSecond(), reply.totalSeconds());

            att.put("promptTokens", reply.promptTokens());
            if (reply.promptTokens() + cfg.numPredict() > cfg.numCtx()) {
                att.put("contextWarning", true);
                System.out.printf("      ATTENZIONE: prompt (%d token) + num_predict (%d) superano num_ctx (%d): il prompt potrebbe essere stato tagliato%n",
                        reply.promptTokens(), cfg.numPredict(), cfg.numCtx());
            }
            String code;
            if (reply.evalCount() >= cfg.numPredict()) {
                CodeExtractor.Recovered rec = CodeExtractor.recoverTruncated(reply.content());
                if (rec == null) {
                    outcome = Outcome.TRUNCATED;
                    att.put("outcome", outcome.name());
                    System.out.println("      risposta arrivata al limite di token (" + cfg.numPredict() + "): la scarto e riparto dal prompt iniziale");
                    built = pb.generate(target, cfg.method(),
                            "Your previous answer was cut off. Be concise: write only the test class, do not repeat imports or code.");
                    continue;
                }
                // v0.6.3: si tengono i metodi completi e si chiude la classe, invece di buttare la risposta
                att.put("truncatedRecovered", rec.tests());
                System.out.println("      risposta arrivata al limite di token (" + cfg.numPredict() + "): recuperati " + rec.tests()
                        + " metodi @Test completi, scartato il pezzo incompleto");
                code = rec.code();
            } else {
                code = CodeExtractor.extract(reply.content());
            }
            if (code == null || CodeExtractor.className(code) == null) {
                outcome = Outcome.NO_CODE;
                att.put("outcome", outcome.name());
                System.out.println("      nessun codice Java nella risposta: riparto dal prompt iniziale");
                built = pb.generate(target, cfg.method(),
                        "Your previous answer did not contain a Java class. Output the complete test class in a single code block.");
                continue;
            }
            code = forcePackage(code, target.packageName());
            List<String> added = new ArrayList<>();
            code = ImportFixer.fix(code, added, sourceImports(target));
            String escaped = escapeNonAscii(code);
            if (!escaped.equals(code)) {
                att.put("nonAsciiEscaped", true);
                System.out.println("      caratteri non ASCII convertiti in \\uXXXX");
                code = escaped;
            }
            if (!added.isEmpty()) {
                ArrayNode a = att.putArray("importsAdded");
                added.forEach(a::add);
                System.out.println("      import aggiunti automaticamente: " + added);
            }
            boolean same = code.equals(previousCode);
            repeats = same ? repeats + 1 : 0;
            previousCode = code;
            if (same) {
                att.put("sameCodeAsPrevious", true);
                System.out.println("      ATTENZIONE: il codice e' identico al tentativo precedente");
            }
            String testClass = CodeExtractor.className(code);
            if (lastTestFile != null) Files.deleteIfExists(lastTestFile);
            lastTestFile = testDir.resolve(testClass + ".java");
            Files.writeString(lastTestFile, code);
            Files.writeString(runDir.resolve("attempt" + n + "_" + testClass + ".java.txt"), code);

            System.out.println("      lancio Maven su " + testClass + " ...");
            MavenRunner.Run r = mvn.test(ws, testClass);
            Files.writeString(runDir.resolve("attempt" + n + "_maven.txt"), r.output());
            OutcomeClassifier.Result res = OutcomeClassifier.classify(r.output(), r.timedOut());
            outcome = res.outcome();
            att.put("outcome", outcome.name());
            att.put("mavenSeconds", Math.round(r.millis() / 100.0) / 10.0);
            att.put("testsRun", res.testsRun());
            att.put("failures", res.failures());
            att.put("errors", res.errors());
            System.out.printf("      esito: %s (test eseguiti %d, falliti %d, errori %d)%n", outcome, res.testsRun(), res.failures(), res.errors());
            lastPassing = (outcome == Outcome.PASS || outcome == Outcome.TEST_FAILURE)
                    ? res.testsRun() - res.failures() - res.errors() : -1;
            if (outcome == Outcome.COMPILE_ERROR) { ceN = n; ceCode = code; ceOutput = r.output(); }
            if (lastPassing >= 0 && lastPassing >= bestPassing) { // a parita' vince il tentativo piu' recente
                bestN = n; bestPassing = lastPassing; bestCode = code; bestOutcome = outcome;
            }
            if (outcome == Outcome.PASS) break;
            if (outcome == Outcome.BUILD_ERROR) {
                System.out.println("      Maven non ha dato un esito riconoscibile: controlla attempt" + n + "_maven.txt. Mi fermo.");
                break;
            }
            String feedback = FeedbackBuilder.build(outcome, r.output(), code);
            att.put("feedback", feedback);
            if (repeats >= 2) {
                att.put("stopReason", "same code twice in a row");
                System.out.println("      il modello ha restituito lo stesso codice due volte di fila, anche dopo l'avviso: mi fermo.");
                break;
            }
            String note = repeats == 1
                    ? "Your previous fix did not change the code and the same errors remain. You must change the code to fix them."
                    : null;
            built = pb.repair(target, cfg.method(), code, outcome, feedback, note);
        }
        return new Result(outcome, lastPassing, lastTestFile, bestN, bestPassing, bestCode, bestOutcome, ceN, ceCode, ceOutput);
    }

    /** v0.8.1: righe "import ..." della classe testata e delle classi collegate, per ImportFixer. */
    static List<String> sourceImports(SourceReader.Target t) {
        List<String> out = new ArrayList<>();
        List<String> sources = new ArrayList<>();
        sources.add(t.classSource());
        if (t.related() != null) sources.addAll(t.related().values());
        Pattern p = Pattern.compile("(?m)^\\s*import\\s+[\\w.]+\\s*;");
        for (String src : sources) {
            if (src == null) continue;
            Matcher m = p.matcher(src);
            while (m.find()) if (!out.contains(m.group().strip())) out.add(m.group().strip());
        }
        return out;
    }

    /**
     * v0.6.1: ogni carattere non ASCII diventa un escape unicode, che Java legge allo stesso modo con qualsiasi
     * codifica dei sorgenti (Commons Lang usa ISO-8859-1, il test viene scritto in UTF-8).
     */
    static String escapeNonAscii(String s) {
        StringBuilder b = new StringBuilder(s.length());
        for (char c : s.toCharArray()) {
            if (c < 128) b.append(c); else b.append(String.format("\\u%04x", (int) c));
        }
        return b.toString();
    }

    /** Il test deve stare nello stesso package della classe testata (accede ai metodi package-private). */
    static String forcePackage(String code, String pkg) {
        String decl = pkg.isEmpty() ? "" : "package " + pkg + ";\n";
        if (code.matches("(?s)^\\s*package\\s+[\\w.]+\\s*;.*"))
            return code.replaceFirst("^\\s*package\\s+[\\w.]+\\s*;[ \\t]*\\r?\\n?", decl);
        return decl + code;
    }
}
