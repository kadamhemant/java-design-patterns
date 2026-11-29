package dp.behavioral.visitor;

import java.util.List;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.behavioral.visitor.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: instanceof chains ===");
        BeforeExporter.Shape tri = new BeforeExporter.Triangle(4, 3);
        System.out.println("  area of triangle 4x3: " + BeforeExporter.area(tri)
                + "   <-- wrong (should be 6.0), nobody was warned");

        System.out.println();
        System.out.println("=== AFTER: Visitor ===");
        List<Shape> shapes = List.of(new Circle(1), new Rectangle(2, 3), new Triangle(4, 3));
        AreaVisitor area = new AreaVisitor();
        JsonExportVisitor json = new JsonExportVisitor();
        for (Shape s : shapes) {
            System.out.println("  " + s + "  area=" + s.accept(area));
        }
        for (Shape s : shapes) {
            System.out.println("  " + s.accept(json));
        }
        double total = shapes.stream().mapToDouble(s -> s.accept(area)).sum();
        System.out.println("  total area: " + total + "   <-- two operations, zero edits to the shape classes");

        System.out.println();
        System.out.println("=== MODERN JAVA: sealed interface + switch ===");
        List<ModernShapes.Shape> modern = List.of(
                new ModernShapes.Circle(1), new ModernShapes.Rectangle(2, 3), new ModernShapes.Triangle(4, 3));
        for (ModernShapes.Shape s : modern) {
            System.out.println("  " + ModernShapes.describe(s) + " -> area " + ModernShapes.area(s));
        }
    }
}
