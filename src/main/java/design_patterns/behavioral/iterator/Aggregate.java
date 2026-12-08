package design_patterns.behavioral.iterator;

/** Aggregate: declares a factory method for creating an Iterator. */
public interface Aggregate<T> {
    Iterator<T> createIterator();

    int count();

    T get(int index);
}
