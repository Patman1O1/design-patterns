package designpatterns.behavioral.chainofresponsibility;

/** ConcreteHandler. */
public class Button extends Widget {
    public Button(Widget parent, Topic topic) { super(parent, topic); }

    @Override
    public String handleHelp() {
        return hasHelp() ? "Button help: " + getTopic() : super.handleHelp();
    }
}
