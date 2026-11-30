package solutions.season2016;

import solutions.Solution;

import java.util.Map;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.TreeMap;

public class Day4a implements Solution {
    @Override
    public String solve(Scanner scan) {
        int sumOfIds = 0;
        while (scan.hasNext()) {
            Room room = new Room(scan.nextLine());
            if (room.isValid()) {
                sumOfIds += room.getNumber();
            }
        }
        return String.valueOf(sumOfIds);
    }

    static class Room {
        private static final int CHECKSUM_SIZE = 5;

        private int number;
        private String checksum;
        private Map<Character, Letter> letters;

        public Room(String label) {
            number = Integer.parseInt(label.substring(label.lastIndexOf('-') + 1, label.indexOf('[')));
            checksum = label.substring(label.indexOf('[') + 1, label.indexOf(']'));
            letters = new TreeMap<>();
            collectLetters(label.substring(0, label.lastIndexOf('-')));
        }

        private void collectLetters(String caption) {
            for (char character : caption.toCharArray()) {
                if (character == '-') {
                    continue;
                }
                if (letters.containsKey(character)) {
                    letters.get(character).increment();
                } else {
                    letters.put(character, new Letter(character));
                }
            }
        }

        private String computeChecksum() {
            PriorityQueue<Letter> queue = new PriorityQueue<>();
            queue.addAll(letters.values());
            StringBuilder result = new StringBuilder();
            while (result.length() < CHECKSUM_SIZE && !queue.isEmpty()) {
                result.append(queue.poll());
            }
            return result.toString();
        }

        public boolean isValid() {
            return checksum.equals(computeChecksum());
        }

        public int getNumber() {
            return number;
        }
    }

    public static class Letter implements Comparable<Letter> {
        private char character;
        private int occurances;

        public Letter(char character) {
            this.character = character;
            this.occurances = 1;
        }

        @Override
        public String toString() {
            return String.valueOf(character);
        }

        @Override
        public int compareTo(Letter other) {
            if (occurances == other.occurances) {
                return Character.compare(character, other.character);
            } else {
                return Integer.compare(other.occurances, occurances);
            }
        }

        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = prime * result + character;
            return result;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj)
                return true;
            if (obj == null)
                return false;
            if (getClass() != obj.getClass())
                return false;
            Letter other = (Letter) obj;
            if (character != other.character)
                return false;
            return true;
        }

        public void increment() {
            occurances++;
        }
    }
}