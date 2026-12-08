# Memento

**Category:** Behavioral

> Without violating encapsulation, capture and externalize an object's internal state so that the object can be restored to this state later.

Source: [`designpatterns.behavioral.memento`](../../../src/main/java/designpatterns/behavioral/memento)

```mermaid
classDiagram
    direction LR
    class ConstraintSolver {
        <<Originator>>
        +addConstraint(Graphic, Graphic)
        +solve(Graphic, Point)
        +createMemento() ConstraintSolverMemento
        +setMemento(ConstraintSolverMemento)
    }
    class ConstraintSolverMemento {
        <<Memento>>
        ~positions Map~Graphic, Point~
    }
    class MoveCommand {
        <<Caretaker>>
        -state ConstraintSolverMemento
        +execute()
        +unexecute()
    }
    class Graphic {
        -position Point
        +move(Point)
    }
    MoveCommand --> ConstraintSolver
    MoveCommand o-- ConstraintSolverMemento : state
    ConstraintSolver ..> ConstraintSolverMemento : creates
    ConstraintSolver o-- "*" Graphic
```

The memento's state is package-private, giving the Caretaker (MoveCommand) a narrow interface and the Originator a wide one. This is Java's closest match to the book's C++ friend approach.
