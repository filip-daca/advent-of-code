package solutions.season2016;

import solutions.Solution;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day7b implements Solution {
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
        private static final int SEQ_LEN = 3;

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
            List<String> sequences = new LinkedList<>();
            for (String part : bracketParts) {
                sequences.addAll(TextUtils.getPalindromes(SEQ_LEN, part));
            }
            for (String palindrome : sequences) {
                for (String candidate : outsideParts) {
                    if (candidate.contains(TextUtils.flip(palindrome))) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    static class TextUtils {
        public static boolean isMixedPalindrome(String s) {
            Set<Character> chars = new HashSet<>();
            for (int i = 0; i < s.length() / 2 + 1; i++) {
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

        public static String flip(String p) {
            char[] chars = new char[p.length()];
            for (int i = 0; i < p.length() / 2 + 1; i++) {
                chars[i] = p.charAt(p.length() / 2 - i);
                chars[p.length() - 1 - i] = chars[i];
            }
            return new String(chars);
        }

        public static List<String> getPalindromes(int len, String s) {
            List<String> palindromes = new LinkedList<>();
            for (int i = 0; i < s.length() - len + 1; i++) {
                String candidate = s.substring(i, i + len);
                if (isMixedPalindrome(candidate)) {
                    palindromes.add(candidate);
                }
            }
            return palindromes;
        }
    }
}