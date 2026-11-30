package solutions.season2018;

import solutions.Solution;

import java.util.Scanner;

public class Day1a implements Solution {
    @Override
    public String solve(Scanner scan) {
        int sum = 0;
        while (scan.hasNext()) {
            sum += decode(scan.nextLine());
        }
        return String.valueOf(sum);
    }

    private int decode(String line) {
        int result = Integer.parseInt(line.substring(1));
        if (line.charAt(0) == '-') {
            return -result;
        } else {
            return result;
        }
    }
}