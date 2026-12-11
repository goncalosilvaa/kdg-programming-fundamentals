public enum Topping {
    CHOCOLATE("Chocolate"),
    CARAMEL("Caramel"),
    ALMOND("Almond"),
    CINNAMON("Cinnamon");

    // Attributes
    private final String label;

    // Constructor
    Topping(String label) {
        this.label = label;
    }

    // Getters
    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return String.format("%s", this.getLabel());
    }
}
