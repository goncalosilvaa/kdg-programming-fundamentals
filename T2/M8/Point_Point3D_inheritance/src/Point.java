public class Point {
    private int x;
    private int y;

    // Constructor
    public Point(int x, int y) {
        setX(x);
        setY(y);
    }

    // Setters
    protected void setX(int x) {
        if(x>0)
            this.x = x;
    }

    protected void setY(int y) {
        if(y>0)
            this.y = y;
    }

    // Getters
    protected int getX() {
        return x;
    }

    protected int getY() {
        return y;
    }
}
