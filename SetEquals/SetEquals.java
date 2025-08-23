import java.util.Set;

public class SetEquals {
    public static boolean areSetsEqual(Set<String> set1, Set<String> set2) {
        if (set1 == set2) return true;
        if (set1 == null || set2 == null) return false;
        if (set1.size() != set2.size()) return false;

        for (String v: set1) {
            if (!set2.contains(v)) return false;
        }
        return true;
    }
}
