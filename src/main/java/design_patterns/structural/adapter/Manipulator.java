package design_patterns.structural.adapter;

/** Animates a shape when the user drags it. */
public interface Manipulator {
    String drag(int dx, int dy);
}
