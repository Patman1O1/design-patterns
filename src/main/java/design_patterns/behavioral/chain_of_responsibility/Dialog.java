package design_patterns.behavioral.chain_of_responsibility;

/** ConcreteHandler whose successor is an arbitrary HelpHandler (the application). */
public class Dialog extends Widget {
    private final HelpHandler applicationHandler;

    public Dialog(HelpHandler applicationHandler, Topic topic) {
        super(null, topic);
        this.applicationHandler = applicationHandler;
    }

    @Override
    public String handleHelp() {
        if (hasHelp()) {
            return "Dialog help: " + getTopic();
        }
        return applicationHandler != null ? applicationHandler.handleHelp() : super.handleHelp();
    }
}
