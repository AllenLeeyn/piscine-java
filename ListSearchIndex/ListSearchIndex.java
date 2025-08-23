package ListSearchIndex;
import java.util.ArrayList;
import java.util.List;

public class ListSearchIndex {
    public static Integer findLastIndex(List<Integer> list, Integer value) {
        for (int i = list.size()-1; i >= 0; i--) {
            if (list.get(i) == value) return i;
        }
        return null;
    }

    public static Integer findFirstIndex(List<Integer> list, Integer value) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == value) return i;
        }
        return null;
    }

    public static List<Integer> findAllIndexes(List<Integer> list, Integer value) {
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == value) res.add(i);
        }
        return res;
    }
}