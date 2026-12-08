# Iterator

**Category:** Behavioral

> Provide a way to access the elements of an aggregate object sequentially without exposing its underlying representation.

Source: [`designpatterns.behavioral.iterator`](../../../src/main/java/designpatterns/behavioral/iterator)

```mermaid
classDiagram
    direction LR
    class Aggregate~T~ {
        <<interface>>
        +createIterator() Iterator~T~
        +count() int
        +get(int) T
    }
    class ItemList~T~ {
        <<ConcreteAggregate>>
        +append(T)
        +createIterator() Iterator~T~
        +createReverseIterator() Iterator~T~
    }
    class Iterator~T~ {
        <<interface>>
        +first()
        +next()
        +isDone() boolean
        +currentItem() T
    }
    class ForwardIterator~T~ {
        -current int
    }
    class ReverseIterator~T~ {
        -current int
    }
    Aggregate <|.. ItemList
    Iterator <|.. ForwardIterator
    Iterator <|.. ReverseIterator
    ItemList ..> ForwardIterator : creates
    ItemList ..> ReverseIterator : creates
    ForwardIterator --> Aggregate
    ReverseIterator --> Aggregate
```

Uses the book's external-iterator interface (first/next/isDone/currentItem) rather than java.util.Iterator, so the participants match the book.
