package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** Lettura dei report di Surefire (esiti dei test) e di JaCoCo (copertura). */
class ReportsTest {

    @TempDir
    Path dir;

    @Test
    void esitiDiSurefire() throws Exception {
        Files.writeString(dir.resolve("TEST-it.x.ATest.xml"), """
                <?xml version="1.0" encoding="UTF-8"?>
                <testsuite name="it.x.ATest">
                  <testcase name="ok" classname="it.x.ATest"/>
                  <testcase name="ko()" classname="it.x.ATest">
                    <failure message="expected: &lt;1&gt; but was: &lt;2&gt;&#10;dettagli" type="org.opentest4j.AssertionFailedError"/>
                  </testcase>
                  <testcase name="saltato" classname="it.x.ATest"><skipped/></testcase>
                </testsuite>
                """);
        Files.writeString(dir.resolve("TEST-it.x.Altro.xml"), "<testsuite/>");
        List<SurefireReport.TestCase> cases = SurefireReport.read(dir, "ATest");
        assertEquals(List.of(
                new SurefireReport.TestCase("ok", SurefireReport.Status.PASSED, ""),
                new SurefireReport.TestCase("ko", SurefireReport.Status.FAILED, "AssertionFailedError: expected: <1> but was: <2>"),
                new SurefireReport.TestCase("saltato", SurefireReport.Status.SKIPPED, "")), cases);
    }

    @Test
    void coperturaDiJacocoSommaIMetodiConLoStessoNome() throws Exception {
        Path xml = dir.resolve("jacoco.xml");
        Files.writeString(xml, """
                <?xml version="1.0" encoding="UTF-8"?>
                <!DOCTYPE report PUBLIC "-//JACOCO//DTD Report 1.1//EN" "report.dtd">
                <report name="p"><package name="it/x"><class name="it/x/Calc">
                  <method name="add" desc="(II)I"><counter type="LINE" missed="1" covered="3"/></method>
                  <method name="add" desc="(DD)D"><counter type="LINE" missed="2" covered="0"/>
                    <counter type="BRANCH" missed="1" covered="1"/></method>
                  <counter type="LINE" missed="5" covered="5"/>
                </class></package></report>
                """);
        JacocoReport.Coverage c = JacocoReport.read(xml, "it/x/Calc", "add");
        assertEquals(new JacocoReport.Counter(3, 6), c.methodLine());
        assertEquals(50.0, c.methodBranch().pct());
        assertEquals(new JacocoReport.Counter(5, 10), c.classLine());
        assertNull(c.classBranch().pct(), "nessun branch nella classe: percentuale non definita");
        assertNull(JacocoReport.read(xml, "it/x/Altra", "add"));
    }
}
