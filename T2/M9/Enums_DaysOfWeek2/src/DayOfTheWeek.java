public enum DayOfTheWeek {
    MONDAY("Monday", 1, true),
    TUESDAY("Tuesday", 2, true),
    WEDNESDAY("Wednesday", 3, true),
    THURSDAY("Thursday", 4, true),
    FRIDAY("Friday", 5, true),
    SATURDAY("Saturday", 6, false),
    SUNDAY("Sunday", 7, false);

    // Private attributes
    private final String label;
    private final int dayNumber;
    private final boolean weekday;

    // Constructor
    DayOfTheWeek(String label, int dayNumber,  boolean weekday) {
        this.label = label;
        this.dayNumber = dayNumber;
        this.weekday = weekday;
    }

    // Getters
    public String getLabel() {
        return this.label;
    }

    public int getDayNumber() {
        return this.dayNumber;
    }

    public boolean isWeekday() {
        return this.weekday;
    }

    @Override
    public String toString() {
        return String.format("%s (day %d, weekday %b)",  this.getLabel(), this.getDayNumber(), this.isWeekday());
    }
}