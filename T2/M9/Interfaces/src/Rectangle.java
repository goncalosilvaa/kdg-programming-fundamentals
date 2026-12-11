public class Rectangle extends Shape {
    private int width;
    private int height;

    // Constructor
    public Rectangle(int x, int y, int width, int height) {
        super(x, y);
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return (width*2)+(height*2);
    }

    @Override
    public void print() {
        System.out.printf("Rectangle\n=========\n");
        System.out.printf("Area: %.2f | Perimeter: %.2f", getArea(), getPerimeter());
    }
}
