package it.unife.llmtestgen;

import com.fasterxml.jackson.databind.node.ObjectNode;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Legge target/site/jacoco/jacoco.xml: copertura di righe, branch e istruzioni della classe testata
 * e del metodo testato (se il metodo ha piu' versioni con lo stesso nome, si sommano).
 */
public final class JacocoReport {

    /** covered / total per un tipo di contatore di JaCoCo. */
    public record Counter(int covered, int total) {
        public Double pct() { return total == 0 ? null : Math.round(1000.0 * covered / total) / 10.0; }
        Counter plus(Counter o) { return new Counter(covered + o.covered, total + o.total); }
    }

    public record Coverage(Counter classLine, Counter classBranch, Counter classInstr,
                           Counter methodLine, Counter methodBranch, Counter methodInstr) {

        public void writeTo(ObjectNode n) {
            put(n.putObject("class"), classLine, classBranch, classInstr);
            put(n.putObject("method"), methodLine, methodBranch, methodInstr);
        }

        private static void put(ObjectNode n, Counter line, Counter branch, Counter instr) {
            put(n, "line", line);
            put(n, "branch", branch);
            put(n, "instruction", instr);
        }

        private static void put(ObjectNode n, String k, Counter c) {
            ObjectNode o = n.putObject(k);
            o.put("covered", c.covered());
            o.put("total", c.total());
            if (c.pct() != null) o.put("pct", c.pct()); else o.putNull("pct");
        }
    }

    private static final Counter ZERO = new Counter(0, 0);

    private JacocoReport() {}

    /** @param classInternalName es. it/unife/biblioteca/LoanService; null se il report non c'e' o la classe manca */
    public static Coverage read(Path jacocoXml, String classInternalName, String methodName) throws IOException {
        if (!Files.exists(jacocoXml)) return null;
        try {
            DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
            // il file ha un DOCTYPE che punta a report.dtd: non va scaricato
            f.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
            f.setValidating(false);
            f.setExpandEntityReferences(false);
            Document doc = f.newDocumentBuilder().parse(jacocoXml.toFile());
            NodeList classes = doc.getElementsByTagName("class");
            for (int i = 0; i < classes.getLength(); i++) {
                Element c = (Element) classes.item(i);
                if (!classInternalName.equals(c.getAttribute("name"))) continue;
                Counter cl = direct(c, "LINE"), cb = direct(c, "BRANCH"), ci = direct(c, "INSTRUCTION");
                Counter ml = ZERO, mb = ZERO, mi = ZERO;
                NodeList methods = c.getElementsByTagName("method");
                for (int j = 0; j < methods.getLength(); j++) {
                    Element m = (Element) methods.item(j);
                    if (!methodName.equals(m.getAttribute("name"))) continue;
                    ml = ml.plus(direct(m, "LINE"));
                    mb = mb.plus(direct(m, "BRANCH"));
                    mi = mi.plus(direct(m, "INSTRUCTION"));
                }
                return new Coverage(cl, cb, ci, ml, mb, mi);
            }
            return null;
        } catch (Exception ex) {
            throw new IOException("Report di JaCoCo illeggibile: " + jacocoXml + " (" + ex.getMessage() + ")", ex);
        }
    }

    /** Contatore figlio diretto dell'elemento (non quelli dei metodi o delle righe sotto). */
    private static Counter direct(Element parent, String type) {
        for (Node n = parent.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n instanceof Element e && "counter".equals(e.getTagName()) && type.equals(e.getAttribute("type"))) {
                int missed = Integer.parseInt(e.getAttribute("missed"));
                int covered = Integer.parseInt(e.getAttribute("covered"));
                return new Counter(covered, missed + covered);
            }
        }
        return ZERO; // JaCoCo non scrive il contatore quando il totale e' zero (es. nessun branch)
    }
}
