package dp.structural.bridge;

/**
 * ABSTRACTION: what the client sees. It holds a {@link Renderer} (the bridge)
 * and never knows which concrete renderer it is. Shapes and renderers now
 * vary independently.
 */
public abstract class Shape {

    protected final Renderer renderer;

    protected Shape(Renderer renderer) {
        this.renderer = renderer;
    }

    public abstract String draw();
}
