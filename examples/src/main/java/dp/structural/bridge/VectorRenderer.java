package dp.structural.bridge;

/** CONCRETE IMPLEMENTOR: resolution-independent output. */
public class VectorRenderer implements Renderer {

    @Override
    public String circle(double radius) {
        return "vector: circle r=" + radius + " as a path";
    }

    @Override
    public String rectangle(double width, double height) {
        return "vector: rect " + width + "x" + height + " as a path";
    }
}
