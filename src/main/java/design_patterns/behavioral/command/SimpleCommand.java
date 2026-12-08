package design_patterns.behavioral.command;

/** ConcreteCommand for simple, non-undoable actions bound to a receiver. */
public class SimpleCommand implements Command {
    private final Runnable action;

    public SimpleCommand(Runnable action) { this.action = action; }

    @Override
    public void execute() { action.run(); }

    @Override
    public boolean isReversible() { return false; }
}
