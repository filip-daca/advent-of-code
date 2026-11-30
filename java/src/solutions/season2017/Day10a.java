package solutions.season2017;

import solutions.Solution;

import java.util.Arrays;
import java.util.Scanner;

public class Day10a implements Solution {
    @Override
    public String solve(Scanner scan) {
        String input = scan.nextLine().trim();
        int[] values = new int[256];
        for (int i = 0; i < values.length; i++) {
            values[i] = i;
        }

        int index = 0;
        int skipSize = 0;
        for (String lengthString : input.split(",")) {
            int length = Integer.parseInt(lengthString);
            reverse(values, index, (index + length - 1) % values.length, length);
            index = (index + length + skipSize) % values.length;
            skipSize++;
        }
        return String.valueOf(values[0] * values[1]);
    }

    private void reverse(int[] values, int i, int j, int distance) {
        if (distance <= 1) {
            return;
        }
        int value = values[i];
        values[i] = values[j];
        values[j] = value;
        reverse(values, (i + 1) % values.length, Math.floorMod(j - 1, values.length), distance - 2);
    }
}