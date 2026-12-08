package design_patterns.behavioral.iterator;

import java.util.ArrayList;
import java.util.List;

/** ConcreteAggregate: a simple list whose representation is hidden from clients. */
public class ItemList<T> implements Aggregate<T> {
    private final List<T> items = new ArrayList<>();

    public void append(T item) { items.add(item); }

    @Override
    public int count() { return items.size(); }

    @Override
    public T get(int index) { return items.get(index); }

    @Override
    public Iterator<T> createIterator() { return new ForwardIterator<>(this); }

    public Iterator<T> createReverseIterator() { return new ReverseIterator<>(this); }
}
