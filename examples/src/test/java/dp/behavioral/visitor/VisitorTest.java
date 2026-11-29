package dp.behavioral.visitor;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class VisitorTest {

    private static final double EPS = 1e-9;

    @Test
    void areaVisitorComputesEveryShape() {
        AreaVisitor v = new AreaVisitor();
        assertEquals(Math.PI, new Circle(1).accept(v), EPS);
        assertEquals(6.0, new Rectangle(2, 3).accept(v), EPS);
        assertEquals(6.0, new Triangle(4, 3).accept(v), EPS);
    }

    @Test
    void differentVisitorsGiveDifferentResultTypesOverTheSameElements() {
        List<Shape> shapes = List.of(new Circle(1), new Rectangle(2, 3));
        List<String> json = shapes.stream().map(s -> s.accept(new JsonExportVisitor())).toList();
        assertEquals("{\"type\":\"circle\",\"radius\":1.0}", json.get(0));
        assertEquals("{\"type\":\"rectangle\",\"width\":2.0,\"height\":3.0}", json.get(1));
    }

    @Test
    void sealedSwitchAgreesWithTheVisitor() {
        assertEquals(6.0, ModernShapes.area(new ModernShapes.Rectangle(2, 3)), EPS);
        assertEquals(6.0, ModernShapes.area(new ModernShapes.Triangle(4, 3)), EPS);
        assertEquals("circle r=2.0", ModernShapes.describe(new ModernShapes.Circle(2)));
    }

    @Test
    void beforeVersionSilentlyMishandlesNewShapes() {
        assertEquals(0.0, BeforeExporter.area(new BeforeExporter.Triangle(4, 3)), EPS);
    }
}
