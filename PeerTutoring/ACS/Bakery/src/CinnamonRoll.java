import java.time.LocalDate;

public class CinnamonRoll extends Product {
    // Attributes
    private Topping topping;

    // Constructor
    public CinnamonRoll(String name, double price, LocalDate expirationDate, Topping topping) {
        super(name, price, expirationDate);
        setTopping(topping);
    }

    // Getters
    public Topping getTopping() {
        return topping;
    }

    // Setters
    public void setTopping(Topping topping) {
        this.topping = topping;
    }

    // Methods
    public String getProductInfo() {
        return String.format("CinnamonRoll: %s with %s, €%.2f expires on %s", this.getName(), this.getTopping(), this.getPrice(), this.getExpirationDate());
    }

    @Override
    public String toString()
    {
        return String.format("%s", this.getProductInfo());
    }
}
