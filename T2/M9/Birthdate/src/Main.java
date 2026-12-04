// Imports
import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        // Array of Persons
        Person[] persons = {
                new Person("Gonçalo", LocalDate.of(2003, 10, 18), Gender.MALE),
                new Person("Pedro", LocalDate.of(2006, 9, 28), Gender.OTHER),
                new Person("Maria", LocalDate.of(1999, 4, 21), Gender.FEMALE),
                new Person("Ana", LocalDate.of(1975, 3, 12), Gender.FEMALE),
        };
        Arrays.sort(persons, Comparator.comparing(Person::getBirthDate));

        for(Person person:persons) {
            System.out.println(person);
        }
    }
}
