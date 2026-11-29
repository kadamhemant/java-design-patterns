package dp.behavioral.visitor;

/** AFTER: the Element interface. Its single method lets a visitor in. */
public interface Shape {

    <R> R accept(ShapeVisitor<R> visitor);
}
