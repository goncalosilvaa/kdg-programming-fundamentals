import java.time.LocalDate;

public class Liqueur extends Wine {
    private double alcoholContent;

    public Liqueur(String name, String region, LocalDate harvestDate, double basePrice, double alcoholContent) {
        super(name, region, harvestDate, basePrice);
        setAlcoholContent(alcoholContent);
    }

    // Getters
    public double getAlcoholContent() {
        return alcoholContent;
    }

    // Setters
    public void setAlcoholContent(double alcoholContent) {
        if(alcoholContent>=0 && alcoholContent<=1)
            this.alcoholContent = alcoholContent;
    }

    // Methods
    @Override
    protected double calculatePrice() {
        double price = super.calculatePrice();

        if(getAlcoholContent()>=0.5)
            price+=(price*0.25);

        return price;
    }

    @Override
    public String toString() {
        return String.format("%s\t\t\t\t\t€%.2f\n\t(%s) --> %.0f%% alc", super.getName(), calculatePrice(), super.getCharacteristics(getHarvestDate().getYear(), getRegion()), getAlcoholContent()*100);
    }
}
