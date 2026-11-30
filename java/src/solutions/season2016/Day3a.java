package solutions.season2016;

import solutions.Solution;

import java.util.Scanner;

public class Day3a implements Solution {
    @Override
    public String solve(Scanner scan) {
        int validTriangles = 0;
        while (scan.hasNext()) {
            int a = scan.nextInt();
            int b = scan.nextInt();
            int c = scan.nextInt();
            if (isValidTriangle(a, b, c)) {
                validTriangles++;
            }
        }
        return String.valueOf(validTriangles);
    }

    private boolean isValidTriangle(int a, int b, int c) {
        return a + b > c && a + c > b && b + c > a;
    }
}