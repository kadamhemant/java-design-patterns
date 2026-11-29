package dp.structural.flyweight;

import java.util.HashMap;
import java.util.Map;

/**
 * FLYWEIGHT FACTORY: hands out shared {@link TreeType}s. Clients never call
 * {@code new TreeType}; they ask the factory, which reuses an existing one
 * whenever the species and color were already requested.
 */
public class TreeFactory {

    private final Map<String, TreeType> cache = new HashMap<>();

    public TreeType get(String species, String color) {
        return cache.computeIfAbsent(species + "/" + color, k -> TreeType.create(species, color));
    }

    public int typeCount() {
        return cache.size();
    }

    public long textureBytesHeld() {
        return cache.values().stream().mapToLong(t -> t.texture().length).sum();
    }
}
