package be.kdg.funprog.collections.bar;

public class Drink {
    // Attributes
    private String name;
    private double price;
    private boolean isAlcoholic;

    // Constructor
    Drink(String name,double price,boolean isAlcoholic){
        setName(name);
        setPrice(price);
        setIsAlcoholic(isAlcoholic);
    }

    // Getters
    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price;
    }

    public boolean isAlcoholic() {
        return this.isAlcoholic;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setIsAlcoholic(boolean isAlcoholic) {
        this.isAlcoholic = isAlcoholic;
    }

    // Methods
    @Override
    public String toString() {
        return String.format("%s €%.2f", this.getName(), this.getPrice());
    }
}
