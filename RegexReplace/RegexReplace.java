package RegexReplace;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexReplace {
    public static String removeUnits(String s) {
        if (s == null) return null;
        return s.replaceAll("(\\d+)(cm|€)(\\s)", "$1$3");
    }
    
    public static String obfuscateEmail(String s) {
        if (s == null) return null;
        String[] parts = s.split("@");
        
        Pattern pattern = Pattern.compile("(.*)([-._])(.*)");
        Matcher matcher = pattern.matcher(parts[0]);

        if (matcher.matches()) {
            String before = matcher.group(1);
            String symbol = matcher.group(2);
            String after = matcher.group(3);

            String stars = "*".repeat(after.length());

            parts[0] = before + symbol + stars;
        } else if (parts[0].length() > 3) {
            parts[0] = parts[0].substring(0, 3) + "*".repeat(parts[0].length()-3);
        }

        Pattern pattern2 = Pattern.compile("(.*)[.](.*)[.](.*)");
        Matcher matcher2 = pattern2.matcher(parts[1]);
        if (matcher2.matches()) {
            String third = matcher2.group(1);
            String second = matcher2.group(2);
            String top = matcher2.group(3);

            parts[1] = "*".repeat(third.length()) + "." + second + "." + "*".repeat(top.length());

        } else {
            Pattern pattern3 = Pattern.compile("(.*)[.](.*)");
            Matcher matcher3 = pattern3.matcher(parts[1]);
            if (matcher3.matches()) {
                String second = matcher3.group(1);
                String top = matcher3.group(2);

                parts[1] = "*".repeat(second.length()) + ".";
                if (!top.equals("com") && !top.equals("org") && !top.equals("net") ) {
                    parts[1] += "*".repeat(top.length());
                } else {
                    parts[1] += top;
                }
            }
        }

        return parts[0] + "@" + parts[1];
    }
}