import java.time.LocalDate;

public interface Consumable {
    LocalDate getExpirationDate();

    boolean isExpired();
}
