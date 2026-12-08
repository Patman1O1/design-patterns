package design_patterns.behavioral.chain_of_responsibility;

/** ConcreteHandler at the end of the chain. */
public class Application extends HelpHandler {
    public Application(Topic topic) { super(null, topic); }

    @Override
    public String handleHelp() {
        return hasHelp() ? "Application help: " + getTopic() : super.handleHelp();
    }
}
