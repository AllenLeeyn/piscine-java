
import java.util.ArrayList;
import java.util.List;

public class DecimalBaseObserver implements NumericBaseObserver{
    private List<String> events = new ArrayList<String>();
    
    public void updateState(int state) {
        events.add(Integer.toString(state));
    }

    public List<String> getEvents() {
        return events;
    }
}
