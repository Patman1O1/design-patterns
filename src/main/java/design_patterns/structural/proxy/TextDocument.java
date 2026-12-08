package design_patterns.structural.proxy;

import java.util.ArrayList;
import java.util.List;

/** Client: holds graphics without caring whether they are real or proxies. */
public class TextDocument {
    private final List<Graphic> graphics = new ArrayList<>();

    public void insert(Graphic graphic) { graphics.add(graphic); }

    public int totalHeight() { return graphics.stream().mapToInt(g -> g.getExtent()[1]).sum(); }

    public List<String> render() { return graphics.stream().map(Graphic::draw).toList(); }
}
