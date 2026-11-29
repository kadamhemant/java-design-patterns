package dp.structural.bridge;

/**
 * IMPLEMENTOR: the low-level drawing API. This is the "bridge" target: shapes
 * hold a reference to it and delegate the actual rendering.
 */
public interface Renderer {

    String circle(double radius);

    String rectangle(double width, double height);
}
