package design_patterns.creational.maze;

/** A room that may contain a bomb. */
public class RoomWithABomb extends Room {
    private boolean bombed;

    public RoomWithABomb() { }

    public RoomWithABomb(int roomNumber) { super(roomNumber); }

    public boolean isBombed() { return bombed; }

    public void detonate() { bombed = true; }

    @Override
    public String enter() {
        return bombed ? "Entered bombed-out room " + getRoomNumber() : "Entered room " + getRoomNumber() + " (tick, tick...)";
    }

    @Override
    public RoomWithABomb clone() {
        RoomWithABomb copy = (RoomWithABomb) super.clone();
        copy.bombed = false;
        return copy;
    }
}
