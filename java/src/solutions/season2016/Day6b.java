package solutions.season2016;

import solutions.Solution;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Day6b implements Solution {
    @Override
    public String solve(Scanner scan) {
        Locker locker = new Locker(8);
        while (scan.hasNext()) {
            locker.feed(scan.nextLine());
        }
        return locker.getPassword();
    }

    static class Locker {
        private int passwordLength;
        private Map<Character, Day4a.Letter>[] maps;

        @SuppressWarnings("unchecked")
        public Locker(int passwordLength) {
            this.passwordLength = passwordLength;
            maps = new Map[passwordLength];
            for (int i = 0; i < passwordLength; i++) {
                maps[i] = new HashMap<>();
            }
        }

        public void feed(String line) {
            for (int i = 0; i < passwordLength; i++) {
                char character = line.charAt(i);
                if (maps[i].containsKey(character)) {
                    maps[i].get(character).increment();
                } else {
                    maps[i].put(character, new Day4a.Letter(character));
                }
            }
        }

        public String getPassword() {
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < passwordLength; i++) {
                PriorityQueue<Day4a.Letter> queue = new PriorityQueue<>();
                queue.addAll(maps[i].values());
                Day4a.Letter lastLetter = queue.peek();
                while (queue.size() > 0) {
                    lastLetter = queue.poll();
                }
                result.append(lastLetter);
            }
            return result.toString();
        }
    }
}