package dp.creational.singleton;

import java.util.HashMap;
import java.util.Map;

/**
 * BEFORE: the problem.
 *
 * A plain class that represents "the application configuration". Nothing stops
 * different parts of the program from each calling {@code new NaiveConfig()}, so
 * every caller gets its own copy: expensive loading is repeated and a change made
 * through one copy is invisible to everyone else.
 */
public class NaiveConfig {

    private final Map<String, String> settings = new HashMap<>();

    public NaiveConfig() {
        // Imagine this reads files / environment variables: slow, and done per instance.
        System.out.println("  [NaiveConfig] loading settings... (" + System.identityHashCode(this) + ")");
        settings.put("app.name", "Pattern Playground");
        settings.put("app.mode", "development");
    }

    public String get(String key) {
        return settings.get(key);
    }

    public void set(String key, String value) {
        settings.put(key, value);
    }
}
