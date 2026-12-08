package design_patterns.structural.adapter;

/** Adaptee: an existing toolkit class with an incompatible interface. */
public class TextView {
    private final Point origin;
    private final int width;
    private final int height;
    private final String text;

    public TextView(Point origin, int width, int height, String text) {
        this.origin = origin;
        this.width = width;
        this.height = height;
        this.text = text;
    }

    public Point getOrigin() { return origin; }

    public int getWidth() { return width; }

    public int getHeight() { return height; }

    public boolean isEmpty() { return text == null || text.isEmpty(); }
}
