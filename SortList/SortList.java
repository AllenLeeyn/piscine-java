import java.util.ArrayList;
import java.util.List;

public class SortList {

    public static List<Integer> sort(List<Integer> list) {
        if (list == null) return null;
        List<Integer> jist = new ArrayList<Integer>(list);
        for (int i = jist.size() -1 ; i >= 0; i--) {
            for (int j = 0; j < i; j++) {
                if (jist.get(j) > jist.get(j+1)) {
                    int temp = jist.get(j);
                    jist.set(j, jist.get(j+1));
                    jist.set(j+1, temp);
                }
            }
        }
        return jist;
    }

    public static List<Integer> sortReverse(List<Integer> list) {
        if (list == null) return null;
        List<Integer> jist = new ArrayList<Integer>(list);
        for (int i = jist.size() -1 ; i >= 0; i--) {
            for (int j = 0; j < i; j++) {
                if (jist.get(j) < jist.get(j+1)) {
                    int temp = jist.get(j);
                    jist.set(j, jist.get(j+1));
                    jist.set(j+1, temp);
                }
            }
        }
        return jist;
    }
}