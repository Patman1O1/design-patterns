package design_patterns.structural.adapter;

/** Manipulator for text shapes. */
public class TextManipulator implements Manipulator {
    private final Shape shape;

    public TextManipulator(Shape shape) { this.shape = shape; }

    @Override
    public String drag(int dx, int dy) {
        Point bottomLeft = shape.boundingBox()[0];
        return "Moved text from " + bottomLeft + " by (" + dx + ", " + dy + ")";
    }
}
