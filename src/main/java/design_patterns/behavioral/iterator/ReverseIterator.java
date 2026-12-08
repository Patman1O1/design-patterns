package design_patterns.behavioral.iterator;

import java.util.NoSuchElementException;

/** ConcreteIterator: traverses an aggregate back to front. */
public class ReverseIterator<T> implements Iterator<T> {
    private final Aggregate<T> aggregate;
    private int current;

    public ReverseIterator(Aggregate<T> aggregate) {
        this.aggregate = aggregate;
        first();
    }

    @Override
    public void first() { current = aggregate.count() - 1; }

    @Override
    public void next() { current--; }

    @Override
    public boolean isDone() { return current < 0; }

    @Override
    public T currentItem() {
        if (isDone()) {
            throw new NoSuchElementException("Iterator out of bounds");
        }
        return aggregate.get(current);
    }
}
