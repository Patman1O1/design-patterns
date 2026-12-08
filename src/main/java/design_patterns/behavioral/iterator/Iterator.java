package design_patterns.behavioral.iterator;

/** Iterator: the interface for accessing and traversing elements (book-style). */
public interface Iterator<T> {
    void first();

    void next();

    boolean isDone();

    T currentItem();
}
