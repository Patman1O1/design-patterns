package design_patterns.behavioral.chain_of_responsibility;

/** Handler: handles help requests or forwards them to its successor. */
public class HelpHandler {
    private final HelpHandler successor;
    private final Topic topic;

    public HelpHandler(HelpHandler successor, Topic topic) {
        this.successor = successor;
        this.topic = topic;
    }

    public boolean hasHelp() { return topic != Topic.NO_HELP_TOPIC; }

    public Topic getTopic() { return topic; }

    public String handleHelp() {
        if (successor != null) {
            return successor.handleHelp();
        }
        return "No help available";
    }
}
