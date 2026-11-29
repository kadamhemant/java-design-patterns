package dp.structural.flyweight;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * Modern Java twist: a thread-safe flyweight factory. {@code
 * ConcurrentHashMap.computeIfAbsent} runs the creation function at most once
 * per key, even when many threads ask at the same moment.
 *
 * The JDK uses the same idea: {@code Integer.valueOf(int)} caches -128..127
 * and {@code String.intern()} shares string literals.
 */
public class ConcurrentTreeFactory {

    private final ConcurrentMap<String, TreeType> cache = new ConcurrentHashMap<>();

    public TreeType get(String species, String color) {
        return cache.computeIfAbsent(species + "/" + color, k -> TreeType.create(species, color));
    }

    public int typeCount() {
        return cache.size();
    }
}
