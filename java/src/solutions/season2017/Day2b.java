package solutions.season2017;

import solutions.Solution;

import java.util.Arrays;
import java.util.Scanner;

public class Day2b implements Solution {
    @Override
    public String solve(Scanner scan) {
        int sum = 0;
        while (scan.hasNext()) {
            String[] numbers = scan.nextLine().trim().split("\\s+");
            int[] values = Arrays.stream(numbers).mapToInt(Integer::parseInt).toArray();
            int i = 0;
            while (i < values.length) {
                int j = 0;
                while (j < values.length) {
                    if (i != j && values[i] % values[j] == 0) {
                        sum += values[i] < values[j] ? values[j] / values[i] : values[i] / values[j];
                        i = values.length;
                        break;
                    }
                    j++;
                }
                i++;
            }
        }
        return String.valueOf(sum);
    }
}