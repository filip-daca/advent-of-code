package solutions.season2017;

import solutions.Solution;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day10b implements Solution {
    @Override
    public String solve(Scanner scan) {
        String input = scan.nextLine();
        List<Integer> lengths = new ArrayList<>();
        byte[] bytes = input.getBytes(Charset.forName("ASCII"));
        for (byte value : bytes) {
            lengths.add((int) value);
        }
        lengths.add(17);
        lengths.add(31);
        lengths.add(73);
        lengths.add(47);
        lengths.add(23);

        int[] values = new int[256];
        for (int i = 0; i < values.length; i++) {
            values[i] = i;
        }
        int index = 0;
        int skipSize = 0;
        for (int round = 0; round < 64; round++) {
            for (int length : lengths) {
                reverse(values, index, (index + length - 1) % values.length, length);
                index = (index + length + skipSize) % values.length;
                skipSize++;
            }
        }

        int[] denseHash = new int[16];
        for (int i = 0; i < denseHash.length; i++) {
            int j = i * 16;
            while (j < (i + 1) * 16) {
                denseHash[i] ^= values[j];
                j++;
            }
        }
        StringBuilder result = new StringBuilder();
        for (int value : denseHash) {
            if (value < 16) {
                result.append('0');
            }
            result.append(Integer.toHexString(value));
        }
        return result.toString();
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