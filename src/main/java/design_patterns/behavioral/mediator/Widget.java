package design_patterns.behavioral.mediator;

/** Colleague: knows its director and tells it whenever it changes. */
public abstract class Widget {
    private final DialogDirector director;

    protected Widget(DialogDirector director) { this.director = director; }

    public void changed() { director.widgetChanged(this); }
}
