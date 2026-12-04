// Imports
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

public class Person {
    // Attributes
    private String name;
    private LocalDate birthDate;
    private Gender gender;

    // Constructor
    public Person(String name, LocalDate birthDate, Gender gender) {
        this.setName(name);
        this.setBirthDate(birthDate);
        this.setGender(gender);
    }

    // Getters
    public String getName() {
        return this.name;
    }

    public LocalDate getBirthDate() {
        return this.birthDate;
    }

    public Gender getGender() {
        return this.gender;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        DateTimeFormatter dtf = DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL);
        return String.format("%s (%s) was born on %s", this.getName(), this.getGender(), dtf.format(this.getBirthDate()));
    }
}
