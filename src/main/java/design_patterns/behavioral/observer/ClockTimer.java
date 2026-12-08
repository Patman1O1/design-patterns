package design_patterns.behavioral.observer;

/** ConcreteSubject: stores the time of day and notifies observers every tick. */
public class ClockTimer extends Subject {
    private int seconds;

    public int getHour() { return seconds / 3600 % 24; }

    public int getMinute() { return seconds / 60 % 60; }

    public int getSecond() { return seconds % 60; }

    public void tick() {
        seconds++;
        notifyObservers();
    }

    public void setTime(int hour, int minute, int second) {
        seconds = hour * 3600 + minute * 60 + second;
        notifyObservers();
    }
}
