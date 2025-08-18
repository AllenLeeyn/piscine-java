package Wedding;
import java.util.Set;
import java.util.Map;
import java.util.HashMap;

public class Wedding {
    public static Map<String, String> createCouple(Set<String> first, Set<String> second) {
        Map<String, String> res = new HashMap<String, String>();

        Object[] arr1 = first.toArray();
        Object[] arr2 = second.toArray();

        for (int i = 0; i < arr1.length; i++) {
            if (i < arr2.length)
                res.put(arr1[i].toString(), arr2[i].toString());
        }
        return res;
    }
}