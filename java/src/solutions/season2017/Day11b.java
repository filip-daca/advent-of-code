package solutions.season2017;

import solutions.Solution;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Day11b implements Solution {
    @Override
    public String solve(Scanner scan) {
        String input = scan.nextLine().trim();
        List<HexDirection> steps = Arrays.stream(input.split(","))
            .map(direction -> HexDirection.valueOf(direction.toUpperCase()))
            .collect(Collectors.toList());

        int x = 0, y = 0, z = 0, maxDistance = 0;
        for (HexDirection direction : steps) {
            switch (direction) {
                case N: y++; z--; break;
                case S: y--; z++; break;
                case SE: x++; y--; break;
                case NW: y++; x--; break;
                case NE: x++; z--; break;
                case SW: z++; x--; break;
            }
            int currentDistance = countDistance(x, y, z);
            if (currentDistance > maxDistance) {
                maxDistance = currentDistance;
            }
        }
        return String.valueOf(maxDistance);
    }

    private int countDistance(int x, int y, int z) {
        return Math.max(Math.max(Math.abs(x), Math.abs(y)), Math.abs(z));
    }

    enum HexDirection {
        N, NE, SE, S, SW, NW
    }
}