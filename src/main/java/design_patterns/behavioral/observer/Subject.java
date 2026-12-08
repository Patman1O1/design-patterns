package design_patterns.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

/** Subject: knows its observers and notifies them of changes. */
public abstract class Subject {
    private final List<Observer> observers = new ArrayList<>();

    public void attach(Observer observer) { observers.add(observer); }

    public void detach(Observer observer) { observers.remove(observer); }

    public void notifyObservers() {
        for (Observer o : List.copyOf(observers)) {
            o.update(this);
        }
    }
}
