package solutions.season2015;

import solutions.Solution;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class Day19b implements Solution {

    Map<String, String> rules = new HashMap<>();

    private Integer reduceGreedy(String code, int steps) {
        if (code.equals("e")) {
            return steps;
        } else {
            for (Map.Entry<String, String> e : rules.entrySet()) {
                int i = code.indexOf(e.getKey());
                while (i < code.length() && i != -1) {
                    String a = code.substring(0, i);
                    String b = code.substring(i).replaceFirst(e.getKey(), e.getValue());
                    Integer subResult = reduceGreedy(a + b, steps + 1);
                    if (subResult != null) {
                        return subResult;
                    }
                    i = code.indexOf(e.getKey(), i + 1);
                }
            }
            return null;
        }
    }

    @Override
    public String solve(Scanner sc) {

        String line = sc.nextLine();
        while (!line.isBlank()) {
            String[] words = line.split(" ");
            rules.put(words[2], words[0]);
            line = sc.nextLine();
        }

        String input = sc.nextLine();

        return reduceGreedy(input, 0) + "";
    }
}
