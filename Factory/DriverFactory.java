package Factory;

public class DriverFactory {
    public static Driver getDriver(String type) {
        if (type == "Car") return new CarDriver();
        if (type == "Plane") return new PlaneDriver();
        return null;
    }
    
}
