package design_patterns.behavioral.memento;

public record Point(int x, int y) {
    public Point plus(Point delta) { return new Point(x + delta.x, y + delta.y); }
}
