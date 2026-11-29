package dp.creational.singleton;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Modern Java twist: an enum with a single constant is a Singleton.
 *
 * The JVM guarantees exactly one instance, creation is thread-safe, and (unlike a
 * class with a private constructor) it cannot be duplicated through reflection or
 * Java serialization. This is the approach recommended in <em>Effective Java</em>.
 * Trade-off: it cannot extend another class, and it is created eagerly at class load.
 */
public enum EnumConfig {
    INSTANCE;

    private final Map<String, String> settings = new ConcurrentHashMap<>();

    EnumConfig() {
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
