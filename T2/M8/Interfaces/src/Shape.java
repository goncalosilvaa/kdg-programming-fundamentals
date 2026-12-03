public abstract class Shape implements Printable {
    private int x;
    private int y;

    // Constructor
    public Shape(int x, int y) {
        setX(x);
        setY(y);
    }

    // Getters
    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    // Setters
    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    // Methods
    public abstract double getArea();
    public abstract double getPerimeter();

    @Override
    public void print() {
        System.out.println("Shape " + getX() + " " + getY());
    }
}
