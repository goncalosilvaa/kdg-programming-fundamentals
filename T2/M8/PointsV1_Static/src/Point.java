public class Point {
    public int x;
    public int y;
    public final String COLOR="red";
    public static int count=0;

    // Constructor
    public Point(int x, int y) {
        setX(x);
        setY(y);
        count++;
    }

    // Getters
    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public String getColor() {
        return this.COLOR;
    }

    public int getCount() {
        return this.count;
    }

    // Setters
    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
