package solutions.season2016;

import solutions.Solution;

import java.util.Scanner;

public class Day4b implements Solution {
    @Override
    public String solve(Scanner scan) {
        StringBuilder result = new StringBuilder();
        while (scan.hasNext()) {
            if (result.length() > 0) {
                result.append('\n');
            }
            result.append(new Room(scan.nextLine()));
        }
        return result.toString();
    }

    static class Room {
        private int number;
        private String roomName;

        public Room(String label) {
            number = Integer.parseInt(label.substring(label.lastIndexOf('-') + 1, label.indexOf('[')));
            roomName = decipherName(label.substring(0, label.lastIndexOf('-')));
        }

        private String decipherName(String caption) {
            StringBuilder result = new StringBuilder();
            for (char c : caption.toCharArray()) {
                result.append(decipherChar(c, number));
            }
            return result.toString();
        }

        private Object decipherChar(char c, int number) {
            if (c == '-') {
                return ' ';
            } else {
                return Character.valueOf((char) ('a' + (c - 'a' + number) % 26));
            }
        }

        @Override
        public String toString() {
            return roomName + " " + number;
        }
    }
}