package design_patterns.behavioral.strategy;

import java.util.List;

/**
 * Strategy: a linebreaking algorithm. Given the widths of the components and
 * the line width, returns the index at which each line ends (exclusive).
 */
public interface Compositor {
    List<Integer> compose(List<Integer> widths, int lineWidth);
}
