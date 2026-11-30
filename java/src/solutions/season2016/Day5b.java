package solutions.season2016;

import solutions.Solution;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class Day5b implements Solution {
    private static final int PASS_LEN = 8;

    @Override
    public String solve(Scanner scan) {
        String doorId = scan.hasNext() ? scan.nextLine() : "";
        HashTool tool = new HashTool();
        int i = 0;
        int hashes = 0;
        char[] password = new char[PASS_LEN];
        while (hashes < PASS_LEN) {
            String hash = tool.getHash(doorId + i);
            if (isInteresting(hash)) {
                int position = tool.getPosition(hash);
                if (isValid(position) && password[position] == '\u0000') {
                    password[position] = hash.charAt(6);
                    hashes++;
                }
            }
            i++;
        }
        return new String(password);
    }

    private boolean isInteresting(String hash) {
        return hash.startsWith("00000");
    }

    private boolean isValid(int position) {
        return position >= 0 && position < PASS_LEN;
    }

    public static class HashTool {
        private static MessageDigest algorithm;

        {
            try {
                algorithm = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
                algorithm = null;
            }
        }

        public String getHash(String code) {
            byte[] bytesOfCode = null;
            try {
                bytesOfCode = code.getBytes("UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                return "";
            }
            byte[] theDigest = algorithm.digest(bytesOfCode);
            StringBuffer result = new StringBuffer();
            for (int i = 0; i < theDigest.length; ++i) {
                result.append(Integer.toHexString((theDigest[i] & 0xFF) | 0x100).substring(1, 3));
            }
            return result.toString();
        }

        public int getPosition(String hash) {
            if (Character.isDigit(hash.charAt(5))) {
                return Integer.parseInt("" + hash.charAt(5));
            } else {
                return -1;
            }
        }
    }
}