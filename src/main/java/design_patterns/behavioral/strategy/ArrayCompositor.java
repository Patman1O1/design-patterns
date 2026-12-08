package design_patterns.behavioral.strategy;

import java.util.ArrayList;
import java.util.List;

/** ConcreteStrategy: puts a fixed number of components on each line. */
public class ArrayCompositor implements Compositor {
    private final int interval;

    public ArrayCompositor(int interval) {
        if (interval < 1) {
            throw new IllegalArgumentException("interval must be positive");
        }
        this.interval = interval;
    }

    @Override
    public List<Integer> compose(List<Integer> widths, int lineWidth) {
        List<Integer> breaks = new ArrayList<>();
        for (int i = interval; i < widths.size(); i += interval) {
            breaks.add(i);
        }
        if (!widths.isEmpty()) {
            breaks.add(widths.size());
        }
        return breaks;
    }
}
