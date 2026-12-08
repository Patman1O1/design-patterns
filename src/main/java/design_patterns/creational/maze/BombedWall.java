package design_patterns.creational.maze;

/** A wall that can be damaged by a bomb. */
public class BombedWall extends Wall {
    private boolean damaged;

    public boolean isDamaged() { return damaged; }

    public void damage() { damaged = true; }

    @Override
    public String enter() { return damaged ? "You climbed through the rubble" : super.enter(); }

    @Override
    public BombedWall clone() {
        BombedWall copy = (BombedWall) super.clone();
        copy.damaged = false;
        return copy;
    }
}
