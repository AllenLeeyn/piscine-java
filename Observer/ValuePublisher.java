
import java.util.List;
import java.util.ArrayList;

public class ValuePublisher {
    private List<NumericBaseObserver> observers = new ArrayList<NumericBaseObserver>();

    public void updateState(int value) {
        for (NumericBaseObserver o: observers) {
            o.updateState(value);
        }
    }

    public void subscribe(NumericBaseObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(NumericBaseObserver observer) {
        observers.remove(observer);
    }

}
