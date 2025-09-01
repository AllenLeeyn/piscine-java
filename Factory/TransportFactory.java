package Factory;

public class TransportFactory {
    public int getTransport(String type) {
        return DriverFactory.getDriver(type).createTransport().getDistance();
    }
}
