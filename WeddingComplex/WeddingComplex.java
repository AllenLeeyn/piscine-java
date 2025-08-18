package WeddingComplex;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class WeddingComplex {
    public static Map<String, String> createBestCouple(Map<String, List<String>> first, Map<String, List<String>> second) {
        Map<String, String> res = new HashMap<String, String>();
        Map<String, Boolean> free = new HashMap<String, Boolean>();
        Map<String, List<String>> people = new HashMap<String, List<String>>();

        for (String name: first.keySet()) {
            free.put(name, true);
            people.put(name, first.get(name));
        }
        for (String name: second.keySet()) {
            free.put(name, true);
            people.put(name, second.get(name));
        }
        
        boolean matched;
        do {
            matched = false;

            for (String firstPerson : first.keySet()) {
                if (!free.get(firstPerson)) continue;

                String preferred = getNextPref(free, people.get(firstPerson));
                if (preferred == null) continue;

                // Now check if preferred person also has firstPerson as next free preference
                String reversePref = getNextPref(free, people.get(preferred));

                if (reversePref != null && reversePref.equals(firstPerson)) {
                    // Mutual match found
                    res.put(firstPerson, preferred);
                    free.put(firstPerson, false);
                    free.put(preferred, false);
                    matched = true;
                }
            }

        } while (matched); // Repeat if any new matches were made

        return res;
    }

    private static String getNextPref(Map<String, Boolean> free, List<String> pref) {
        for (String name: pref) {
            if (free.get(name)) return name;
        }
        return null;
    }
}