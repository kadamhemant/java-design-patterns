package dp.structural.bridge;

/**
 * BEFORE: inheritance along TWO dimensions at once (shape x rendering style).
 *
 * 2 shapes x 2 renderers = 4 classes. Add Triangle and you need 2 more; add
 * an SVG renderer and you need 3 more. The class count is a product, M x N.
 */
public class BeforeShapes {

    public static class VectorCircle {
        public String draw() { return "vector: circle as a path"; }
    }

    public static class RasterCircle {
        public String draw() { return "raster: circle as pixels"; }
    }

    public static class VectorSquare {
        public String draw() { return "vector: square as a path"; }
    }

    public static class RasterSquare {
        public String draw() { return "raster: square as pixels"; }
    }
}
