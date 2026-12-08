package designpatterns.creational.maze;

/** Common abstraction for all components of a maze (rooms, walls, doors). */
public interface MapSite {
    /** Enter this site and describe what happened. */
    String enter();
}
