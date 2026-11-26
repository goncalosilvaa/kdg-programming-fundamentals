public class Point3D extends Point{
    int z;

    public Point3D(int x, int y, int z) {
        super(x, y);
        setZ(z);
    }

    protected void setZ(int z) {
        if(z>0)
            this.z=z;
    }

    protected int getZ() {
        return this.z;
    }
}
