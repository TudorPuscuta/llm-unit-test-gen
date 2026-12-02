package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/** Contesto adattivo dei prompt v3/v4 (ContextBuilder, con JavaOutline). */
class ContextBuilderTest {

    private static final String SERVICE = """
            package it.x;

            import java.util.List;

            public class OrderService {
                private final OrderRepo repo;

                public OrderService(OrderRepo repo) { this.repo = repo; }

                public int total(String id) {
                    return sum(repo.find(id));
                }

                private int sum(List<Integer> l) { return twice(l.size()); }

                private int twice(int x) { return 2 * x; }

                private int nonUsato() { return 0; }

                public void altro() {}
            }
            """;
    private static final String REPO = """
            package it.x;
            public interface OrderRepo {
                List<Integer> find(String id);
                void save(String id);
            }
            """;

    private ContextBuilder ctx() {
        return new ContextBuilder(new SourceReader.Target("it.x", "OrderService", SERVICE, "", "", Map.of("OrderRepo", REPO)), "total");
    }

    @Test
    void metodiPrivatiChiamatiAncheIndirettamente() {
        List<String> names = ctx().privateHelpers().stream().map(JavaOutline.Member::name).toList();
        assertEquals(List.of("sum", "twice"), names);
    }

    @Test
    void livelliDelContesto() {
        ContextBuilder c = ctx();
        String l1 = c.classContext(1), l4 = c.classContext(4);
        assertTrue(l1.contains("return sum(repo.find(id));"), "il metodo da testare c'e' sempre intero");
        assertTrue(l1.contains("return 2 * x;"), "i metodi privati chiamati restano interi");
        assertTrue(l1.contains("void altro()"));
        assertFalse(l4.contains("void altro()"), "dal livello 4 niente firme degli altri metodi");
        assertTrue(c.dependencies(1).contains("void save(String id);"));
        assertFalse(c.dependencies(5).contains("save"), "al livello 5 solo i membri chiamati dal metodo");
        assertTrue(c.dependencies(5).contains("find(String id)"));
    }

    @Test
    void dipendenzeEStimaDeiToken() {
        assertTrue(ctx().hasDependencies());
        assertEquals(2, ContextBuilder.estimate("1234567"));
    }
}
