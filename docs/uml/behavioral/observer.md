# Observer

**Category:** Behavioral

> Define a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically.

Source: [`designpatterns.behavioral.observer`](../../../src/main/java/designpatterns/behavioral/observer)

```mermaid
classDiagram
    direction LR
    class Subject {
        <<abstract>>
        -observers List~Observer~
        +attach(Observer)
        +detach(Observer)
        +notifyObservers()
    }
    class Observer {
        <<interface>>
        +update(Subject)
    }
    class ClockTimer {
        <<ConcreteSubject>>
        +getHour() int
        +getMinute() int
        +getSecond() int
        +tick()
    }
    class DigitalClock {
        <<ConcreteObserver>>
        -subject ClockTimer
        +update(Subject)
    }
    class AnalogClock {
        <<ConcreteObserver>>
        -subject ClockTimer
        +update(Subject)
    }
    Subject o-- "*" Observer : observers
    Subject <|-- ClockTimer
    Observer <|.. DigitalClock
    Observer <|.. AnalogClock
    DigitalClock --> ClockTimer : subject
    AnalogClock --> ClockTimer : subject
```

Every tick() notifies all attached clocks, which pull the new time from the ClockTimer.
