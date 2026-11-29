package dp.creational.prototype;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.creational.prototype.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: Object.clone() is a shallow copy ===");
        NaiveDocument original = new NaiveDocument("Invoice", new Style("Serif", 11));
        original.tags().add("finance");
        NaiveDocument clone = original.clone();
        clone.tags().add("draft");
        clone.style().setFont("Mono");
        System.out.println("  clone:    " + clone);
        System.out.println("  original: " + original + "   <-- changed too! tags and style are shared");

        System.out.println();
        System.out.println("=== AFTER: Prototype with a deep copy ===");
        Document template = new Document("Invoice", new Style("Serif", 11));
        template.addTag("finance");
        DocumentRegistry registry = new DocumentRegistry();
        registry.register("invoice", template);

        System.out.println("  (copies below do not load the template again)");
        Document jan = registry.create("invoice");
        Document feb = registry.create("invoice");
        jan.setTitle("Invoice January");
        jan.addTag("draft");
        feb.style().setFont("Mono");
        System.out.println("  jan:      " + jan);
        System.out.println("  feb:      " + feb);
        System.out.println("  template: " + template + "   <-- untouched, copies are independent");

        System.out.println();
        System.out.println("=== MODERN JAVA: immutable record, copy with a change ===");
        DocumentRecord base = new DocumentRecord("Invoice", java.util.List.of("finance"), "Serif", 11);
        DocumentRecord renamed = base.withTitle("Invoice March").withTag("paid");
        System.out.println("  base:    " + base);
        System.out.println("  renamed: " + renamed + "   <-- sharing is safe, nothing can mutate");
    }
}
