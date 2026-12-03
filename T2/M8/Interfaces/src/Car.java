public class Car implements Printable {
    private String brand;
    private String model;
    private String licensePlate;

    // Constructor
    public Car(String brand, String model, String licensePlate) {
        this.brand = brand;
        this.model = model;
        this.licensePlate = licensePlate;
    }

    @Override
    public void print() {
        System.out.printf("Car\n===\n");
        System.out.printf("Brand:\t\t\t%s\n", brand);
        System.out.printf("Model:\t\t\t%s\n", model);
        System.out.printf("License plate:\t%s\n", licensePlate);
    }
}
