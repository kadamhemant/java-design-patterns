package dp.structural.bridge;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BridgeTest {

    private final Renderer vector = new VectorRenderer();
    private final Renderer raster = new RasterRenderer();

    @Test
    void everyShapeWorksWithEveryRenderer() {
        List<Shape> shapes = List.of(
                new Circle(vector, 1), new Circle(raster, 1),
                new Rectangle(vector, 2, 3), new Rectangle(raster, 2, 3));
        assertEquals(4, shapes.size());
        assertTrue(shapes.get(0).draw().startsWith("vector: circle"));
        assertTrue(shapes.get(1).draw().startsWith("raster: circle"));
        assertTrue(shapes.get(2).draw().startsWith("vector: rect"));
        assertTrue(shapes.get(3).draw().startsWith("raster: rect"));
    }

    @Test
    void shapeDelegatesToTheRendererItWasGiven() {
        Renderer fake = new Renderer() {
            @Override public String circle(double radius) { return "fake-circle " + radius; }
            @Override public String rectangle(double width, double height) { return "fake-rect"; }
        };
        assertEquals("fake-circle 7.0", new Circle(fake, 7).draw());
        assertEquals("fake-rect", new Rectangle(fake, 1, 1).draw());
    }

    @Test
    void newRendererNeedsNoChangeToShapes() {
        Renderer ascii = new Renderer() {
            @Override public String circle(double radius) { return "(o)"; }
            @Override public String rectangle(double width, double height) { return "[#]"; }
        };
        assertEquals("(o)", new Circle(ascii, 3).draw());
    }

    @Test
    void recordShapesSwapRendererByCopying() {
        ModernShapes.Circle c = new ModernShapes.Circle(vector, 2);
        ModernShapes.Circle copy = new ModernShapes.Circle(raster, c.radius());
        assertTrue(c.draw().startsWith("vector"));
        assertTrue(copy.draw().startsWith("raster"));
        assertEquals(c.radius(), copy.radius());
    }
}
