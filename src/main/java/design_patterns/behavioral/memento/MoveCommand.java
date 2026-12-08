package design_patterns.behavioral.memento;

/** Caretaker: keeps the memento so the move can be undone. */
public class MoveCommand {
    private final ConstraintSolver solver;
    private final Graphic target;
    private final Point delta;
    private ConstraintSolverMemento state;

    public MoveCommand(ConstraintSolver solver, Graphic target, Point delta) {
        this.solver = solver;
        this.target = target;
        this.delta = delta;
    }

    public void execute() {
        state = solver.createMemento();
        target.move(delta);
        solver.solve(target, delta);
    }

    public void unexecute() {
        if (state != null) {
            solver.setMemento(state);
        }
    }
}
