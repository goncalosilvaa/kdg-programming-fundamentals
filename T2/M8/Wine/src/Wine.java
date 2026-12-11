import java.time.LocalDate;

public class Wine {
    private String name;
    private String region;
    private LocalDate harvestDate;
    private double basePrice;

    public Wine(String name, String region, LocalDate harvestDate, double basePrice) {
        setName(name);
        setRegion(region);
        setHarvestDate(harvestDate);
        setBasePrice(basePrice);
    }

    // Getters
    public String getName() {
        return this.name;
    }

    public String getRegion() {
        return this.region;
    }

    public LocalDate getHarvestDate() {
        return this.harvestDate;
    }

    protected double getBasePrice() {
        return this.basePrice;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public void setHarvestDate(LocalDate harvestDate) {
        this.harvestDate = harvestDate;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    // Methods
    protected double calculatePrice() {
        return this.getBasePrice();
    }

    protected String getCharacteristics(int year, String region) {
        return "From "+year+", originating from "+region;
    }

    @Override
    public String toString() {
        return String.format("%s\t\t\t\t\t€%.2f\n\t(%s)", getName(), calculatePrice(), getCharacteristics(getHarvestDate().getYear(), getRegion()));
    }
}
