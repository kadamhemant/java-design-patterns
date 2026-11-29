package dp.structural.bridge;

/**
 * Modern Java twist: refined abstractions as records. The renderer is just
 * another record component, so a shape is an immutable value, and
 * {@code with}-style copies swap the renderer without touching the shape.
 */
public interface ModernShapes {

    sealed interface Shape permits Circle, Rect {
        Renderer renderer();

        String draw();
    }

    record Circle(Renderer renderer, double radius) implements Shape {
        @Override
        public String draw() {
            return renderer.circle(radius);
        }
    }

    record Rect(Renderer renderer, double width, double height) implements Shape {
        @Override
        public String draw() {
            return renderer.rectangle(width, height);
        }
    }
}
