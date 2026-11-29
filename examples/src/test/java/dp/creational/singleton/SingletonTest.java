package dp.creational.singleton;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;

class SingletonTest {

    @Test
    void naiveClassGivesDifferentInstances() {
        assertNotSame(new NaiveConfig(), new NaiveConfig());
    }

    @Test
    void getInstanceReturnsTheSameObject() {
        assertSame(AppConfig.getInstance(), AppConfig.getInstance());
    }

    @Test
    void stateIsSharedBetweenCallers() {
        AppConfig.getInstance().set("test.key", "value");
        assertEquals("value", AppConfig.getInstance().get("test.key"));
    }

    @Test
    void concurrentAccessStillYieldsOneInstance() throws Exception {
        int threads = 32;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch startGun = new CountDownLatch(1);
        List<Future<AppConfig>> futures = new ArrayList<>();

        for (int i = 0; i < threads; i++) {
            futures.add(pool.submit(() -> {
                startGun.await(); // release all threads at the same moment
                return AppConfig.getInstance();
            }));
        }
        startGun.countDown();

        Set<AppConfig> distinct = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Future<AppConfig> f : futures) {
            distinct.add(f.get(5, TimeUnit.SECONDS));
        }
        pool.shutdown();
        assertTrue(pool.awaitTermination(5, TimeUnit.SECONDS));

        assertEquals(1, distinct.size(), "all threads must see the same instance");
    }

    @Test
    void enumSingletonIsSharedToo() {
        EnumConfig.INSTANCE.set("enum.key", "v");
        assertSame(EnumConfig.valueOf("INSTANCE"), EnumConfig.INSTANCE);
        assertEquals("v", EnumConfig.INSTANCE.get("enum.key"));
    }
}
