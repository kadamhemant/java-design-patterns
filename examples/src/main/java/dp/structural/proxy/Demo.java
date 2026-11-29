package dp.structural.proxy;

/**
 * Client: eager loading vs a lazy proxy, then a dynamic proxy.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.structural.proxy.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: eager gallery loads every photo up front ===");
        RealImage.resetLoadCount();
        EagerGallery eager = new EagerGallery("a.jpg", "b.jpg", "c.jpg");
        System.out.println("  user opened the page, loads so far: " + RealImage.loadCount() + "   <-- 3 loads, nothing viewed yet");
        System.out.println("  " + eager.show(0));

        System.out.println();
        System.out.println("=== AFTER: Virtual proxy, load on first use ===");
        RealImage.resetLoadCount();
        Image[] gallery = {new LazyImageProxy("a.jpg"), new LazyImageProxy("b.jpg"), new LazyImageProxy("c.jpg")};
        System.out.println("  user opened the page, loads so far: " + RealImage.loadCount() + "   <-- nothing loaded yet");
        System.out.println("  " + gallery[0].display());
        System.out.println("  " + gallery[0].display() + "   <-- second view: no reload");
        System.out.println("  loads so far: " + RealImage.loadCount() + "   <-- only the viewed image");

        System.out.println();
        System.out.println("=== MODERN JAVA: java.lang.reflect.Proxy (dynamic proxy) ===");
        Image logged = LoggingProxy.wrap(new LazyImageProxy("d.jpg"), Image.class, msg -> System.out.println("  [log] " + msg));
        logged.display();
    }
}
