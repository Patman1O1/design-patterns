package design_patterns.behavioral.observer;

/** Observer: the updating interface for objects to be notified of subject changes. */
public interface Observer {
    void update(Subject changedSubject);
}
