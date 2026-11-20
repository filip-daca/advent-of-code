package solutions.season2015;

import solutions.Solution;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Day17b implements Solution {

    private List<Integer> distribute(List<Integer> l, int amount, int containersUsed) {
        if (amount == 0) {
            return List.of(containersUsed);
        } else if (amount < 0) {
            return List.of();
        } else {
            List<Integer> containerCounts = new ArrayList<>();
            for (int i = 0; i < l.size(); ++i) {
                int e = l.get(i);
                containerCounts.addAll(distribute(l.subList(i + 1, l.size()), amount - e, containersUsed + 1));
            }
            return containerCounts;
        }
    }

    @Override
    public String solve(Scanner sc) {

        List<Integer> l = new ArrayList<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            l.add(Integer.parseInt(line));
        }

        List<Integer> combinations = distribute(l, 150, 0);
        int minimum = combinations.getFirst();
        for (int c : combinations) {
            minimum = Math.min(c, minimum);
        }

        int numberOfMinimum = 0;
        for (int c : combinations) {
            if (c == minimum) {
                numberOfMinimum++;
            }
        }


        return numberOfMinimum + "";
    }


}
