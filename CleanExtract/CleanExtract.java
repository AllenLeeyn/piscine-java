public class CleanExtract {
    public static String extract(String s) {
        if (s == null) return s;
        String[] substrings = s.split("\\|");

        String result = "";
        for (int i = 0; i < substrings.length; i++) {
            if (i == 0) result = substrings[0].trim();
            boolean isFound = false;
            int start = 0;
            int end = 0;

            for (int j = 0; j < substrings[i].length(); j++) {
                if (substrings[i].charAt(j) == '.')
                    if (!isFound) {
                        isFound = true;
                        start = j+1;
                    } else if (isFound){
                        isFound = false;
                        end = j;

                        result += " " + substrings[i].substring(start,end).trim();
                    }
            }

            if (isFound) result += " " + substrings[i].substring(start).trim();

        }
        return result.trim();
    }
}
