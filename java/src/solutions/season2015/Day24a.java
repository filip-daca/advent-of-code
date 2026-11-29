package solutions.season2015;

import solutions.Solution;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;


public class Day24a implements Solution {

    private List<List<Integer>> subList(List<Integer> a, int remain, int size, int bestSize) {
        List<List<Integer>> result = new LinkedList<>();
        if (remain == 0) {
            result.add(new LinkedList<>());
        } else if (remain > 0 && a.size() > 1 && size <= bestSize) {
            for (int i = 0; i < a.size(); ++i) {
                if (a.get(i) <= remain) {
                    int e = a.remove(i);
                    for (List<Integer> subresult : subList(a, remain - e, size + 1, bestSize)) {
                        subresult.add(e);
                        result.add(subresult);
                        bestSize = Math.min(bestSize, subresult.size());
                    }
                    a.add(i, e);
                }
            }
        }
        return result;
    }

    private boolean works(List<Integer> a, int remain) {
        if (remain == 0) {
            return true;
        } else if (remain > 0 && a.size() > 1) {
            for (int i = 0; i < a.size(); ++i) {
                if (a.get(i) <= remain) {
                    int e = a.remove(i);
                    if (works(a, remain - e)) {
                        return true;
                    }
                    a.add(i, e);
                }
            }
        }
        return false;
    }

    @Override
    public String solve(Scanner sc) {

        List<Integer> a = new ArrayList<>();

        int sum = 0;

        while (sc.hasNextLine()) {
            int n = Integer.parseInt(sc.nextLine());
            sum += n;
            a.add(n);
        }

        int part = sum / 3;

        List<List<Integer>> leads = subList(a, part, 0, Integer.MAX_VALUE);
        List<List<Integer>> workingLeads = new ArrayList<>();
        for (List<Integer> lead : leads) {
            List<Integer> b = new ArrayList<>();
            for (int e : a) {
                if (!lead.contains(e)) {
                    b.add(e);
                }
            }
            if (works(b, part)) {
                workingLeads.add(lead);
            }
        }

        int minLeadLength = workingLeads.get(0).size();
        for (List<Integer> lead : workingLeads) {
            minLeadLength = Math.min(minLeadLength, lead.size());
        }

        long minEntropy = Long.MAX_VALUE;
        for (List<Integer> lead : workingLeads) {
            if (lead.size() == minLeadLength) {
                long entropy = lead.get(0);
                for (int i = 1; i < lead.size(); ++i) {
                    entropy *= lead.get(i);
                }
                minEntropy = Math.min(minEntropy, entropy);
            }
        }

        return minEntropy + "";
    }
}
