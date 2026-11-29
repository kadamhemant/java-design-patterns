package dp.behavioral.visitor;

/**
 * AFTER: the Visitor interface.
 *
 * One {@code visit} method per concrete shape. Adding a shape forces every visitor to
 * implement a new method (compile error otherwise). The generic result type {@code R}
 * lets one visitor return a double and another a String.
 */
public interface ShapeVisitor<R> {

    R visitCircle(Circle circle);

    R visitRectangle(Rectangle rectangle);

    R visitTriangle(Triangle triangle);
}
