package design_patterns.behavioral.strategy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ConcreteStrategy: considers the whole paragraph at once and minimises the
 * sum of squared slack on every line but the last (a simplified TeX approach).
 */
public class TeXCompositor implements Compositor {
    @Override
    public List<Integer> compose(List<Integer> widths, int lineWidth) {
        int n = widths.size();
        if (n == 0) {
            return List.of();
        }
        long[] cost = new long[n + 1];
        int[] next = new int[n + 1];
        cost[n] = 0;
        for (int i = n - 1; i >= 0; i--) {
            cost[i] = Long.MAX_VALUE;
            int used = 0;
            for (int j = i; j < n; j++) {
                used += widths.get(j);
                if (used > lineWidth && j > i) {
                    break;
                }
                long slack = Math.max(0, lineWidth - used);
                long lineCost = (j == n - 1) ? 0 : slack * slack;
                if (cost[j + 1] != Long.MAX_VALUE && lineCost + cost[j + 1] < cost[i]) {
                    cost[i] = lineCost + cost[j + 1];
                    next[i] = j + 1;
                }
            }
        }
        List<Integer> breaks = new ArrayList<>();
        for (int i = 0; i < n; i = next[i]) {
            breaks.add(next[i]);
        }
        return Collections.unmodifiableList(breaks);
    }
}
