package dp.structural.proxy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProxyTest {

    @BeforeEach
    void reset() {
        RealImage.resetLoadCount();
    }

    @Test
    void creatingTheProxyDoesNotLoadTheRealImage() {
        LazyImageProxy proxy = new LazyImageProxy("a.jpg");
        assertFalse(proxy.isLoaded());
        assertEquals(0, RealImage.loadCount());
    }

    @Test
    void firstDisplayLoadsAndLaterOnesReuse() {
        LazyImageProxy proxy = new LazyImageProxy("a.jpg");
        assertEquals("showing a.jpg", proxy.display());
        proxy.display();
        proxy.display();
        assertTrue(proxy.isLoaded());
        assertEquals(1, RealImage.loadCount());
    }

    @Test
    void eagerGalleryLoadsEverythingImmediately() {
        new EagerGallery("a.jpg", "b.jpg", "c.jpg");
        assertEquals(3, RealImage.loadCount());
    }

    @Test
    void dynamicProxyInterceptsEveryCallAndPreservesResult() {
        List<String> log = new ArrayList<>();
        Image logged = LoggingProxy.wrap(new RealImage("x.png"), Image.class, log::add);
        assertEquals("showing x.png", logged.display());
        assertEquals(List.of("-> Image.display()", "<- showing x.png"), log);
    }
}
