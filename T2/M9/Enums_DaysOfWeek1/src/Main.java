public class Main {
    static void main(String[] args) {
        for(DayOfTheWeek day : DayOfTheWeek.values()) {
            System.out.printf("Day %d is %s\n", day.ordinal()+1, day.name());
        }
    }
}
