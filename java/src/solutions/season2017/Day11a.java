package solutions.season2017;

import solutions.Solution;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Day11a implements Solution {
    @Override
    public String solve(Scanner scan) {
        String input = scan.nextLine().trim();
        List<HexDirection> steps = Arrays.stream(input.split(","))
            .map(direction -> HexDirection.valueOf(direction.toUpperCase()))
            .collect(Collectors.toList());

        int x = 0, y = 0, z = 0;
        int n = (int) steps.stream().filter(direction -> direction == HexDirection.N).count();
        int s = (int) steps.stream().filter(direction -> direction == HexDirection.S).count();
        int se = (int) steps.stream().filter(direction -> direction == HexDirection.SE).count();
        int nw = (int) steps.stream().filter(direction -> direction == HexDirection.NW).count();
        int ne = (int) steps.stream().filter(direction -> direction == HexDirection.NE).count();
        int sw = (int) steps.stream().filter(direction -> direction == HexDirection.SW).count();

        x += ne + se - nw - sw;
        y += n + nw - s - se;
        z += s + sw - n - ne;
        return String.valueOf(Math.max(Math.max(Math.abs(x), Math.abs(y)), Math.abs(z)));
    }

    enum HexDirection {
        N, NE, SE, S, SW, NW
    }
}