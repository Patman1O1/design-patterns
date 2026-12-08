package designpatterns.creational;

import static org.junit.jupiter.api.Assertions.*;

import designpatterns.creational.abstractfactory.BombedMazeFactory;
import designpatterns.creational.abstractfactory.EnchantedMazeFactory;
import designpatterns.creational.abstractfactory.MazeFactory;
import designpatterns.creational.builder.CountingMazeBuilder;
import designpatterns.creational.builder.StandardMazeBuilder;
import designpatterns.creational.factorymethod.BombedMazeGame;
import designpatterns.creational.factorymethod.EnchantedMazeGame;
import designpatterns.creational.maze.*;
import designpatterns.creational.prototype.MazePrototypeFactory;
import org.junit.jupiter.api.Test;

class CreationalPatternsTest {

    @Test
    void abstractFactoryProducesConsistentFamilies() {
        var game = new designpatterns.creational.abstractfactory.MazeGame();

        Maze plain = game.createMaze(new MazeFactory());
        assertEquals(Room.class, plain.roomNo(1).getClass());

        Maze enchanted = game.createMaze(new EnchantedMazeFactory());
        assertInstanceOf(EnchantedRoom.class, enchanted.roomNo(1));
        assertInstanceOf(DoorNeedingSpell.class, enchanted.roomNo(1).getSide(Direction.EAST));

        Maze bombed = game.createMaze(new BombedMazeFactory());
        assertInstanceOf(RoomWithABomb.class, bombed.roomNo(2));
        assertInstanceOf(BombedWall.class, bombed.roomNo(2).getSide(Direction.NORTH));
    }

    @Test
    void builderSeparatesConstructionFromRepresentation() {
        var game = new designpatterns.creational.builder.MazeGame();

        Maze maze = game.createMaze(new StandardMazeBuilder());
        assertEquals(2, maze.roomCount());
        Door door = (Door) maze.roomNo(1).getSide(Direction.NORTH);
        assertSame(maze.roomNo(2), door.otherSideFrom(maze.roomNo(1)));

        CountingMazeBuilder counter = new CountingMazeBuilder();
        assertNull(game.createMaze(counter));
        assertEquals(2, counter.getRooms());
        assertEquals(1, counter.getDoors());
    }

    @Test
    void factoryMethodLetsSubclassesChooseProducts() {
        assertEquals(Room.class, new designpatterns.creational.factorymethod.MazeGame()
                .createMaze().roomNo(1).getClass());
        assertInstanceOf(RoomWithABomb.class, new BombedMazeGame().createMaze().roomNo(1));
        assertInstanceOf(EnchantedRoom.class, new EnchantedMazeGame().createMaze().roomNo(1));
    }

    @Test
    void prototypeClonesConfiguredParts() {
        var factory = new MazePrototypeFactory(new Maze(), new BombedWall(), new RoomWithABomb(), new Door());
        Maze maze = new designpatterns.creational.abstractfactory.MazeGame().createMaze(factory);

        Room r1 = maze.roomNo(1);
        Room r2 = maze.roomNo(2);
        assertInstanceOf(RoomWithABomb.class, r1);
        assertEquals(1, r1.getRoomNumber());
        assertEquals(2, r2.getRoomNumber());
        assertNotSame(r1.getSide(Direction.NORTH), r2.getSide(Direction.NORTH));
        assertInstanceOf(BombedWall.class, r1.getSide(Direction.NORTH));
        assertSame(r2, ((Door) r1.getSide(Direction.EAST)).otherSideFrom(r1));
    }

    @Test
    void singletonHasExactlyOneInstance() {
        var a = designpatterns.creational.singleton.MazeFactory.getInstance();
        var b = designpatterns.creational.singleton.MazeFactory.getInstance();
        assertSame(a, b);
        assertEquals(7, a.makeRoom(7).getRoomNumber());
    }
}
