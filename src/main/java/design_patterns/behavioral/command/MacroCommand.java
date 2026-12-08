package design_patterns.behavioral.command;

import java.util.ArrayList;
import java.util.List;

/** A composite command that executes a sequence of commands. */
public class MacroCommand implements Command {
    private final List<Command> commands = new ArrayList<>();

    public void add(Command command) { commands.add(command); }

    @Override
    public void execute() { commands.forEach(Command::execute); }

    @Override
    public void unexecute() {
        for (int i = commands.size() - 1; i >= 0; i--) {
            commands.get(i).unexecute();
        }
    }

    @Override
    public boolean isReversible() { return commands.stream().allMatch(Command::isReversible); }
}
