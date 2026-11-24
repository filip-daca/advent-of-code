package solutions.season2015;

import solutions.Solution;

import java.util.*;


public class Day19a implements Solution {

    @Override
    public String solve(Scanner sc) {

        Map<String, List<String>> rules = new HashMap<>();

        String line = sc.nextLine();
        while (!line.isBlank()) {
            String[] words = line.split(" ");
            if (!rules.containsKey(words[0])) {
                rules.put(words[0], new ArrayList<>());
            }
            rules.get(words[0]).add(words[2]);

            line = sc.nextLine();
        }

        String input = sc.nextLine();

        Set<String> solutions = new HashSet<>();

        for (Map.Entry<String, List<String>> e : rules.entrySet()) {
            for (String r : e.getValue()) {
                int i = input.indexOf(e.getKey());
                while (i < input.length() && i != -1) {
                    String a = input.substring(0, i);
                    String b = input.substring(i);
                    solutions.add(a + b.replaceFirst(e.getKey(), r));
                    i = input.indexOf(e.getKey(), i + 1);
                }
            }
        }

        return solutions.size() + "";
    }
}
