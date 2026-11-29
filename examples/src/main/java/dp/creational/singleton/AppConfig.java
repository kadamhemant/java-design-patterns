package dp.creational.singleton;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * AFTER: Singleton via the initialization-on-demand holder idiom.
 *
 * <ul>
 *   <li>The constructor is private, so nobody else can create an instance.</li>
 *   <li>{@link #getInstance()} always returns the same object.</li>
 *   <li>The instance is created lazily, the first time {@code Holder} is loaded.
 *       The JVM guarantees class initialization is thread-safe, so no
 *       {@code synchronized} or {@code volatile} is needed.</li>
 * </ul>
 */
public final class AppConfig {

    private final Map<String, String> settings = new ConcurrentHashMap<>();

    private AppConfig() {
        System.out.println("  [AppConfig] loading settings... (" + System.identityHashCode(this) + ")");
        settings.put("app.name", "Pattern Playground");
        settings.put("app.mode", "development");
    }

    /** Loaded (and the instance created) only when getInstance() is first called. */
    private static final class Holder {
        private static final AppConfig INSTANCE = new AppConfig();
    }

    public static AppConfig getInstance() {
        return Holder.INSTANCE;
    }

    public String get(String key) {
        return settings.get(key);
    }

    public void set(String key, String value) {
        settings.put(key, value);
    }
}
