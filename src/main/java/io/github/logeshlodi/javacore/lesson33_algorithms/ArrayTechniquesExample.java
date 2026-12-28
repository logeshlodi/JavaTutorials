package io.github.logeshlodi.javacore.lesson33_algorithms;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Lesson 33.4: four techniques that turn many O(n^2) questions into O(n).
 *
 * <ul>
 *   <li>Two pointers: on a sorted array, move a left and a right index towards each other.</li>
 *   <li>Sliding window: keep a running total of the last k elements instead of adding them again.</li>
 *   <li>Prefix sums: precompute running totals once, then answer any range total in O(1).</li>
 *   <li>Counting with a map: one pass, a count per key.</li>
 * </ul>
 */
public class ArrayTechniquesExample {

    /** Two pointers: indexes of two values in a sorted array that add up to target. */
    static Optional<int[]> pairWithSum(int[] sorted, int target) {
        int left = 0;
        int right = sorted.length - 1;
        while (left < right) {
            int sum = sorted[left] + sorted[right];
            if (sum == target) {
                return Optional.of(new int[] {left, right});
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return Optional.empty();
    }

    /** One pass with a map: indexes of two values that add up to target, in any order. */
    static Optional<int[]> twoSum(int[] values, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            Integer other = seen.get(target - values[i]);
            if (other != null) {
                return Optional.of(new int[] {other, i});
            }
            seen.put(values[i], i);
        }
        return Optional.empty();
    }

    /** Sliding window: the largest total of any k consecutive values. */
    static long maxWindowSum(int[] values, int k) {
        if (k <= 0 || k > values.length) {
            throw new IllegalArgumentException("k must be between 1 and the array length");
        }
        long window = 0;
        for (int i = 0; i < k; i++) {
            window += values[i];
        }
        long best = window;
        for (int i = k; i < values.length; i++) {
            window += values[i] - values[i - k]; // add the new value, drop the oldest
            best = Math.max(best, window);
        }
        return best;
    }

    /** Prefix sums: prefix[i] is the total of the first i values, so a range total is one subtraction. */
    static long[] prefixSums(int[] values) {
        long[] prefix = new long[values.length + 1];
        for (int i = 0; i < values.length; i++) {
            prefix[i + 1] = prefix[i] + values[i];
        }
        return prefix;
    }

    static long rangeSum(long[] prefix, int fromInclusive, int toExclusive) {
        return prefix[toExclusive] - prefix[fromInclusive];
    }

    /** Counting with a map: how often each character appears, in the order first seen. */
    static Map<Character, Integer> characterCounts(String text) {
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char c : text.toCharArray()) {
            counts.merge(c, 1, Integer::sum);
        }
        return counts;
    }

    /** The first character that appears only once, a classic interview question. */
    static Optional<Character> firstUnique(String text) {
        return characterCounts(text).entrySet().stream().filter(e -> e.getValue() == 1).map(Map.Entry::getKey)
                .findFirst();
    }

    public static void main(String[] args) {
        int[] sortedAmounts = {100, 250, 400, 650, 900};
        pairWithSum(sortedAmounts, 1050).ifPresent(p -> System.out.println("pair for 1050: indexes " + p[0] + ", " + p[1]));
        twoSum(new int[] {7, 2, 11, 15}, 9).ifPresent(p -> System.out.println("two sum for 9: indexes " + p[0] + ", " + p[1]));
        int[] dailyPayments = {3, 8, 1, 9, 4, 6};
        System.out.println("best 3-day total: " + maxWindowSum(dailyPayments, 3));
        long[] prefix = prefixSums(dailyPayments);
        System.out.println("days 2 to 4 total: " + rangeSum(prefix, 1, 4));
        System.out.println("counts in 'payments': " + characterCounts("payments"));
        System.out.println("first unique in 'swiss': " + firstUnique("swiss").orElse('-'));
    }
}
