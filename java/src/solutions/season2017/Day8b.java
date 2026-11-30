package solutions.season2017;

import solutions.Solution;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Day8b implements Solution {
    @Override
    public String solve(Scanner scan) {
        List<Command> commands = new ArrayList<>();
        while (scan.hasNext()) {
            commands.add(new Command(scan.nextLine()));
        }

        int maxRegisterValue = 0;
        Map<String, Integer> registers = new HashMap<>();
        for (Command command : commands) {
            int conditionRegisterValue = safeGet(registers, command.conditionRegister);
            if (checkCondition(conditionRegisterValue, command.conditionValue, command.conditionOperator)) {
                int updatedValue = safeGet(registers, command.register) + command.value;
                registers.put(command.register, updatedValue);
                if (updatedValue > maxRegisterValue) {
                    maxRegisterValue = updatedValue;
                }
            }
        }
        return String.valueOf(maxRegisterValue);
    }

    private int safeGet(Map<String, Integer> registers, String name) {
        if (!registers.containsKey(name)) {
            registers.put(name, 0);
        }
        return registers.get(name);
    }

    private boolean checkCondition(int registerValue, int conditionValue, String operator) {
        switch (operator) {
            case "==": return registerValue == conditionValue;
            case "<=": return registerValue <= conditionValue;
            case ">=": return registerValue >= conditionValue;
            case ">": return registerValue > conditionValue;
            case "<": return registerValue < conditionValue;
            case "!=": return registerValue != conditionValue;
            default: return false;
        }
    }

    static class Command {
        private final String register;
        private final int value;
        private final String conditionRegister;
        private final String conditionOperator;
        private final int conditionValue;

        Command(String input) {
            String[] parts = input.split("\\s");
            register = parts[0];
            value = (parts[1].equals("dec") ? -1 : 1) * Integer.parseInt(parts[2]);
            conditionRegister = parts[4];
            conditionOperator = parts[5];
            conditionValue = Integer.parseInt(parts[6]);
        }
    }
}