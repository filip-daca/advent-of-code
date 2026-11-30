package solutions.season2016;

import solutions.Solution;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day9b implements Solution {
    @Override
    public String solve(Scanner scan) {
        Tokenizer tokenizer = new Tokenizer();
        while (scan.hasNext()) {
            tokenizer.feed(scan.nextLine());
        }
        return String.valueOf(tokenizer.getLength());
    }

    static class Tokenizer {
        List<Token> tokens = new ArrayList<>();
        long length = 0;

        public void feed(String line) {
            Pattern p = Pattern.compile("(?:\\((\\d+?)x(\\d+?)\\))|([a-zA-Z]+)");
            Matcher m = p.matcher(line);
            while (m.find()) {
                if (m.group(3) != null) {
                    tokens.add(new StringToken(m.group(3)));
                } else {
                    tokens.add(new MultiplicationToken(Integer.parseInt(m.group(1)), Integer.parseInt(m.group(2))));
                }
            }
        }

        private void decompress() {
            Stack<Token> tokenStack = new Stack<>();
            tokens.forEach(t -> tokenStack.insertElementAt(t, 0));
            while (tokenStack.size() > 0) {
                Token token = tokenStack.pop();
                Multiplier multiplier = token.getMultiplier();
                multiplier.multiply(tokenStack);
                length += token.getCodeLength();
            }
        }

        public long getLength() {
            decompress();
            return length;
        }
    }

    static abstract class Token {
        public int getTokenLength() {
            return toString().length();
        }

        public Token getPart(int scope) {
            if (scope <= getTokenLength()) {
                return new StringToken(toString().substring(0, scope));
            } else {
                return this;
            }
        }

        public Token getRemains(int scope) {
            return new StringToken(toString().substring(scope));
        }

        public abstract Multiplier getMultiplier();

        public abstract int getCodeLength();
    }

    static class StringToken extends Token {
        private String s;

        public StringToken(String s) {
            this.s = s;
        }

        @Override
        public String toString() {
            return s;
        }

        @Override
        public Multiplier getMultiplier() {
            return new Multiplier(0, 0);
        }

        @Override
        public int getCodeLength() {
            return getTokenLength();
        }
    }

    static class Multiplier {
        int len;
        int count;

        public Multiplier(int len, int count) {
            this.len = len;
            this.count = count;
        }

        public void setLen(int len) {
            this.len = len;
        }

        public int getLen() {
            return len;
        }

        public int getCount() {
            return count;
        }

        public void multiply(Stack<Token> tokens) {
            List<Token> newTokens = new ArrayList<>();
            while (len > 0) {
                Token token = tokens.pop();
                Token tokenPart = token.getPart(len);
                newTokens.add(tokenPart);
                if (len < token.getTokenLength()) {
                    tokens.push(token.getRemains(len));
                }
                len -= token.getTokenLength();
            }
            while (count > 0) {
                for (int i = newTokens.size() - 1; i >= 0; i--) {
                    tokens.push(newTokens.get(i));
                }
                count--;
            }
        }
    }

    static class MultiplicationToken extends Token {
        private int len;
        private int count;

        public MultiplicationToken(int fragmentLength, int count) {
            this.len = fragmentLength;
            this.count = count;
        }

        @Override
        public String toString() {
            return "(" + len + "x" + count + ")";
        }

        @Override
        public Multiplier getMultiplier() {
            return new Multiplier(len, count);
        }

        @Override
        public int getCodeLength() {
            return 0;
        }
    }
}