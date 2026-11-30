package solutions.season2016;

import solutions.Solution;

import java.util.Scanner;

public class Day2a implements Solution {
    @Override
    public String solve(Scanner scan) {
        Finger finger = new Finger();
        while (scan.hasNext()) {
            finger.execute(parseDirections(scan.nextLine()));
        }
        return finger.getCode();
    }

    private Direction[] parseDirections(String commands) {
        Direction[] directions = new Direction[commands.length()];
        for (int i = 0; i < commands.length(); i++) {
            directions[i] = Direction.valueOf(commands.substring(i, i + 1));
        }
        return directions;
    }

    static class Finger {
        private Location location;
        private StringBuilder code;

        public Finger() {
            location = new Location(1, 1);
            code = new StringBuilder();
        }

        public void execute(Direction[] directions) {
            for (Direction direction : directions) {
                location.move(direction);
            }
            code.append(getNumber());
        }

        private int getNumber() {
            return location.getY() * 3 + location.getX() + 1;
        }

        public String getCode() {
            return code.toString();
        }
    }

    static class Location {
        private int x;
        private int y;

        public Location(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void move(Direction direction) {
            switch (direction) {
                case U: y -= y > 0 ? 1 : 0; break;
                case D: y += y < 2 ? 1 : 0; break;
                case L: x -= x > 0 ? 1 : 0; break;
                case R: x += x < 2 ? 1 : 0; break;
            }
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }

    enum Direction {
        U, R, D, L
    }
}