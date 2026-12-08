package design_patterns.behavioral.chain_of_responsibility;

/** ConcreteHandler. */
public class Button extends Widget {
    public Button(Widget parent, Topic topic) { super(parent, topic); }

    @Override
    public String handleHelp() {
        return hasHelp() ? "Button help: " + getTopic() : super.handleHelp();
    }
}
