package solutions.season2017;

import solutions.Solution;

import java.util.Scanner;

public class Day1b implements Solution {
    @Override
    public String solve(Scanner scan) {
        String input = scan.nextLine().trim();
        int[] digits = input.chars().map(Character::getNumericValue).toArray();

        int i = 0, j = digits.length / 2, sum = 0;
        while (i < digits.length) {
            if (digits[i] == digits[j]) {
                sum += digits[i];
            }
            i++;
            j = (j + 1) % digits.length;
        }
        return String.valueOf(sum);
    }
}