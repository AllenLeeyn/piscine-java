package CleanExtract;

public class CleanExtract {
    public static String extract(String s) {
        if (s == null) return s;
        String[] substrings = s.split("\\|");

        String result = "";
        for (int i = 0; i < substrings.length; i++) {
            int start = substrings[i].indexOf('.');
            int end =  substrings[i].lastIndexOf('.');
            String sub_result = "";

            if (start == -1 || end-1 == start) continue;
            if (end == start && end != -1) {
                sub_result = substrings[i].substring(start+1).trim();
            } else {
                sub_result = substrings[i].substring(start+1,end).trim();
            }
            
            if (sub_result == "") continue;
            result += " " + sub_result;
        }
        return result.trim();
    }
}
