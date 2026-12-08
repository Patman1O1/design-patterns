package design_patterns.behavioral.mediator;

/** Mediator: defines the interface for communicating with colleague widgets. */
public abstract class DialogDirector {
    public void showDialog() { createWidgets(); }

    public abstract void widgetChanged(Widget widget);

    protected abstract void createWidgets();
}
