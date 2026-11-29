package solutions.season2015;

import solutions.Solution;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Day23a implements Solution {

    @Override
    public String solve(Scanner sc) {

        List<String> instructions = new ArrayList<>();

        while (sc.hasNextLine()) {
            instructions.add(sc.nextLine());
        }

        int a = 0;
        int b = 0;
        int i = 0;
        while (i >= 0 && i < instructions.size()) {
            String inst = instructions.get(i);
            String[] s = inst.split(" ");

            if (s[0].equals("hlf")) {
                if (s[1].equals("a")) {
                    a = a / 2;
                } else {
                    b = b / 2;
                }
                i++;
            } else if (s[0].equals("tpl")) {
                if (s[1].equals("a")) {
                    a = a * 3;
                } else {
                    b = b * 3;
                }
                i++;
            } else if (s[0].equals("inc")) {
                if (s[1].equals("a")) {
                    a = a + 1;
                } else {
                    b = b + 1;
                }
                i++;
            } else if (s[0].equals("jmp")) {
                i += Integer.parseInt(s[1]);
            } else if (s[0].equals("jie")) {
                if (s[1].startsWith("a") && a % 2 == 0) {
                    i += Integer.parseInt(s[2]);
                } else if (s[1].startsWith("b") && b % 2 == 0) {
                    i += Integer.parseInt(s[2]);
                } else {
                    i++;
                }
            } else if (s[0].equals("jio")) {
                if (s[1].startsWith("a") && a == 1) {
                    i += Integer.parseInt(s[2]);
                } else if (s[1].startsWith("b") && b == 1) {
                    i += Integer.parseInt(s[2]);
                } else {
                    i++;
                }
            }
        }

        return b + "";
    }
}
