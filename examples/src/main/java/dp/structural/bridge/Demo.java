package dp.structural.bridge;

import java.util.List;

/**
 * Client: any shape can be combined with any renderer at runtime.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.structural.bridge.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: a class per (shape, renderer) pair ===");
        System.out.println("  " + new BeforeShapes.VectorCircle().draw());
        System.out.println("  " + new BeforeShapes.RasterSquare().draw() + "   <-- 4 classes now; M x N as you grow");

        System.out.println();
        System.out.println("=== AFTER: Bridge, 2 shapes + 2 renderers = 4 classes, any combination ===");
        Renderer vector = new VectorRenderer();
        Renderer raster = new RasterRenderer();
        List<Shape> shapes = List.of(
                new Circle(vector, 5), new Circle(raster, 5),
                new Rectangle(vector, 4, 3), new Rectangle(raster, 4, 3));
        shapes.forEach(s -> System.out.println("  " + s.draw()));
        System.out.println("  <-- add Triangle: 1 class. Add SVG: 1 class. Not M x N.");

        System.out.println();
        System.out.println("=== MODERN JAVA: records, swap the renderer by copying ===");
        ModernShapes.Circle c = new ModernShapes.Circle(vector, 2);
        System.out.println("  " + c.draw());
        System.out.println("  " + new ModernShapes.Circle(raster, c.radius()).draw());
    }
}
