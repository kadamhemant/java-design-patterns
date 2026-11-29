package dp.behavioral.visitor;

/** AFTER: a concrete element. {@code accept} does the double dispatch. */
public record Circle(double radius) implements Shape {

    @Override
    public <R> R accept(ShapeVisitor<R> visitor) {
        return visitor.visitCircle(this);
    }
}
