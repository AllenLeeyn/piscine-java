package StreamMap;
import java.util.stream.Stream;
import java.util.List;
import java.util.Set;
import java.util.stream.*;

public class StreamMap {
    public static Integer sumOfStringLength(Stream<String> s) {
        return s.mapToInt(v -> v.length()).sum();
    }

    public static List<String> upperCaseAllString(Stream<String> s) {
        return s.map(v -> v.toUpperCase()).toList();
    }
    
    public static Set<Integer> uniqIntValuesGreaterThan42(Stream<Double> s) {
        return s.filter(v -> v > 42).map(v -> v.intValue()).collect(Collectors.toSet());
    }
}
