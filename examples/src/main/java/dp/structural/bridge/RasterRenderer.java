package dp.structural.bridge;

/** CONCRETE IMPLEMENTOR: pixel output. */
public class RasterRenderer implements Renderer {

    @Override
    public String circle(double radius) {
        return "raster: circle r=" + radius + " as pixels";
    }

    @Override
    public String rectangle(double width, double height) {
        return "raster: rect " + width + "x" + height + " as pixels";
    }
}
