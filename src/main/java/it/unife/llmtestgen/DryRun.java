package it.unife.llmtestgen;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** --dry-run: costruisce solo il prompt di generazione, lo salva con la stima dei token, non chiama ne' il modello ne' Maven. */
class DryRun {

    private final Config cfg;
    private final ObjectMapper json = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

    DryRun(Config cfg) {
        this.cfg = cfg;
    }

    void run() throws IOException {
        SourceReader.Target target = new SourceReader().read(cfg.project(), cfg.sourceFile(), cfg.method());
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMdd-HHmmss"));
        Path dir = cfg.outDir().resolve(stamp + "_" + RunNames.versionTag() + "_dryrun_" + cfg.promptVersion() + "_" + cfg.method());
        Files.createDirectories(dir);
        PromptBuilder pb = new PromptBuilder(cfg.promptVersion(), ContextBuilder.budget(cfg));
        PromptBuilder.Built b = pb.generate(target, cfg.method(), null);
        Files.writeString(dir.resolve("prompt.txt"), b.text());
        ObjectNode o = json.createObjectNode();
        o.put("dryRun", true);
        o.put("promptVersion", cfg.promptVersion());
        o.put("class", target.className());
        o.put("method", cfg.method());
        o.put("numCtx", cfg.numCtx());
        o.put("numPredict", cfg.numPredict());
        o.put("budget", pb.budget());
        o.put("estimatedTokens", b.estimatedTokens());
        o.put("promptChars", b.text().length());
        if (pb.adaptive()) {
            o.put("contextLevel", b.level());
            o.put("skipped", b.skipped());
            ArrayNode lt = o.putArray("levelsTried");
            b.levelsTried().forEach(lt::add);
        }
        json.writeValue(dir.resolve("result.json").toFile(), o);
        System.out.printf("%s.%s [%s]: %d caratteri, stima %d token, budget %d%s%n",
                target.className(), cfg.method(), cfg.promptVersion(), b.text().length(), b.estimatedTokens(), pb.budget(),
                pb.adaptive() ? (b.skipped() ? ", NON STA (saltato)" : ", livello " + b.level() + " " + b.levelsTried()) : "");
        System.out.println("  prompt salvato in " + dir.resolve("prompt.txt"));
    }
}
