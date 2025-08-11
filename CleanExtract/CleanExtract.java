public class CleanExtract {
    public static String extract(String s) {
        if (s == null) return s;
        String[] substrings = s.split("\\|");

        String result = "";
        for (int i = 0; i < substrings.length; i++) {
            if (i == 0) {
                result = substrings[0].trim();
                continue;
            }
            int start = substrings[i].indexOf('.');
            int end =  substrings[i].lastIndexOf('.');

            if (start == -1 || end-1 == start) continue;
            if (end == start && end != -1) {
                result += " " + substrings[i].substring(start+1).trim();
                continue;
            }
            result += " " + substrings[i].substring(start+1,end).trim();
        }
        return result.trim();
    }
}
