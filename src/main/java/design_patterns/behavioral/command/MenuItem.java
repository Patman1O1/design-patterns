package design_patterns.behavioral.command;

/** Invoker: asks its command to carry out the request when clicked. */
public class MenuItem {
    private final String label;
    private final Command command;
    private final CommandHistory history;

    public MenuItem(String label, Command command, CommandHistory history) {
        this.label = label;
        this.command = command;
        this.history = history;
    }

    public String getLabel() { return label; }

    public void clicked() {
        command.execute();
        history.record(command);
    }
}
