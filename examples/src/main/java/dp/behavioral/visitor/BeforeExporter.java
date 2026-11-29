package dp.behavioral.visitor;

/**
 * BEFORE: the problem.
 *
 * Each new operation (area, JSON export, ...) is another instanceof/cast chain, and the
 * compiler cannot tell you when a new shape type is forgotten: it silently falls into
 * the default branch. The alternative, putting every operation inside every shape,
 * bloats the shape classes with unrelated code.
 */
public class BeforeExporter {

    public interface Shape {}

    public record Circle(double radius) implements Shape {}

    public record Rectangle(double width, double height) implements Shape {}

    public record Triangle(double base, double height) implements Shape {}   // new type...

    public static double area(Shape shape) {
        if (shape instanceof Circle c) {
            return Math.PI * c.radius() * c.radius();
        } else if (shape instanceof Rectangle r) {
            return r.width() * r.height();
        }
        return 0;   // ...silently returns 0 for Triangle, nobody is warned
    }
}
