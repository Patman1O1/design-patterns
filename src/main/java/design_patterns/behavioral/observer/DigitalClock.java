package design_patterns.behavioral.observer;

/** ConcreteObserver: shows the time digitally. */
public class DigitalClock implements Observer {
    private final ClockTimer subject;
    private String display = "";

    public DigitalClock(ClockTimer subject) {
        this.subject = subject;
        subject.attach(this);
    }

    @Override
    public void update(Subject changed) {
        if (changed == subject) {
            display = String.format("%02d:%02d:%02d", subject.getHour(), subject.getMinute(), subject.getSecond());
        }
    }

    public String getDisplay() { return display; }
}
