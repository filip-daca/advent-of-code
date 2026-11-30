package solutions.season2017;

import solutions.Solution;

import java.util.Scanner;

public class Day9b implements Solution {
    @Override
    public String solve(Scanner scan) {
        StringBuilder input = new StringBuilder();
        while (scan.hasNextLine()) {
            input.append(scan.nextLine());
        }

        boolean scanningGarbage = false;
        boolean ignoringNext = false;
        int garbageCleaned = 0;
        for (int i = 0; i < input.length(); i++) {
            char character = input.charAt(i);
            if (scanningGarbage) {
                if (ignoringNext) {
                    ignoringNext = false;
                } else if (character == '>') {
                    scanningGarbage = false;
                } else if (character == '!') {
                    ignoringNext = true;
                } else {
                    garbageCleaned++;
                }
            } else if (character == '<') {
                scanningGarbage = true;
            }
        }
        return String.valueOf(garbageCleaned);
    }
}