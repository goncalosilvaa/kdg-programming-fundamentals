public class Dog {
    // Constants
    private final String CHIP_NUMBER;
    private final String tagLine = "Like a dog in a bowling game";

    // Attributes
    private String name;
    private String breed;
    private String color;

    // Constructor
    public Dog(String name, String breed, String color, String chipNumber) {
        setName(name);
        setBreed(breed);
        setColor(color);
        this.CHIP_NUMBER = chipNumber;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getBreed() {
        return breed;
    }

    public String getColor() {
        return color;
    }

    public String getCHIP_NUMBER() {
        return CHIP_NUMBER;
    }

    public String getTagLine() {
        return tagLine;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
