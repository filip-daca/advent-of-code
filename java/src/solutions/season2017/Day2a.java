package solutions.season2017;

import solutions.Solution;

import java.util.Arrays;
import java.util.Scanner;

public class Day2a implements Solution {
    @Override
    public String solve(Scanner scan) {
        int sum = 0;
        while (scan.hasNext()) {
            String[] numbers = scan.nextLine().trim().split("\\s+");
            int min = Arrays.stream(numbers).mapToInt(Integer::parseInt).min().getAsInt();
            int max = Arrays.stream(numbers).mapToInt(Integer::parseInt).max().getAsInt();
            sum += max - min;
        }
        return String.valueOf(sum);
    }
}