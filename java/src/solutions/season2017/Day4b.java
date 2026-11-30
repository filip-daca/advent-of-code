package solutions.season2017;

import solutions.Solution;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Day4b implements Solution {
    @Override
    public String solve(Scanner scan) {
        int validPassphrases = 0;
        while (scan.hasNext()) {
            String[] words = scan.nextLine().trim().split("\\s+");
            Set<Map<Character, Integer>> usedWords = new HashSet<>();
            boolean valid = true;
            for (String word : words) {
                Map<Character, Integer> stamp = new HashMap<>();
                for (int i = 0; i < word.length(); i++) {
                    char character = word.charAt(i);
                    stamp.put(character, stamp.getOrDefault(character, 0) + 1);
                }
                if (!usedWords.add(stamp)) {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                validPassphrases++;
            }
        }
        return String.valueOf(validPassphrases);
    }
}