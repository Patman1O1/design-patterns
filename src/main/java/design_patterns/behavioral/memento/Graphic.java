package design_patterns.behavioral.memento;

/** A graphic in a drawing editor. */
public class Graphic {
    private final String name;
    private Point position;

    public Graphic(String name, Point position) {
        this.name = name;
        this.position = position;
    }

    public String getName() { return name; }

    public Point getPosition() { return position; }

    void setPosition(Point position) { this.position = position; }

    public void move(Point delta) { position = position.plus(delta); }
}
