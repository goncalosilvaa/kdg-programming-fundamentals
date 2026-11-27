public class PointDemo {
    public static void main(String[] args) {
        Point p1 = new Point(4,9);
        Point p2 = new Point(12,30);

        System.out.printf("X: %d, Y: %d, Color: %s, Count: %d\n", p1.getX(), p1.getY(), p1.getColor(), p1.getCount());
        System.out.printf("X: %d, Y: %d, Color: %s, Count: %d\n", p2.getX(), p2.getY(), p2.getColor(), p2.getCount());
    }
}
