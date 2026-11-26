public class Point {
    private int x;
    private int y;

    // Constructors
    public Point(int x, int y) {
        setX(x);
        setY(y);
    }

    public Point() {
    }

    // Setters
    public void setX(int x) {
        if(x>0)
            this.x=x;
    }

    public void setY(int y) {
        if(y>0)
            this.y=y;
    }

    // Getters
    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    // Methods
    @Override
    public String toString() {
        return String.format("X: %d, Y: %d", x, y);
    }
}
