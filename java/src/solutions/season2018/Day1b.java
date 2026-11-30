package solutions.season2018;

import solutions.Solution;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Day1b implements Solution {
    @Override
    public String solve(Scanner scan) {
        List<String> lines = new LinkedList<>();
        while (scan.hasNext()) {
            lines.add(scan.nextLine());
        }
        return String.valueOf(findFirstDuplicateSum(lines));
    }

    private Integer findFirstDuplicateSum(List<String> lines) {
        int sum = 0;
        Set<Integer> sums = new HashSet<>();
        while (true) {
            for (String line : lines) {
                if (sums.contains(sum)) {
                    return sum;
                }
                sums.add(sum);
                sum += decode(line);
            }
        }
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