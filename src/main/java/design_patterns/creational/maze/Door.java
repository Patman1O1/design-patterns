package design_patterns.creational.maze;

/** A door connecting two rooms. */
public class Door implements MapSite, Cloneable {
    private Room room1;
    private Room room2;
    private boolean open;

    public Door() { }

    public Door(Room room1, Room room2) { initialize(room1, room2); }

    /** Used by prototypes to re-initialize a cloned door. */
    public void initialize(Room room1, Room room2) {
        this.room1 = room1;
        this.room2 = room2;
    }

    public Room otherSideFrom(Room room) { return room == room1 ? room2 : room1; }

    public boolean isOpen() { return open; }

    public void setOpen(boolean open) { this.open = open; }

    @Override
    public String enter() { return open ? "You passed through the door" : "The door is closed"; }

    @Override
    public Door clone() {
        try {
            return (Door) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
