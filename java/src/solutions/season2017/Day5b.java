package solutions.season2017;

import solutions.Solution;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day5b implements Solution {
    @Override
    public String solve(Scanner scan) {
        List<Integer> offsets = new ArrayList<>();
        while (scan.hasNextInt()) {
            offsets.add(scan.nextInt());
        }

        int i = 0, steps = 0;
        while (i >= 0 && i < offsets.size()) {
            int distance = offsets.get(i);
            offsets.set(i, distance > 2 ? distance - 1 : distance + 1);
            i += distance;
            steps++;
        }
        return String.valueOf(steps);
    }
}