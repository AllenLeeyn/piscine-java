package ListContains;

import java.util.List;

public class ListContains {
    public static boolean containsValue(List<Integer> list, Integer value) {
        for (int v : list) {
            if (v == value) return true;
        }
        return false;
    }
}
