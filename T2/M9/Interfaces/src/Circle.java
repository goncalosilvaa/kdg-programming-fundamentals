public class Circle extends Shape {
    private double radius;

    public Circle(int x, int y, double radius) {
        super(x, y);
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI*Math.pow(radius, 2);
    }

    @Override
    public double getPerimeter() {
        return 2*(Math.PI*radius);
    }

    @Override
    public void print() {
        System.out.printf("Circle\n======\n");
        System.out.printf("Area: %.2f | Perimeter: %.2f", getArea(), getPerimeter());
    }
}
