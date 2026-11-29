package dp.structural.bridge;

/** REFINED ABSTRACTION: a rectangle, drawn by whatever renderer it was given. */
public class Rectangle extends Shape {

    private final double width;
    private final double height;

    public Rectangle(Renderer renderer, double width, double height) {
        super(renderer);
        this.width = width;
        this.height = height;
    }

    @Override
    public String draw() {
        return renderer.rectangle(width, height);
    }
}
