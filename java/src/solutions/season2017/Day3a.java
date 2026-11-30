package solutions.season2017;

import solutions.Solution;

import java.util.Scanner;

public class Day3a implements Solution {
    @Override
    public String solve(Scanner scan) {
        long n = Long.parseLong(scan.nextLine().trim());
        long radialDistance = 0;

        long i = 1;
        while (n > i * i) {
            i += 2;
            radialDistance++;
        }

        long j = i * i;
        while (j - (i - 1) >= n) {
            j -= i - 1;
        }

        long spiralDistance = Math.abs(j - i / 2 - n);
        return String.valueOf(radialDistance + spiralDistance);
    }
}