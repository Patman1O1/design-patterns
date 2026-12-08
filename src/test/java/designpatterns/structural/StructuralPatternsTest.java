package designpatterns.structural;

import static org.junit.jupiter.api.Assertions.*;

import designpatterns.structural.adapter.Point;
import designpatterns.structural.adapter.Shape;
import designpatterns.structural.adapter.TextShape;
import designpatterns.structural.adapter.TextShapeObjectAdapter;
import designpatterns.structural.adapter.TextView;
import designpatterns.structural.bridge.IconWindow;
import designpatterns.structural.bridge.PMWindowImp;
import designpatterns.structural.bridge.TransientWindow;
import designpatterns.structural.bridge.XWindowImp;
import designpatterns.structural.composite.*;
import designpatterns.structural.decorator.BorderDecorator;
import designpatterns.structural.decorator.ScrollDecorator;
import designpatterns.structural.decorator.VisualComponent;
import designpatterns.structural.facade.Compiler;
import designpatterns.structural.flyweight.Font;
import designpatterns.structural.flyweight.GlyphContext;
import designpatterns.structural.flyweight.GlyphFactory;
import designpatterns.structural.flyweight.Row;
import java.util.List;
import org.junit.jupiter.api.Test;

class StructuralPatternsTest {

    @Test
    void classAndObjectAdaptersExposeTheShapeInterface() {
        Shape classAdapter = new TextShape(new Point(1, 2), 10, 5, "hello");
        Shape objectAdapter = new TextShapeObjectAdapter(new TextView(new Point(1, 2), 10, 5, "hello"));
        for (Shape shape : List.of(classAdapter, objectAdapter)) {
            assertArrayEquals(new Point[] {new Point(1, 2), new Point(11, 7)}, shape.boundingBox());
            assertTrue(shape.createManipulator().drag(3, 4).contains("by (3, 4)"));
        }
    }

    @Test
    void bridgeVariesAbstractionAndImplementationIndependently() {
        assertTrue(new IconWindow(new XWindowImp(), "folder").drawContents().startsWith("XDrawRectangle"));
        assertTrue(new IconWindow(new PMWindowImp(), "folder").drawContents().startsWith("GpiBox"));
        assertEquals("GpiBox(0, 0 -> 200, 100)", new TransientWindow(new PMWindowImp()).drawContents());
    }

    @Test
    void compositeTreatsLeavesAndContainersUniformly() {
        Cabinet cabinet = new Cabinet("PC Cabinet");
        Chassis chassis = new Chassis("PC Chassis");
        cabinet.add(chassis);
        Bus bus = new Bus("MCA Bus");
        bus.add(new Card("16Mbs Token Ring"));
        chassis.add(bus);
        chassis.add(new FloppyDisk("3.5in Floppy"));

        assertEquals(200 + 50 + 30 + 120 + 20, cabinet.netPrice());
        assertEquals(20, cabinet.power());
        assertThrows(UnsupportedOperationException.class, () -> new Card("x").add(new Card("y")));
    }

    @Test
    void decoratorsStackResponsibilities() {
        VisualComponent view = new BorderDecorator(new ScrollDecorator(
                new designpatterns.structural.decorator.TextView("hi")), 1);
        assertEquals("TextView[hi] +scroll(0) +border(1)", view.draw());
    }

    @Test
    void facadeHidesTheCompilerSubsystem() {
        assertEquals(List.of("PUSH 1", "PUSH 2", "PUSH 3", "MUL", "ADD"), new Compiler().compile("1 + 2 * 3"));
        assertEquals(List.of("PUSH 1", "PUSH 2", "ADD", "PUSH 3", "MUL"), new Compiler().compile("(1 + 2) * 3"));
    }

    @Test
    void flyweightsAreSharedAndUseExtrinsicState() {
        GlyphFactory factory = new GlyphFactory();
        Row row = new Row();
        for (char c : "aaba".toCharArray()) {
            row.insert(factory.createCharacter(c));
        }
        assertEquals(2, factory.poolSize());
        assertSame(factory.createCharacter('a'), factory.createCharacter('a'));

        GlyphContext context = new GlyphContext(new Font("Times", 12));
        context.setFont(2, new Font("Courier", 10));
        assertEquals("a@Times12 a@Times12 b@Courier10 a@Courier10", row.draw(context));
    }

    @Test
    void proxyDefersLoadingUntilNeeded() {
        var doc = new designpatterns.structural.proxy.TextDocument();
        var proxy = new designpatterns.structural.proxy.ImageProxy("anImageFile.png");
        proxy.setExtent(100, 50);
        doc.insert(proxy);

        assertEquals(50, doc.totalHeight());
        assertFalse(proxy.isLoaded());
        assertEquals(List.of("Drawing anImageFile.png"), doc.render());
        assertTrue(proxy.isLoaded());
    }
}
