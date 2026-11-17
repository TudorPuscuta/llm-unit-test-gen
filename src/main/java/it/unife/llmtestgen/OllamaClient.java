package it.unife.llmtestgen;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/** Client minimo per l'endpoint /api/chat di Ollama (senza streaming). */
public class OllamaClient {

    /** Risposta del modello con i dati di velocita' riportati da Ollama. */
    public record Reply(String content, long evalCount, double evalSeconds, double totalSeconds, long promptTokens) {
        public double tokensPerSecond() { return evalSeconds > 0 ? evalCount / evalSeconds : 0; }
    }

    private final ObjectMapper mapper = new ObjectMapper();
    private final HttpClient http = HttpClient.newHttpClient();
    private final Config cfg;

    public OllamaClient(Config cfg) { this.cfg = cfg; }

    /** Versione di Ollama (GET /api/version), null se non disponibile. */
    public String version() {
        try {
            return mapper.readTree(get("/api/version")).path("version").asText(null);
        } catch (Exception e) { return null; }
    }

    /** Impronta (digest) del modello installato, da GET /api/tags; null se non trovato. */
    public String modelDigest(String model) {
        try {
            String m = model.contains(":") ? model : model + ":latest";
            for (JsonNode n : mapper.readTree(get("/api/tags")).path("models")) {
                String name = n.path("name").asText("");
                if (name.equals(m) || n.path("model").asText("").equals(m)) return n.path("digest").asText(null);
            }
        } catch (Exception ignored) {}
        return null;
    }

    private String get(String path) throws IOException, InterruptedException {
        HttpRequest req = HttpRequest.newBuilder(URI.create(cfg.ollamaUrl() + path)).timeout(Duration.ofSeconds(10)).GET().build();
        HttpResponse<String> r = http.send(req, HttpResponse.BodyHandlers.ofString());
        if (r.statusCode() != 200) throw new IOException("HTTP " + r.statusCode());
        return r.body();
    }

    public Reply chat(String prompt) throws IOException, InterruptedException {
        ObjectNode body = mapper.createObjectNode();
        body.put("model", cfg.model());
        body.put("stream", false);
        if (cfg.think() != null) body.put("think", cfg.think());
        body.putArray("messages").addObject().put("role", "user").put("content", prompt);
        ObjectNode opt = body.putObject("options");
        opt.put("temperature", cfg.temperature());
        opt.put("seed", cfg.seed());
        opt.put("num_ctx", cfg.numCtx());
        opt.put("num_predict", cfg.numPredict());

        HttpRequest req = HttpRequest.newBuilder(URI.create(cfg.ollamaUrl() + "/api/chat"))
                .timeout(Duration.ofSeconds(cfg.llmTimeoutSec()))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(mapper.writeValueAsString(body)))
                .build();
        HttpResponse<String> resp;
        try {
            resp = http.send(req, HttpResponse.BodyHandlers.ofString());
        } catch (java.net.ConnectException e) {
            throw new IOException("Ollama non raggiungibile su " + cfg.ollamaUrl()
                    + " (e' avviato? prova 'ollama list')", e);
        }
        if (resp.statusCode() != 200)
            throw new IOException("Ollama ha risposto " + resp.statusCode() + ": " + resp.body());
        JsonNode root = mapper.readTree(resp.body());
        String content = root.path("message").path("content").asText("");
        long evalCount = root.path("eval_count").asLong(0);
        double evalSec = root.path("eval_duration").asLong(0) / 1e9;
        double totalSec = root.path("total_duration").asLong(0) / 1e9;
        long promptTokens = root.path("prompt_eval_count").asLong(0);
        return new Reply(content, evalCount, evalSec, totalSec, promptTokens);
    }
}
