package solutions.season2017;

import solutions.Solution;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Day4a implements Solution {
    @Override
    public String solve(Scanner scan) {
        int validPassphrases = 0;
        while (scan.hasNext()) {
            String[] words = scan.nextLine().trim().split("\\s+");
            Set<String> usedWords = new HashSet<>();
            boolean valid = true;
            for (String word : words) {
                if (!usedWords.add(word)) {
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