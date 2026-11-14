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
