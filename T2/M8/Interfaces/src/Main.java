public class Main {
    static void main(String[] args) {
        // Cars
        Car[] cars = {
                new Car("Peugeot", "208", "1-ABC-123"),
                new Car("Opel", "Corsa", "1-DEF-456"),
                new Car("Ford", "Fiesta", "1-MNO-345")
        };

        for (Car car : cars) {
            car.print();
            System.out.println(); // empty line
        }

        // Rectangles
        Rectangle[] rectangles = {
                new Rectangle(10, 20, 120, 60),
                new Rectangle(4, 9, 546, 223),
                new Rectangle(100, 200, 240, 120),
        };

        for (Rectangle rectangle : rectangles) {
            rectangle.print();
            System.out.println(); // empty line
        }

        // Circles
        Circle[] circles = {
                new Circle(10, 20, 1.45),
                new Circle(4, 9, 12.4),
                new Circle(100, 200, 120.6),
        };

        for (Circle circle : circles) {
            circle.print();
            System.out.println(); // empty line
        }
    }
}
