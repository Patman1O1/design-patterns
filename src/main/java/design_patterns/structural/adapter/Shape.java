package design_patterns.structural.adapter;

/** Target: the interface the drawing editor expects. */
public interface Shape {
    /** Returns {bottomLeft, topRight}. */
    Point[] boundingBox();

    Manipulator createManipulator();
}
