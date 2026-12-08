package design_patterns.creational.factory_method;

import design_patterns.creational.maze.Door;
import design_patterns.creational.maze.DoorNeedingSpell;
import design_patterns.creational.maze.EnchantedRoom;
import design_patterns.creational.maze.Room;
import design_patterns.creational.maze.Spell;

/** ConcreteCreator: overrides factory methods to return enchanted products. */
public class EnchantedMazeGame extends MazeGame {
    @Override
    protected Room makeRoom(int n) { return new EnchantedRoom(n, castSpell()); }

    @Override
    protected Door makeDoor(Room r1, Room r2) { return new DoorNeedingSpell(r1, r2); }

    protected Spell castSpell() { return new Spell("abracadabra"); }
}
