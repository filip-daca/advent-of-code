package solutions.season2016;

import solutions.Solution;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Day1a implements Solution {
    @Override
    public String solve(Scanner scan) {
        List<Command> commands = new LinkedList<>();
        while (scan.hasNext()) {
            commands.add(new Command(scan.next()));
        }

        Agent agent = new Agent();
        for (Command command : commands) {
            agent.execute(command);
        }
        return String.valueOf(agent.getDistanceFromStart());
    }

    static class Agent {
        private int x = 0;
        private int y = 0;
        private int facingDirection = 0;

        public void execute(Command command) {
            turn(command.getTurn());
            walk(command.getDistance());
        }

        private void turn(Turn turn) {
            switch (turn) {
                case L: facingDirection = Math.floorMod(facingDirection - 1, 4); break;
                case R: facingDirection = Math.floorMod(facingDirection + 1, 4); break;
            }
        }

        private void walk(int distance) {
            switch (checkCompass()) {
                case N: y += distance; break;
                case S: y -= distance; break;
                case E: x += distance; break;
                case W: x -= distance; break;
            }
        }

        private Direction checkCompass() {
            return Direction.values()[facingDirection];
        }

        public int getDistanceFromStart() {
            return Math.abs(x) + Math.abs(y);
        }
    }

    static class Command {
        private int distance;
        private Turn turn;

        public Command(String commandString) {
            commandString = commandString.replace(",", "");
            turn = Turn.valueOf(commandString.substring(0, 1));
            distance = Integer.parseInt(commandString.substring(1));
        }

        public int getDistance() {
            return distance;
        }

        public Turn getTurn() {
            return turn;
        }
    }

    enum Direction {
        N, E, S, W
    }

    enum Turn {
        L, R
    }
}