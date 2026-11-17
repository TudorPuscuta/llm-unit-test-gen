package it.unife.llmtestgen;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

/** Legge i file XML che Maven Surefire scrive in target/surefire-reports: esito di ogni metodo di test. */
public final class SurefireReport {

    public enum Status { PASSED, FAILED, ERROR, SKIPPED }

    /** Un metodo di test: nome, esito, messaggio (vuoto se passato). */
    public record TestCase(String name, Status status, String message) {
        public boolean failing() { return status == Status.FAILED || status == Status.ERROR; }
    }

    private SurefireReport() {}

    /** Esiti dei test della classe indicata (nome semplice), dai file TEST-*.xml della cartella. */
    public static List<TestCase> read(Path reportsDir, String testClassSimpleName) throws IOException {
        List<TestCase> out = new ArrayList<>();
        if (!Files.isDirectory(reportsDir)) return out;
        try (DirectoryStream<Path> ds = Files.newDirectoryStream(reportsDir, "TEST-*.xml")) {
            for (Path f : ds) {
                String fn = f.getFileName().toString();
                if (!fn.endsWith("." + testClassSimpleName + ".xml") && !fn.equals("TEST-" + testClassSimpleName + ".xml")) continue;
                out.addAll(parse(f));
            }
        }
        return out;
    }

    static List<TestCase> parse(Path xml) throws IOException {
        try {
            DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
            f.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
            f.setFeature("http://apache.org/xml/features/disallow-doctype-decl", false);
            f.setExpandEntityReferences(false);
            DocumentBuilder b = f.newDocumentBuilder();
            Document doc = b.parse(xml.toFile());
            NodeList cases = doc.getElementsByTagName("testcase");
            List<TestCase> out = new ArrayList<>();
            for (int i = 0; i < cases.getLength(); i++) {
                Element tc = (Element) cases.item(i);
                String name = tc.getAttribute("name");
                // JUnit 5 con nomi visualizzati puo' aggiungere "()" o parametri: teniamo solo il nome del metodo
                int p = name.indexOf('(');
                if (p > 0) name = name.substring(0, p);
                Status st = Status.PASSED;
                String msg = "";
                Element e;
                if ((e = first(tc, "failure")) != null) { st = Status.FAILED; msg = message(e); }
                else if ((e = first(tc, "error")) != null) { st = Status.ERROR; msg = message(e); }
                else if (first(tc, "skipped") != null) st = Status.SKIPPED;
                out.add(new TestCase(name, st, msg));
            }
            return out;
        } catch (Exception ex) {
            throw new IOException("Report di Surefire illeggibile: " + xml + " (" + ex.getMessage() + ")", ex);
        }
    }

    private static Element first(Element parent, String tag) {
        NodeList l = parent.getElementsByTagName(tag);
        return l.getLength() > 0 ? (Element) l.item(0) : null;
    }

    /** Tipo dell'eccezione (nome semplice) e prima riga non vuota del messaggio. */
    private static String message(Element e) {
        String type = e.getAttribute("type");
        type = type.contains(".") ? type.substring(type.lastIndexOf('.') + 1) : type;
        String msg = e.getAttribute("message").strip();
        String firstLine = msg.lines().map(String::strip).filter(l -> !l.isEmpty()).findFirst().orElse("");
        if (firstLine.length() > 200) firstLine = firstLine.substring(0, 200) + " ...";
        return type.isEmpty() ? firstLine : (firstLine.isEmpty() ? type : type + ": " + firstLine);
    }
}
