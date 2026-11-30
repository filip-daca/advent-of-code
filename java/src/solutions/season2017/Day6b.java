package solutions.season2017;

import solutions.Solution;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Day6b implements Solution {
    @Override
    public String solve(Scanner scan) {
        String[] parts = scan.nextLine().trim().split("\\s+");
        Integer[] banks = Arrays.stream(parts).map(Integer::parseInt).toArray(Integer[]::new);

        int cycles = 0;
        Map<HashableArray<Integer>, Integer> states = new HashMap<>();
        HashableArray<Integer> state = new HashableArray<>(banks);
        while (!states.containsKey(state)) {
            states.put(state.clone(), cycles);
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
        return String.valueOf(cycles - states.get(state));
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