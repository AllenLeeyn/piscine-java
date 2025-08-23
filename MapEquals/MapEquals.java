
import java.util.Map;

public class MapEquals {
    public static boolean areMapsEqual(Map<String, Integer> map1, Map<String, Integer> map2) {
        if (map1 == map2) return true;
        if (map1 == null || map2 == null) return false;
        if (map1.size() != map2.size()) return false;

        for (String k:  map1.keySet()) {
            if (!map2.containsKey(k)) return false;
            if (map2.get(k) != map1.get(k)) return false;
        }
        return true;
    }
}