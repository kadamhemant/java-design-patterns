package dp.creational.prototype;

import java.util.HashMap;
import java.util.Map;

/**
 * AFTER (Prototype registry): keeps ready-made prototypes by name and hands out copies.
 *
 * Callers say "give me a new invoice", not "construct an Invoice": the registry copies
 * a prototype that was prepared once, however complex or slow it was to set up.
 */
public class DocumentRegistry {

    private final Map<String, Document> prototypes = new HashMap<>();

    public void register(String name, Document prototype) {
        prototypes.put(name, prototype);
    }

    public Document create(String name) {
        Document prototype = prototypes.get(name);
        if (prototype == null) {
            throw new IllegalArgumentException("No prototype named " + name);
        }
        return prototype.copy();
    }
}
