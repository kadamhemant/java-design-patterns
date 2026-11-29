package dp.creational.prototype;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrototypeTest {

    @Test
    void shallowCloneSharesMutableState() {
        NaiveDocument original = new NaiveDocument("Invoice", new Style("Serif", 11));
        NaiveDocument clone = original.clone();
        assertNotSame(original, clone);
        assertSame(original.tags(), clone.tags(), "the pitfall: same list object");
        assertSame(original.style(), clone.style(), "the pitfall: same style object");

        clone.tags().add("draft");
        assertEquals(List.of("draft"), original.tags());
    }

    @Test
    void deepCopyIsIndependentOfTheOriginal() {
        Document original = new Document("Invoice", new Style("Serif", 11));
        original.addTag("finance");

        Document copy = original.copy();
        copy.addTag("draft");
        copy.setTitle("Copy");
        copy.style().setFont("Mono");

        assertNotSame(original, copy);
        assertNotSame(original.style(), copy.style());
        assertEquals(List.of("finance"), original.tags());
        assertEquals("Invoice", original.title());
        assertEquals("Serif", original.style().font());
        assertEquals(List.of("finance", "draft"), copy.tags());
    }

    @Test
    void copyStartsWithTheSameValues() {
        Document original = new Document("Report", new Style("Serif", 12));
        original.addTag("q1");
        Document copy = original.copy();
        assertEquals(original.toString(), copy.toString());
    }

    @Test
    void registryHandsOutFreshCopies() {
        DocumentRegistry registry = new DocumentRegistry();
        Document prototype = new Document("Invoice", new Style("Serif", 11));
        registry.register("invoice", prototype);

        Document a = registry.create("invoice");
        Document b = registry.create("invoice");
        assertNotSame(a, b);
        assertNotSame(prototype, a);
        assertThrows(IllegalArgumentException.class, () -> registry.create("missing"));
    }

    @Test
    void recordCopiesWithAChangeAndLeavesTheOriginalAlone() {
        DocumentRecord base = new DocumentRecord("Invoice", List.of("finance"), "Serif", 11);
        DocumentRecord changed = base.withTitle("Other").withTag("paid");
        assertEquals("Invoice", base.title());
        assertEquals(List.of("finance"), base.tags());
        assertEquals(List.of("finance", "paid"), changed.tags());
    }
}
