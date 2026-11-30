package solutions.season2016;

import solutions.Solution;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day8b implements Solution {
    @Override
    public String solve(Scanner scan) {
        Screen screen = new Screen(50, 6);
        while (scan.hasNext()) {
            screen.execute(CommandParser.parse(scan.nextLine()));
        }
        return screen.render();
    }

    static class Screen {
        private int xSize;
        private int ySize;
        private boolean[][] net;

        public Screen(int x, int y) {
            this.xSize = x;
            this.ySize = y;
            this.net = new boolean[y][x];
        }

        public void execute(Command command) {
            command.execute(net);
        }

        public String render() {
            StringBuilder output = new StringBuilder();
            for (int y = 0; y < ySize; y++) {
                if (y > 0) {
                    output.append('\n');
                }
                for (int x = 0; x < xSize; x++) {
                    output.append(net[y][x] ? '#' : '.');
                }
            }
            return output.toString();
        }

        public int countPixels() {
            int pixels = 0;
            for (int y = 0; y < ySize; y++) {
                for (int x = 0; x < xSize; x++) {
                    if (net[y][x]) {
                        pixels++;
                    }
                }
            }
            return pixels;
        }
    }

    static class CommandParser {
        public static Command parse(String s) {
            if (s.contains("rect")) {
                Pattern p = Pattern.compile("-?\\d+");
                Matcher m = p.matcher(s);
                m.find();
                int x = Integer.parseInt(m.group());
                m.find();
                int y = Integer.parseInt(m.group());
                return new CreateCommand(x, y);
            }
            if (s.contains("row")) {
                Pattern p = Pattern.compile("-?\\d+");
                Matcher m = p.matcher(s);
                m.find();
                int y = Integer.parseInt(m.group());
                m.find();
                int count = Integer.parseInt(m.group());
                return new RotateRowCommand(y, count);
            }
            if (s.contains("col")) {
                Pattern p = Pattern.compile("-?\\d+");
                Matcher m = p.matcher(s);
                m.find();
                int x = Integer.parseInt(m.group());
                m.find();
                int count = Integer.parseInt(m.group());
                return new RotateColCommand(x, count);
            }
            return null;
        }
    }

    interface Command {
        void execute(boolean[][] net);
    }

    static class CreateCommand implements Command {
        private int x;
        private int y;

        public CreateCommand(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public void execute(boolean[][] net) {
            for (int i = 0; i < y; i++) {
                for (int j = 0; j < x; j++) {
                    net[i][j] = true;
                }
            }
        }
    }

    static class RotateRowCommand implements Command {
        private int y;
        private int count;

        public RotateRowCommand(int y, int count) {
            this.y = y;
            this.count = count;
        }

        @Override
        public void execute(boolean[][] net) {
            boolean[] temp = new boolean[net[y].length];
            for (int i = 0; i < net[y].length; i++) {
                temp[i] = net[y][i];
            }
            for (int i = 0; i < net[y].length; i++) {
                net[y][(i + count) % net[y].length] = temp[i];
            }
        }
    }

    static class RotateColCommand implements Command {
        private int count;
        private int x;

        public RotateColCommand(int x, int count) {
            this.count = count;
            this.x = x;
        }

        @Override
        public void execute(boolean[][] net) {
            boolean[] temp = new boolean[net.length];
            for (int i = 0; i < net.length; i++) {
                temp[i] = net[i][x];
            }
            for (int i = 0; i < net.length; i++) {
                net[(i + count) % net.length][x] = temp[i];
            }
        }
    }
}