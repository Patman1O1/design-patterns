package design_patterns.structural.adapter;

/**
 * Class adapter: inherits the Adaptee's implementation and implements the
 * Target interface.
 */
public class TextShape extends TextView implements Shape {
    public TextShape(Point origin, int width, int height, String text) {
        super(origin, width, height, text);
    }

    @Override
    public Point[] boundingBox() {
        Point bottomLeft = getOrigin();
        Point topRight = new Point(bottomLeft.x() + getWidth(), bottomLeft.y() + getHeight());
        return new Point[] {bottomLeft, topRight};
    }

    @Override
    public Manipulator createManipulator() { return new TextManipulator(this); }
}
