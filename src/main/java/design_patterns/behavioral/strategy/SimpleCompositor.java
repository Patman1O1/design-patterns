package design_patterns.behavioral.strategy;

import java.util.ArrayList;
import java.util.List;

/** ConcreteStrategy: greedy, one line at a time. */
public class SimpleCompositor implements Compositor {
    @Override
    public List<Integer> compose(List<Integer> widths, int lineWidth) {
        List<Integer> breaks = new ArrayList<>();
        int used = 0;
        for (int i = 0; i < widths.size(); i++) {
            int w = widths.get(i);
            if (used > 0 && used + w > lineWidth) {
                breaks.add(i);
                used = 0;
            }
            used += w;
        }
        if (!widths.isEmpty()) {
            breaks.add(widths.size());
        }
        return breaks;
    }
}
