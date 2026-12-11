import java.time.LocalDate;

public class Coffee extends Product {
    // Attributes
    private boolean isVegan;

    // Constructor
    public Coffee(String name, double price, LocalDate expirationDate, boolean isVegan) {
        super(name, price, expirationDate);
        setCoffee(isVegan);
    }

    // Getters
    public boolean isVegan() {
        return isVegan;
    }

    // Setters
    public void setCoffee(boolean isVegan) {
        this.isVegan = isVegan;
    }

    // Methods
    public String getProductInfo() {
        return String.format("Coffee: %s, €%.2f expires on %s", this.getName(), this.getPrice(), this.getExpirationDate());
    }

    @Override
    public String toString()
    {
        return String.format("%s %s", this.getProductInfo(), this.isVegan() ? "(Vegan)" : "");
    }
}
