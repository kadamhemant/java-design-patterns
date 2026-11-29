package dp.behavioral.visitor;

/**
 * Modern Java twist: a sealed interface plus a pattern-matching {@code switch} gives the
 * Visitor's guarantee without the visitor classes. The compiler checks the switch is
 * exhaustive, so a new shape is a compile error everywhere it is not handled. Trade-off:
 * the set of shapes is closed, and a switch lives in one function rather than in an object.
 */
public final class ModernShapes {

    private ModernShapes() {}

    public sealed interface Shape permits Circle, Rectangle, Triangle {}

    public record Circle(double radius) implements Shape {}

    public record Rectangle(double width, double height) implements Shape {}

    public record Triangle(double base, double height) implements Shape {}

    public static double area(Shape shape) {
        return switch (shape) {
            case Circle c -> Math.PI * c.radius() * c.radius();
            case Rectangle r -> r.width() * r.height();
            case Triangle t -> 0.5 * t.base() * t.height();
        };                                                    // no default: exhaustive
    }

    public static String describe(Shape shape) {
        return switch (shape) {
            case Circle c -> "circle r=" + c.radius();
            case Rectangle r -> "rectangle " + r.width() + "x" + r.height();
            case Triangle t -> "triangle b=" + t.base() + " h=" + t.height();
        };
    }
}
