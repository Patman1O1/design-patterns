package design_patterns.behavioral.memento;

import java.util.Map;

/**
 * Memento: stores the solver's internal state. Its state is package-private so
 * only the Originator (ConstraintSolver) can read it, giving caretakers a
 * narrow interface (they can only hold and pass it back).
 */
public final class ConstraintSolverMemento {
    private final Map<Graphic, Point> positions;

    ConstraintSolverMemento(Map<Graphic, Point> positions) { this.positions = Map.copyOf(positions); }

    Map<Graphic, Point> getPositions() { return positions; }
}
