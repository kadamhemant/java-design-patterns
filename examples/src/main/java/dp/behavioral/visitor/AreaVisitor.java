package dp.behavioral.visitor;

/** AFTER: a concrete visitor. A whole new operation, added without touching any shape class. */
public class AreaVisitor implements ShapeVisitor<Double> {

    @Override
    public Double visitCircle(Circle c) {
        return Math.PI * c.radius() * c.radius();
    }

    @Override
    public Double visitRectangle(Rectangle r) {
        return r.width() * r.height();
    }

    @Override
    public Double visitTriangle(Triangle t) {
        return 0.5 * t.base() * t.height();
    }
}
