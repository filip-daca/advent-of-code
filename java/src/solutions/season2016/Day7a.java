package solutions.season2016;

import solutions.Solution;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day7a implements Solution {
    @Override
    public String solve(Scanner scan) {
        List<IP> ips = new LinkedList<>();
        while (scan.hasNext()) {
            ips.add(new IP(scan.nextLine()));
        }
        ips.removeIf(ip -> !ip.isValid());
        return String.valueOf(ips.size());
    }

    static class IP {
        private static final int SEQ_LEN = 4;

        private String[] outsideParts;
        private String[] bracketParts;

        public IP(String original) {
            this.outsideParts = original.split("\\[.*?\\]");
            this.bracketParts = new String[outsideParts.length - 1];
            Pattern pattern = Pattern.compile("\\[(.*?)\\]");
            Matcher matcher = pattern.matcher(original);
            int i = 0;
            while (matcher.find()) {
                bracketParts[i] = matcher.group(1);
                i++;
            }
        }

        public boolean isValid() {
            for (String part : bracketParts) {
                if (TextUtils.containsMixedPalindrome(SEQ_LEN, part)) {
                    return false;
                }
            }
            for (String part : outsideParts) {
                if (TextUtils.containsMixedPalindrome(SEQ_LEN, part)) {
                    return true;
                }
            }
            return false;
        }
    }

    static class TextUtils {
        public static boolean containsMixedPalindrome(int len, String s) {
            for (int i = 0; i < s.length() - len + 1; i++) {
                if (isMixedPalindrome(s.substring(i, i + len))) {
                    return true;
                }
            }
            return false;
        }

        public static boolean isMixedPalindrome(String s) {
            Set<Character> chars = new HashSet<>();
            for (int i = 0; i < s.length() / 2; i++) {
                if (chars.contains(s.charAt(i))) {
                    return false;
                } else {
                    chars.add(s.charAt(i));
                }
                if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                    return false;
                }
            }
            return true;
        }
    }
}