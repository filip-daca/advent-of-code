package solutions.season2015;

import solutions.Solution;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class Day16b implements Solution {

    @Override
    public String solve(Scanner sc) {

        Map<String, Integer> base = new HashMap<>();
        base.put("children", 3);
        base.put("cats", 7);
        base.put("samoyeds", 2);
        base.put("pomeranians", 3);
        base.put("akitas", 0);
        base.put("vizslas", 0);
        base.put("goldfish", 5);
        base.put("trees", 3);
        base.put("cars", 2);
        base.put("perfumes", 1);


        int i = 1;
        Integer sue = null;
        while (sc.hasNextLine() && sue == null) {
            String line = sc.nextLine();
            String[] words = line.split(" ");

            String prop1 = words[2].substring(0, words[2].length() - 1);
            Integer value1 = Integer.parseInt(words[3].substring(0, words[3].length() - 1));
            String prop2 = words[4].substring(0, words[4].length() - 1);
            Integer value2 = Integer.parseInt(words[5].substring(0, words[5].length() - 1));
            String prop3 = words[6].substring(0, words[6].length() - 1);
            Integer value3 = Integer.parseInt(words[7]);

            if (matches(prop1, value1, base) && matches(prop2, value2, base) && matches(prop3, value3, base)) {
                sue = i;
            }
            i++;
        }

        return sue + "";
    }

    private boolean matches(String prop, Integer value, Map<String, Integer> base) {
        if (prop.equals("cats") || prop.equals("trees")) {
            return value > base.get(prop);
        } else if (prop.equals("pomeranians") || prop.equals("goldfish")) {
            return value < base.get(prop);
        } else {
            return value.equals(base.get(prop));
        }
    }
}
