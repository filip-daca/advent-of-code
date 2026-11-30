package solutions.season2017;

import solutions.Solution;

import java.util.Scanner;

public class Day3b implements Solution {
    @Override
    public String solve(Scanner scan) {
        long n = Long.parseLong(scan.nextLine().trim());
        long[][] values = new long[1000][1000];
        int x = 500, y = 500;
        values[y][x] = 1;
        x++;

        long value = 1;
        while (value <= n) {
            value = getSiblingsSum(values, x, y);
            values[y][x] = value;

            if (emptyLeft(values, x, y) && emptyUp(values, x, y) && !emptyDown(values, x, y)) {
                x--;
            } else if (emptyUp(values, x, y) && emptyRight(values, x, y) && !emptyLeft(values, x, y)) {
                y--;
            } else if (emptyRight(values, x, y) && emptyDown(values, x, y) && !emptyUp(values, x, y)) {
                x++;
            } else {
                y++;
            }
        }
        return String.valueOf(value);
    }

    private long getSiblingsSum(long[][] values, int x, int y) {
        return values[y - 1][x - 1] + values[y - 1][x] + values[y - 1][x + 1]
            + values[y][x - 1] + values[y][x + 1]
            + values[y + 1][x - 1] + values[y + 1][x] + values[y + 1][x + 1];
    }

    private boolean emptyDown(long[][] values, int x, int y) {
        return values[y + 1][x] == 0;
    }

    private boolean emptyRight(long[][] values, int x, int y) {
        return values[y][x + 1] == 0;
    }

    private boolean emptyUp(long[][] values, int x, int y) {
        return values[y - 1][x] == 0;
    }

    private boolean emptyLeft(long[][] values, int x, int y) {
        return values[y][x - 1] == 0;
    }
}