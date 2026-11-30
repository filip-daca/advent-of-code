package solutions.season2017;

import solutions.Solution;

import java.util.Scanner;

public class Day9a implements Solution {
    @Override
    public String solve(Scanner scan) {
        StringBuilder input = new StringBuilder();
        while (scan.hasNextLine()) {
            input.append(scan.nextLine());
        }

        StringBuilder filtered = new StringBuilder();
        boolean scanningGarbage = false;
        boolean ignoringNext = false;
        for (int i = 0; i < input.length(); i++) {
            char character = input.charAt(i);
            if (scanningGarbage) {
                if (ignoringNext) {
                    ignoringNext = false;
                } else if (character == '>') {
                    scanningGarbage = false;
                } else if (character == '!') {
                    ignoringNext = true;
                }
            } else if (character == '<') {
                scanningGarbage = true;
            } else {
                filtered.append(character);
            }
        }

        int score = 0;
        int depth = 1;
        for (int i = 0; i < filtered.length(); i++) {
            if (filtered.charAt(i) == '{') {
                score += depth;
                depth++;
            } else if (filtered.charAt(i) == '}') {
                depth--;
            }
        }
        return String.valueOf(score);
    }
}