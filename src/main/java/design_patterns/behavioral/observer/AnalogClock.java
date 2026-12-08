package design_patterns.behavioral.observer;

/** ConcreteObserver: shows the time as hand angles in degrees. */
public class AnalogClock implements Observer {
    private final ClockTimer subject;
    private double hourHand;
    private double minuteHand;

    public AnalogClock(ClockTimer subject) {
        this.subject = subject;
        subject.attach(this);
    }

    @Override
    public void update(Subject changed) {
        if (changed == subject) {
            minuteHand = subject.getMinute() * 6.0;
            hourHand = (subject.getHour() % 12) * 30.0 + subject.getMinute() * 0.5;
        }
    }

    public double getHourHand() { return hourHand; }

    public double getMinuteHand() { return minuteHand; }
}
