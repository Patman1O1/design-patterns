package design_patterns.structural.proxy;

/** Subject: the common interface for RealSubject and Proxy. */
public interface Graphic {
    String draw();

    /** Returns {width, height}. */
    int[] getExtent();
}
