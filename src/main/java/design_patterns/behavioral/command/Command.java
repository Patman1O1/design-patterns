package design_patterns.behavioral.command;

/** Command: declares an interface for executing (and undoing) an operation. */
public interface Command {
    void execute();

    default void unexecute() { }

    default boolean isReversible() { return true; }
}
