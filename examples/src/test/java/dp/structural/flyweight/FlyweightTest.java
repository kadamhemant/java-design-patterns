package dp.structural.flyweight;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

class FlyweightTest {

    @Test
    void sameKeyReturnsTheSameSharedObject() {
        TreeFactory f = new TreeFactory();
        assertSame(f.get("Oak", "green"), f.get("Oak", "green"));
        assertNotSame(f.get("Oak", "green"), f.get("Pine", "green"));
    }

    @Test
    void manyTreesShareFewTypes() {
        TreeFactory f = new TreeFactory();
        List<Tree> forest = new ArrayList<>();
        for (int i = 0; i < 5_000; i++) {
            forest.add(new Tree(i, i, f.get(i % 2 == 0 ? "Oak" : "Pine", "green")));
        }
        assertEquals(5_000, forest.size());
        assertEquals(2, f.typeCount());
        assertEquals(2L * TreeType.TEXTURE_BYTES, f.textureBytesHeld());
    }

    @Test
    void extrinsicStateStaysPerTree() {
        TreeFactory f = new TreeFactory();
        Tree a = new Tree(1, 2, f.get("Oak", "green"));
        Tree b = new Tree(30, 40, f.get("Oak", "green"));
        assertSame(a.type(), b.type());
        assertEquals("Oak (green) at 1,2", a.draw());
        assertEquals("Oak (green) at 30,40", b.draw());
    }

    @Test
    void beforeVersionDuplicatesTheTexture() {
        BeforeTree a = new BeforeTree(0, 0, "Oak", "green");
        BeforeTree b = new BeforeTree(1, 1, "Oak", "green");
        assertEquals(a.textureBytes() + b.textureBytes(), 2 * BeforeTree.TEXTURE_BYTES);
    }

    @Test
    void concurrentFactoryCreatesEachTypeOnce() throws Exception {
        ConcurrentTreeFactory f = new ConcurrentTreeFactory();
        ExecutorService pool = Executors.newFixedThreadPool(16);
        List<Future<TreeType>> futures = new ArrayList<>();
        for (int i = 0; i < 64; i++) {
            futures.add(pool.submit(() -> f.get("Oak", "green")));
        }
        Set<TreeType> distinct = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Future<TreeType> fut : futures) {
            distinct.add(fut.get(5, TimeUnit.SECONDS));
        }
        pool.shutdown();
        assertTrue(pool.awaitTermination(5, TimeUnit.SECONDS));
        assertEquals(1, distinct.size());
        assertEquals(1, f.typeCount());
    }
}
