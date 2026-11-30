package solutions.season2016;

import solutions.Solution;

import java.util.Scanner;

public class Day5a implements Solution {
    private static final int PASS_LEN = 8;

    @Override
    public String solve(Scanner scan) {
        String doorId = scan.hasNext() ? scan.nextLine() : "";
        Day5b.HashTool tool = new Day5b.HashTool();
        int i = 0;
        StringBuilder password = new StringBuilder();
        while (password.length() < PASS_LEN) {
            String hash = tool.getHash(doorId + i);
            if (hash.startsWith("00000")) {
                password.append(hash.charAt(5));
            }
            i++;
        }
        return password.toString();
    }
}