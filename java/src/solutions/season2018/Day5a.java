package solutions.season2018;

import solutions.Solution;

import java.util.Scanner;

public class Day5a implements Solution {
    @Override
    public String solve(Scanner scan) {
        StringBuilder result = new StringBuilder();
        while (scan.hasNext()) {
            if (result.length() > 0) {
                result.append(System.lineSeparator());
            }
            result.append(tryCompressing(scan.nextLine()).length());
        }
        return result.toString();
    }

    private String compact(String line) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < line.length() - 1) {
            String a = String.valueOf(line.charAt(i));
            String b = String.valueOf(line.charAt(i + 1));

            if (!a.equals(b) && (a.toUpperCase().equals(b) || a.equals(b.toUpperCase()))) {
                i++;
            } else {
                sb.append(a);
            }
            i++;
        }
        if (i < line.length()) {
            sb.append(line.charAt(i));
        }
        return sb.toString();
    }

    private String tryCompressing(String line) {
        String result = compact(line);
        if (result.length() < line.length()) {
            return tryCompressing(result);
        } else {
            return line;
        }
    }
}