package design_patterns.behavioral;

import static org.junit.jupiter.api.Assertions.*;

import design_patterns.behavioral.chain_of_responsibility.Application;
import design_patterns.behavioral.chain_of_responsibility.Button;
import design_patterns.behavioral.chain_of_responsibility.Dialog;
import design_patterns.behavioral.chain_of_responsibility.Topic;
import design_patterns.behavioral.command.*;
import design_patterns.behavioral.interpreter.*;
import design_patterns.behavioral.iterator.ItemList;
import design_patterns.behavioral.iterator.Iterator;
import design_patterns.behavioral.mediator.FontDialogDirector;
import design_patterns.behavioral.memento.ConstraintSolver;
import design_patterns.behavioral.memento.Graphic;
import design_patterns.behavioral.memento.MoveCommand;
import design_patterns.behavioral.memento.Point;
import design_patterns.behavioral.observer.AnalogClock;
import design_patterns.behavioral.observer.ClockTimer;
import design_patterns.behavioral.observer.DigitalClock;
import design_patterns.behavioral.state.TCPConnection;
import design_patterns.behavioral.state.TCPEstablished;
import design_patterns.behavioral.state.TCPListen;
import design_patterns.behavioral.strategy.*;
import design_patterns.behavioral.template_method.ImageView;
import design_patterns.behavioral.template_method.TextView;
import design_patterns.behavioral.visitor.Card;
import design_patterns.behavioral.visitor.Chassis;
import design_patterns.behavioral.visitor.FloppyDisk;
import design_patterns.behavioral.visitor.InventoryVisitor;
import design_patterns.behavioral.visitor.PricingVisitor;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class BehavioralPatternsTest {

    @Test
    void chainPassesRequestUntilSomeoneHandlesIt() {
        Application app = new Application(Topic.APPLICATION);
        Dialog dialog = new Dialog(app, Topic.PRINT);
        Button withHelp = new Button(dialog, Topic.PAPER_ORIENTATION);
        Button withoutHelp = new Button(dialog, Topic.NO_HELP_TOPIC);

        assertEquals("Button help: PAPER_ORIENTATION", withHelp.handleHelp());
        assertEquals("Dialog help: PRINT", withoutHelp.handleHelp());
        assertEquals("Application help: APPLICATION", new Dialog(app, Topic.NO_HELP_TOPIC).handleHelp());
        assertEquals("No help available", new Application(Topic.NO_HELP_TOPIC).handleHelp());
    }

    @Test
    void commandsCanBeExecutedUndoneAndRedone() {
        Document doc = new Document();
        CommandHistory history = new CommandHistory();
        MacroCommand macro = new MacroCommand();
        macro.add(new PasteCommand(doc, "Hello"));
        macro.add(new PasteCommand(doc, ", world"));
        MenuItem paste = new MenuItem("Paste twice", macro, history);

        paste.clicked();
        assertEquals("Hello, world", doc.getText());
        assertTrue(history.undo());
        assertEquals("", doc.getText());
        assertTrue(history.redo());
        assertEquals("Hello, world", doc.getText());

        int[] counter = {0};
        new MenuItem("Count", new SimpleCommand(() -> counter[0]++), history).clicked();
        assertEquals(1, counter[0]);
    }

    @Test
    void interpreterEvaluatesBooleanExpressions() {
        VariableExp x = new VariableExp("X");
        VariableExp y = new VariableExp("Y");
        // (true and x) or (y and (not x))
        BooleanExp expression = new OrExp(new AndExp(new Constant(true), x), new AndExp(y, new NotExp(x)));

        Context context = new Context();
        context.assign(x, false);
        context.assign(y, true);
        assertTrue(expression.evaluate(context));

        BooleanExp replaced = expression.replace("Y", new NotExp(new VariableExp("Z")));
        context.assign(new VariableExp("Z"), true);
        assertFalse(replaced.evaluate(context));
    }

    @Test
    void iteratorsTraverseWithoutExposingRepresentation() {
        ItemList<String> list = new ItemList<>();
        List.of("a", "b", "c").forEach(list::append);

        assertEquals(List.of("a", "b", "c"), drain(list.createIterator()));
        assertEquals(List.of("c", "b", "a"), drain(list.createReverseIterator()));
    }

    private static <T> List<T> drain(Iterator<T> it) {
        List<T> out = new ArrayList<>();
        for (it.first(); !it.isDone(); it.next()) {
            out.add(it.currentItem());
        }
        return out;
    }

    @Test
    void mediatorCoordinatesWidgets() {
        FontDialogDirector director = new FontDialogDirector();
        director.showDialog();
        assertFalse(director.getOk().isEnabled());

        director.getFontList().select("Courier");
        assertEquals("Courier", director.getFontName().getText());
        assertTrue(director.getOk().isEnabled());

        director.getOk().press();
        assertEquals("Applied font Courier", director.getResult());

        director.getFontName().type("  ");
        assertFalse(director.getOk().isEnabled());
    }

    @Test
    void mementoRestoresOriginatorState() {
        ConstraintSolver solver = new ConstraintSolver();
        Graphic box = new Graphic("box", new Point(0, 0));
        Graphic label = new Graphic("label", new Point(0, 10));
        solver.addGraphic(box);
        solver.addGraphic(label);
        solver.addConstraint(box, label);

        MoveCommand move = new MoveCommand(solver, box, new Point(5, 5));
        move.execute();
        assertEquals(new Point(5, 5), box.getPosition());
        assertEquals(new Point(5, 15), label.getPosition());

        move.unexecute();
        assertEquals(new Point(0, 0), box.getPosition());
        assertEquals(new Point(0, 10), label.getPosition());
    }

    @Test
    void observersAreNotifiedOfChanges() {
        ClockTimer timer = new ClockTimer();
        DigitalClock digital = new DigitalClock(timer);
        AnalogClock analog = new AnalogClock(timer);

        timer.setTime(3, 30, 59);
        timer.tick();
        assertEquals("03:31:00", digital.getDisplay());
        assertEquals(186.0, analog.getMinuteHand(), 0.001);
        assertEquals(105.5, analog.getHourHand(), 0.001);
    }

    @Test
    void stateChangesConnectionBehaviour() {
        TCPConnection connection = new TCPConnection();
        assertEquals("transmit ignored in CLOSED", connection.transmit("data"));

        connection.passiveOpen();
        assertSame(TCPListen.INSTANCE, connection.getState());
        connection.acknowledge();
        assertSame(TCPEstablished.INSTANCE, connection.getState());
        assertEquals("Sent: data", connection.transmit("data"));
        connection.close();
        assertEquals("CLOSED", connection.getState().name());
    }

    @Test
    void strategiesAreInterchangeable() {
        Composition composition = new Composition(new SimpleCompositor(), 10);
        for (String w : "aaa bb cc ddddd".split(" ")) {
            composition.add(w);
        }
        assertEquals(List.of("aaa bb cc", "ddddd"), composition.repair());

        composition.setCompositor(new ArrayCompositor(2));
        assertEquals(List.of("aaa bb", "cc ddddd"), composition.repair());

        // greedy leaves "aaa bb cc" + "ddddd"; TeX balances only non-final lines, same here
        composition.setCompositor(new TeXCompositor());
        assertEquals(List.of("aaa bb cc", "ddddd"), composition.repair());

        assertEquals(List.of(1, 3), new TeXCompositor().compose(List.of(6, 3, 3), 6));
        assertEquals(List.of(2, 3), new SimpleCompositor().compose(List.of(3, 3, 5), 6));
    }

    @Test
    void templateMethodFixesTheAlgorithmSkeleton() {
        assertEquals(List.of("focus set", "draw text: hi", "focus reset"), new TextView("hi").display());
        assertEquals(List.of("focus set", "clip to image bounds", "draw image: a.png", "focus reset"),
                new ImageView("a.png").display());
    }

    @Test
    void visitorsAddOperationsWithoutChangingElements() {
        Chassis chassis = new Chassis("PC Chassis");
        chassis.add(new FloppyDisk("3.5in Floppy"));
        chassis.add(new Card("Token Ring"));

        PricingVisitor pricing = new PricingVisitor();
        chassis.accept(pricing);
        assertEquals(18 + 120 + 45, pricing.getTotalPrice());

        InventoryVisitor inventory = new InventoryVisitor();
        chassis.accept(inventory);
        assertEquals(List.of("FloppyDisk: 3.5in Floppy", "Card: Token Ring", "Chassis: PC Chassis"),
                inventory.getInventory());
    }
}
