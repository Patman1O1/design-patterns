package design_patterns.behavioral.memento;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Originator: maintains connections between graphics (connected graphics move
 * together) and can save/restore that state with a memento.
 */
public class ConstraintSolver {
    private final List<Graphic[]> connections = new ArrayList<>();
    private final List<Graphic> graphics = new ArrayList<>();

    public void addGraphic(Graphic graphic) { graphics.add(graphic); }

    public void addConstraint(Graphic start, Graphic end) { connections.add(new Graphic[] {start, end}); }

    /** Propagates a move so that connected graphics follow. */
    public void solve(Graphic moved, Point delta) {
        for (Graphic[] c : connections) {
            if (c[0] == moved) {
                c[1].move(delta);
            }
        }
    }

    public ConstraintSolverMemento createMemento() {
        Map<Graphic, Point> state = new HashMap<>();
        for (Graphic g : graphics) {
            state.put(g, g.getPosition());
        }
        return new ConstraintSolverMemento(state);
    }

    public void setMemento(ConstraintSolverMemento memento) {
        memento.getPositions().forEach(Graphic::setPosition);
    }
}
