import java.util.Objects;

public class CelestialObject {
    public static double KM_IN_ONE_AU = 150000000;
    public double x;
    public double y;
    public double z;
    public String name;
    private int mass;

    public CelestialObject() {
        this.x = 0.0;
        this.y = 0.0;
        this.z = 0.0;
        this.name = "Soleil";
        this.mass = 0;
    }

    public CelestialObject(String name, double x, double y, double z, int mass) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.z = z;
        this.mass = mass;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }
    
    public void setY(double y) {
        this.y = y; 
    }

    public double getZ() {
        return z;
    }
    
    public void setZ(double z) {
        this.z = z;
    }

    public String getName() {
        return this.name;
    }
    
    public void setName(String name) {
        this.name = name;
    }

    public int getMass() {
        return mass;
    }
    
    public void setMass(int mass) {
        this.mass = mass;
    }

    public static double getDistanceBetween(CelestialObject cobj1, CelestialObject cobj2) {
        double dx = cobj1.getX() - cobj2.getX();
        double dy = cobj1.getY() - cobj2.getY();
        double dz = cobj1.getZ() - cobj2.getZ();
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    public static double getDistanceBetweenInKm(CelestialObject cobj1, CelestialObject cobj2) {
        return getDistanceBetween(cobj1, cobj2) * KM_IN_ONE_AU;
    }

    @Override
    public String toString() {
       return String.format("%s is positioned at (%.3f, %.3f, %.3f)", name, x, y, z);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;

        CelestialObject other = (CelestialObject) object;
        return Double.compare(x, other.x) == 0 &&
               Double.compare(y, other.y) == 0 &&
               Double.compare(z, other.z) == 0 &&
               name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y, z, name);
    }
}
