package design_patterns.structural.adapter;

/** Object adapter: composes an Adaptee instance and implements the Target interface. */
public class TextShapeObjectAdapter implements Shape {
    private final TextView text;

    public TextShapeObjectAdapter(TextView text) { this.text = text; }

    @Override
    public Point[] boundingBox() {
        Point bottomLeft = text.getOrigin();
        Point topRight = new Point(bottomLeft.x() + text.getWidth(), bottomLeft.y() + text.getHeight());
        return new Point[] {bottomLeft, topRight};
    }

    public boolean isEmpty() { return text.isEmpty(); }

    @Override
    public Manipulator createManipulator() { return new TextManipulator(this); }
}
