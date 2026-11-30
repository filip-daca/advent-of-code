package solutions.season2016;

import solutions.Solution;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Day1b implements Solution {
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
        return agent.hasRepeatedLocation() ? String.valueOf(agent.getRepeatedLocationDistance()) : "";
    }

    static class Agent {
        private int x;
        private int y;
        private int facingDirection;
        private Set<Location> visitedLocations;
        private Integer repeatedLocationDistance;

        public Agent() {
            x = 0;
            y = 0;
            facingDirection = 0;
            visitedLocations = new HashSet<>();
            markMyLocation();
        }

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
                case N: y++; break;
                case S: y--; break;
                case E: x++; break;
                case W: x--; break;
            }
            markMyLocation();
            distance--;

            if (distance > 0) {
                walk(distance);
            }
        }

        private Direction checkCompass() {
            return Direction.values()[facingDirection];
        }

        private Location getLocation() {
            return new Location(x, y);
        }

        private void markMyLocation() {
            Location currentLocation = getLocation();
            if (visitedLocations.contains(currentLocation) && repeatedLocationDistance == null) {
                repeatedLocationDistance = currentLocation.getDistanceFromStart();
            }
            visitedLocations.add(getLocation());
        }

        public int getRepeatedLocationDistance() {
            return repeatedLocationDistance == null ? 0 : repeatedLocationDistance;
        }

        public boolean hasRepeatedLocation() {
            return repeatedLocationDistance != null;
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

    static class Location {
        private int x;
        private int y;

        public Location(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public String toString() {
            return "[" + x + ", " + y + "]";
        }

        public int getDistanceFromStart() {
            return Math.abs(x) + Math.abs(y);
        }

        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = prime * result + x;
            result = prime * result + y;
            return result;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null)
                return false;
            if (getClass() != obj.getClass())
                return false;
            Location other = (Location) obj;
            if (x != other.x)
                return false;
            if (y != other.y)
                return false;
            return true;
        }
    }

    enum Direction {
        N, E, S, W
    }

    enum Turn {
        L, R
    }
}