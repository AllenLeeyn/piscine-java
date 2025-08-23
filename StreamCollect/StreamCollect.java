package StreamCollect;
import java.util.Map;
import java.util.Optional;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.*;

public class StreamCollect {
    public static Map<Character, List<String>> mapByFirstLetter(Stream<String> s) {
        /* Map<Character, List<String>> res = new HashMap<Character, List<String>>();

        s.forEach((v) -> {
            char key = Character.toUpperCase(v.charAt(0));
            if (!res.containsKey(key)) res.put(key, new ArrayList<String>());
            res.get(key).add(v);
        });
        return res; */
        return s.collect(Collectors.groupingBy(
            v -> Character.toUpperCase(v.charAt(0))
        ));
    }

    public static Map<Integer, Optional<Integer>> getMaxByModulo4(Stream<Integer> s) {
        /* Map<Integer, Optional<Integer>> res = new HashMap<Integer, Optional<Integer>>();

        s.forEach((v) -> {
            int key = v % 4;
            if (!res.containsKey(key)) {
                res.put(key, Optional.of(v));
            } else if (res.get(key).get() < v) {
                res.put(key, Optional.of(v));
            }
        });
        return res; */
        return s.collect(Collectors.groupingBy(
            v -> v % 4,
            Collectors.maxBy(Comparator.naturalOrder())
        ));
    }

    public static String orderAndConcatWithSharp(Stream<String> s) {
        /* List<String> l = s.sorted().toList();

        String res = "";
        for (String v: l) {
            if (res != "") res += " # ";
            res += v;
        }

        return String.format("##{%s}", res); */
        String joined = s.sorted().collect(Collectors.joining(" # "));
        return String.format("##{%s}", joined);
    }
}
