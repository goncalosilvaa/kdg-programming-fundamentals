import java.time.LocalDate;

public class Product implements Consumable {
    // Attributes
    private String name;
    private double price;
    private LocalDate expirationDate;

    // Constructor
    public Product(String name, double price, LocalDate expirationDate) {
        setName(name);
        setPrice(price);
        setExpirationDate(expirationDate);
    }

    // Getters
    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price;
    }

    public LocalDate getExpirationDate() {
        return this.expirationDate;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    // Methods
    @Override
    public boolean isExpired() {
        return this.expirationDate.isBefore(LocalDate.now());
    }

    @Override
    public String toString() {
        return String.format("%s expires on %s", this.getName(), this.getExpirationDate());
    }
}
