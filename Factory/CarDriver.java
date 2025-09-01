package Factory;

public class CarDriver extends Driver{
    public Transport createTransport() {
        return new Car();
    }
}
