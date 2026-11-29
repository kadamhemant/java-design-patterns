package dp.behavioral.visitor;

/** AFTER: a second visitor with a different result type (String), again without editing shapes. */
public class JsonExportVisitor implements ShapeVisitor<String> {

    @Override
    public String visitCircle(Circle c) {
        return "{\"type\":\"circle\",\"radius\":" + c.radius() + "}";
    }

    @Override
    public String visitRectangle(Rectangle r) {
        return "{\"type\":\"rectangle\",\"width\":" + r.width() + ",\"height\":" + r.height() + "}";
    }

    @Override
    public String visitTriangle(Triangle t) {
        return "{\"type\":\"triangle\",\"base\":" + t.base() + ",\"height\":" + t.height() + "}";
    }
}
