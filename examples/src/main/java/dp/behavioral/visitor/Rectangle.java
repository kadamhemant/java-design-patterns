package dp.behavioral.visitor;

/** AFTER: a concrete element. */
public record Rectangle(double width, double height) implements Shape {

    @Override
    public <R> R accept(ShapeVisitor<R> visitor) {
        return visitor.visitRectangle(this);
    }
}
