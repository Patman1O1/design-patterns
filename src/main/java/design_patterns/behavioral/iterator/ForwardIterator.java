package design_patterns.behavioral.iterator;

import java.util.NoSuchElementException;

/** ConcreteIterator: traverses an aggregate front to back. */
public class ForwardIterator<T> implements Iterator<T> {
    private final Aggregate<T> aggregate;
    private int current;

    public ForwardIterator(Aggregate<T> aggregate) { this.aggregate = aggregate; }

    @Override
    public void first() { current = 0; }

    @Override
    public void next() { current++; }

    @Override
    public boolean isDone() { return current >= aggregate.count(); }

    @Override
    public T currentItem() {
        if (isDone()) {
            throw new NoSuchElementException("Iterator out of bounds");
        }
        return aggregate.get(current);
    }
}
