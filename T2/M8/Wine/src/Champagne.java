import java.time.LocalDate;

public class Champagne extends Wine {
    private String flavor;

    public Champagne(String name, String region, LocalDate harvestDate, double basePrice, String flavor) {
        super(name, region, harvestDate, basePrice);
        setFlavor(flavor);
    }

    // Getters
    public String getFlavor() {
        return flavor;
    }

    // Setters
    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }
}
