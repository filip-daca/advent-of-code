package solutions.season2015;

import solutions.Solution;

import java.util.Scanner;


public class Day25a implements Solution {

    private final int COL = 3029;
    private final int ROW = 2947;
    private final long MUL = 252533;
    private final long DIV = 33554393;

    @Override
    public String solve(Scanner sc) {

        int row = 1;
        int col = 1;

        long val = 20151125;

        while (row != ROW || col != COL) {
            val = (val * MUL) % DIV;

            if (row == 1) {
                row = col + 1;
                col = 1;
            } else {
                col++;
                row--;
            }
        }

        return val + "";
    }
}
