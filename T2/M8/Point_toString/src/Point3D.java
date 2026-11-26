public class Point3D extends Point {
    private int z;

    // Constructors
    public Point3D(int x, int y, int z) {
        super(x, y);
        setZ(z);
    }

    public Point3D() {
    }

    // Getters
    public int getZ() {
        return this.z;
    }

    // Setters
    public void setZ(int z) {
        if(z>0)
            this.z = z;
    }

    // Methods
    @Override
    public String toString() {
        return  super.toString() + String.format(", Z: %d", z);
    }
}
