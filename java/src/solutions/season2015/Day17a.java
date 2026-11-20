package solutions.season2015;

import solutions.Solution;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Day17a implements Solution {

    private int distribute(List<Integer> l, int amount) {
        if (amount == 0) {
            return 1;
        } else if (amount < 0) {
            return 0;
        } else {
            int solutions = 0;
            for (int i = 0; i < l.size(); ++i) {
                int e = l.get(i);
                solutions += distribute(l.subList(i + 1, l.size()), amount - e);
            }
            return solutions;
        }
    }

    @Override
    public String solve(Scanner sc) {

        List<Integer> l = new ArrayList<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            l.add(Integer.parseInt(line));
        }

        int combinations = distribute(l, 150);

        return combinations + "";
    }


}
