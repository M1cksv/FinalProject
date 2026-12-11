package util;

public class Util {

    /**
     * Converts the following string to title case
     * @param str the original string
     * @return the original string but now in title case
     */
    public static String toTitleCase(String str) {
        String[] words = str.split(" ");
        String result = "";

        for (String word : words) {
            result += word.substring(0, 1).toUpperCase()
                    + word.substring(1).toLowerCase() + " ";
        }

        return result.trim();
    }
}