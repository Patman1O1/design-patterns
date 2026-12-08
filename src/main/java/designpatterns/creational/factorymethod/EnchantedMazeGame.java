package designpatterns.creational.factorymethod;

import designpatterns.creational.maze.Door;
import designpatterns.creational.maze.DoorNeedingSpell;
import designpatterns.creational.maze.EnchantedRoom;
import designpatterns.creational.maze.Room;
import designpatterns.creational.maze.Spell;

/** ConcreteCreator: overrides factory methods to return enchanted products. */
public class EnchantedMazeGame extends MazeGame {
    @Override
    protected Room makeRoom(int n) { return new EnchantedRoom(n, castSpell()); }

    @Override
    protected Door makeDoor(Room r1, Room r2) { return new DoorNeedingSpell(r1, r2); }

    protected Spell castSpell() { return new Spell("abracadabra"); }
}
