package dp.structural.bridge;

/** REFINED ABSTRACTION: a circle, drawn by whatever renderer it was given. */
public class Circle extends Shape {

    private final double radius;

    public Circle(Renderer renderer, double radius) {
        super(renderer);
        this.radius = radius;
    }

    @Override
    public String draw() {
        return renderer.circle(radius);
    }
}
