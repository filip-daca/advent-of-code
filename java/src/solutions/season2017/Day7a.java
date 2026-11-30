package solutions.season2017;

import solutions.Solution;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day7a implements Solution {
    @Override
    public String solve(Scanner scan) {
        List<Command> commands = new ArrayList<>();
        while (scan.hasNext()) {
            commands.add(new Command(scan.nextLine()));
        }

        Map<String, Node> nodes = new HashMap<>();
        commands.forEach(command -> nodes.put(command.getNodeName(), new Node(command.getNodeName(), command.getNodeWeight())));
        commands.forEach(command -> {
            if (command.getChildrenNames() != null) {
                Node parent = nodes.get(command.getNodeName());
                command.getChildrenNames().forEach(name -> parent.addChild(nodes.get(name)));
            }
        });

        Node root = nodes.get(commands.get(0).getNodeName());
        while (root.getParent() != null) {
            root = root.getParent();
        }
        return root.getName();
    }

    static class Command {
        private final String nodeName;
        private final int nodeWeight;
        private List<String> childrenNames;

        Command(String input) {
            Matcher matcher = Pattern.compile("(\\w+?)\\s\\((\\d+?)\\)").matcher(input);
            matcher.find();
            nodeName = matcher.group(1);
            nodeWeight = Integer.parseInt(matcher.group(2));
            if (input.contains("->")) {
                input = input.substring(input.lastIndexOf('>') + 2);
                childrenNames = Arrays.asList(input.split(", "));
            }
        }

        String getNodeName() {
            return nodeName;
        }

        int getNodeWeight() {
            return nodeWeight;
        }

        List<String> getChildrenNames() {
            return childrenNames;
        }
    }

    static class Node {
        private final String name;
        private final int weight;
        private Node parent;
        private final List<Node> children = new ArrayList<>();

        Node(String name, int weight) {
            this.name = name;
            this.weight = weight;
        }

        void addChild(Node child) {
            children.add(child);
            child.parent = this;
        }

        String getName() {
            return name;
        }

        Node getParent() {
            return parent;
        }
    }
}