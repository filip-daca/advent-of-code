package solutions.season2015;

import solutions.Solution;

import java.util.Scanner;


public class Day20b implements Solution {

    @Override
    public String solve(Scanner sc) {

        int max = 2900000;

        int[] h = new int[max];

        for (int e = 0; e < max; ++e) {
            for (int j = e; j < max && j < 50 * (e + 1); j += e + 1) {
                h[j] += e * 11;
            }
        }

        for (int i = 0; i < max; i++) {
            if (h[i] >= 29000000) {
                return (i + 1) + "";
            }
        }

        return max + "";
    }
}
