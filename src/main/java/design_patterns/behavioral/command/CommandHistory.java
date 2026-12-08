package design_patterns.behavioral.command;

import java.util.ArrayDeque;
import java.util.Deque;

/** Keeps executed reversible commands so they can be undone and redone. */
public class CommandHistory {
    private final Deque<Command> undoStack = new ArrayDeque<>();
    private final Deque<Command> redoStack = new ArrayDeque<>();

    public void record(Command command) {
        if (command.isReversible()) {
            undoStack.push(command);
            redoStack.clear();
        }
    }

    public boolean undo() {
        if (undoStack.isEmpty()) {
            return false;
        }
        Command command = undoStack.pop();
        command.unexecute();
        redoStack.push(command);
        return true;
    }

    public boolean redo() {
        if (redoStack.isEmpty()) {
            return false;
        }
        Command command = redoStack.pop();
        command.execute();
        undoStack.push(command);
        return true;
    }
}
