package solutions.season2017;

import solutions.Solution;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Day6a implements Solution {
    @Override
    public String solve(Scanner scan) {
        String[] parts = scan.nextLine().trim().split("\\s+");
        Integer[] banks = Arrays.stream(parts).map(Integer::parseInt).toArray(Integer[]::new);

        int cycles = 0;
        Set<HashableArray<Integer>> states = new HashSet<>();
        HashableArray<Integer> state = new HashableArray<>(banks);
        while (!states.contains(state)) {
            states.add(state.clone());
            banks = state.getArray();

            int largestIndex = 0;
            for (int i = 0; i < banks.length; i++) {
                if (banks[i] > banks[largestIndex]) {
                    largestIndex = i;
                }
            }

            int blocks = banks[largestIndex];
            banks[largestIndex] = 0;
            while (blocks > 0) {
                largestIndex = (largestIndex + 1) % banks.length;
                banks[largestIndex]++;
                blocks--;
            }

            state = state.clone();
            cycles++;
        }
        return String.valueOf(cycles);
    }

    static class HashableArray<T> {
        private final T[] array;

        HashableArray(T[] array) {
            this.array = array;
        }

        @Override
        public boolean equals(Object object) {
            return object instanceof HashableArray<?> other && Arrays.deepEquals(array, other.array);
        }

        @Override
        public int hashCode() {
            return Arrays.deepHashCode(array);
        }

        public HashableArray<T> clone() {
            return new HashableArray<>(array.clone());
        }

        T[] getArray() {
            return array;
        }
    }
}