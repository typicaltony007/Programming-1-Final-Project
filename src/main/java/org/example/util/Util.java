package org.example.util;

import java.util.Locale;

public class Util {

    /**
     * Takes a string and trim excess spaces and turns every word into titlecase
     * @param str The original string
     * @return Returns the original string where every word is in titlecase
     */
    public static String toTitleCase(String str) {
        if (str == null || str.isBlank()) {
            return "";
        }

        String[] words = str.trim().split("\\s+");
        String newStr = "";

        for (int i = 0; i < words.length; i++) {
            if (i != words.length - 1) {
                newStr += words[i].substring(0, 1).toUpperCase() + words[i].substring(1).toLowerCase() + ' ';
            } else if (i == words.length - 1) {
                newStr += words[i].substring(0, 1).toUpperCase() + words[i].substring(1).toLowerCase();
            }
        }

        return newStr;
    }
}
