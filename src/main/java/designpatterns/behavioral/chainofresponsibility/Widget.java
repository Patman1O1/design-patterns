package designpatterns.behavioral.chainofresponsibility;

/** Abstract widget: its parent widget is its successor in the chain. */
public abstract class Widget extends HelpHandler {
    protected Widget(Widget parent, Topic topic) { super(parent, topic); }
}
