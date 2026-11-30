package solutions.season2016;

import solutions.Solution;

import java.util.Scanner;

public class Day3b implements Solution {
    private static final int COLUMNS = 3;

    @Override
    public String solve(Scanner scan) {
        int validTriangles = 0;
        while (scan.hasNext()) {
            int[] edges = new int[COLUMNS * 3];
            for (int i = 0; i < edges.length && scan.hasNext(); i++) {
                edges[i] = scan.nextInt();
            }
            for (int i = 0; i < COLUMNS; i++) {
                if (isValidTriangle(edges[i], edges[i + COLUMNS], edges[i + COLUMNS * 2])) {
                    validTriangles++;
                }
            }
        }
        return String.valueOf(validTriangles);
    }

    private boolean isValidTriangle(int a, int b, int c) {
        return a + b > c && a + c > b && b + c > a;
    }
}