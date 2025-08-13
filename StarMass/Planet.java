import java.util.Objects;

public class Planet extends CelestialObject{
    private Star centerStar;

    public Planet() {
        super();
        centerStar = new Star();
    }

    public Planet(String name, double x, double y, double z, Star cenStar, int mass) {
        super(name, x, y, z, mass);
        centerStar = cenStar;
    }

    public Star getCenterStar() {
        return this.centerStar;
    }

    public void setCenterStar(Star cenStar) {
        centerStar = cenStar;
    }

    @Override
    public String toString() {
        double dist = CelestialObject.getDistanceBetween(this, centerStar);
        return String.format("%s circles around %s at the %.3f AU", name, centerStar.name, dist);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Planet other = (Planet) obj;
        return Double.compare(x, other.x) == 0 &&
               Double.compare(y, other.y) == 0 &&
               Double.compare(z, other.z) == 0 &&
               name.equals(other.name) &&
               centerStar.equals(other.centerStar);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y, z, name, centerStar);
    }

}
