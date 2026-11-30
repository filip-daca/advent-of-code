package solutions.season2016;

import solutions.Solution;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day10a implements Solution {
    @Override
    public String solve(Scanner scan) {
        Bots bots = new Bots();
        while (scan.hasNext()) {
            bots.addCommand(CommandParser.parse(scan.nextLine()));
        }
        bots.run();
        return String.valueOf(bots.getComparisonBot());
    }

    static class Bot {
        private Integer low = null;
        private Integer hi = null;
        int id;
        private boolean comparedTargetChips;

        public Bot(int id) {
            this.id = id;
        }

        public void take(int chip) {
            if (low == null) {
                low = chip;
            } else {
                if (low > chip) {
                    hi = low;
                    low = chip;
                } else {
                    hi = chip;
                }
                if (low == 17 && hi == 61) {
                    comparedTargetChips = true;
                }
            }
        }

        public boolean give(boolean lowOutput, boolean hiOutput, Bot lowBot, Bot hiBot) {
            if (low == null || hi == null) {
                return false;
            }
            if (!lowOutput && !lowBot.canTake()) {
                return false;
            }
            if (!hiOutput && !hiBot.canTake()) {
                return false;
            }
            if (!lowOutput) {
                lowBot.take(low);
            }
            if (!hiOutput) {
                hiBot.take(hi);
            }
            low = null;
            hi = null;
            return true;
        }

        public boolean canTake() {
            return low == null || hi == null;
        }
    }

    static class Bots {
        private Map<Integer, Bot> bots;
        List<Command> commands;

        public Bots() {
            bots = new HashMap<>();
            commands = new LinkedList<>();
        }

        public void addCommand(Command command) {
            commands.add(command);
        }

        public Bot get(int id) {
            if (bots.get(id) == null) {
                bots.put(id, new Bot(id));
            }
            return bots.get(id);
        }

        public void run() {
            while (!commands.isEmpty()) {
                Command command = commands.remove(0);
                if (!command.execute(this)) {
                    commands.add(command);
                }
            }
        }

        public int getComparisonBot() {
            for (Bot bot : bots.values()) {
                if (bot.comparedTargetChips) {
                    return bot.id;
                }
            }
            return -1;
        }
    }

    static abstract class Command {
        protected int botId;

        public abstract boolean execute(Bots bots);
    }

    static class CommandParser {
        public static Command parse(String s) {
            Pattern p = Pattern.compile("-?\\d+");
            Matcher m = p.matcher(s);
            if (s.contains("value")) {
                m.find();
                int value = Integer.parseInt(m.group());
                m.find();
                int botId = Integer.parseInt(m.group());
                return new InitBotCommand(value, botId);
            }
            if (s.contains("gives")) {
                m.find();
                int botId = Integer.parseInt(m.group());
                m.find();
                int lowValue = Integer.parseInt(m.group());
                m.find();
                int hiValue = Integer.parseInt(m.group());
                boolean lowOutput = s.contains("low to output");
                boolean hiOutput = s.contains("high to output");
                return new GiveCommand(botId, lowOutput, lowValue, hiOutput, hiValue);
            }
            return null;
        }
    }

    static class GiveCommand extends Command {
        int lowBotId;
        int hiBotId;
        boolean lowOutput;
        boolean hiOutput;

        public GiveCommand(int botId, boolean lowOutput, int lowBotId, boolean hiOutput, int hiBotId) {
            this.botId = botId;
            this.lowOutput = lowOutput;
            this.lowBotId = lowBotId;
            this.hiOutput = hiOutput;
            this.hiBotId = hiBotId;
        }

        @Override
        public boolean execute(Bots bots) {
            return bots.get(botId).give(lowOutput, hiOutput, bots.get(lowBotId), bots.get(hiBotId));
        }
    }

    static class InitBotCommand extends Command {
        int value;

        public InitBotCommand(int value, int botId) {
            this.botId = botId;
            this.value = value;
        }

        @Override
        public boolean execute(Bots bots) {
            if (bots.get(botId).canTake()) {
                bots.get(botId).take(value);
                return true;
            } else {
                return false;
            }
        }
    }
}