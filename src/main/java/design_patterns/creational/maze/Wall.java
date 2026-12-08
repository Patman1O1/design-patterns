package design_patterns.creational.maze;

/** A wall: you cannot walk through it. */
public class Wall implements MapSite, Cloneable {
    @Override
    public String enter() { return "You bumped into a wall"; }

    @Override
    public Wall clone() {
        try {
            return (Wall) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
