public class Planet extends CelestialObject{
    private Star centerStar;

    public Planet() {
        super();
        centerStar = new Star();
    }

    public Planet(String name, double x, double y, double z, Star cenStar) {
        super(name, x, y, z);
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
}
