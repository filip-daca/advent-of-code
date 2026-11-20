package solutions.season2015;

import solutions.Solution;

import java.util.Scanner;


public class Day18b implements Solution {

    @Override
    public String solve(Scanner sc) {

        boolean[][] a = new boolean[100][100];
        boolean[][] b = new boolean[100][100];
        boolean[][] tmp;

        int row = 0;
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            for (int x = 0; x < line.length(); ++x) {
                a[row][x] = line.charAt(x) == '#';
            }
            ++row;
        }

        for (int i = 0; i < 100; ++i) {
            for (int x = 0; x < 100; ++x) {
                for (int y = 0; y < 100; ++y) {
                    int count = 0;
                    if (x > 0) {
                        if (y > 0 && a[y - 1][x - 1]) {
                            count++;
                        }
                        if (a[y][x - 1]) {
                            count++;
                        }
                        if (y < 100 - 1 && a[y + 1][x - 1]) {
                            count++;
                        }
                    }
                    if (y > 0 && a[y - 1][x]) {
                        count++;
                    }
                    if (y < 100 - 1 && a[y + 1][x]) {
                        count++;
                    }
                    if (x < 100 - 1) {
                        if (y > 0 && a[y - 1][x + 1]) {
                            count++;
                        }
                        if (a[y][x + 1]) {
                            count++;
                        }
                        if (y < 100 - 1 && a[y + 1][x + 1]) {
                            count++;
                        }
                    }
                    b[y][x] = a[y][x];
                    if (!a[y][x] && count == 3) {
                        b[y][x] = true;
                    } else if (a[y][x] && count != 2 && count != 3) {
                        b[y][x] = false;
                    }
                    if (x == 0 && y == 0 ||
                            x == 0 && y == 100 - 1 ||
                            x == 100 - 1 && y == 0 ||
                            x == 100 - 1 && y == 100 - 1) {
                        b[y][x] = true;
                    }
                }
            }

            tmp = b;
            b = a;
            a = tmp;
        }

        int count = 0;
        for (int x = 0; x < 100; ++x) {
            for (int y = 0; y < 100; ++y) {
                if (a[y][x]) {
                    count++;
                }
            }
        }

        return count + "";
    }


}
