package io.github.logeshlodi.javacore.lesson33_algorithms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Lesson 33.5: recursion. A recursive method has a base case that stops and a step that moves towards it.
 *
 * <ul>
 *   <li>Plain recursion: factorial, reversing a string.</li>
 *   <li>Memoisation: plain Fibonacci repeats work and takes O(2^n); remembering answers makes it O(n).</li>
 *   <li>Backtracking: build a solution step by step and undo a step that cannot work (subsets that add up
 *       to a total, permutations).</li>
 * </ul>
 *
 * <p>Edge cases to test: the base case itself (0, the empty string), negative input, and a deep input that
 * would overflow the stack without memoisation.
 */
public class RecursionExample {

    static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("factorial of a negative number");
        }
        return n <= 1 ? 1 : n * factorial(n - 1);
    }

    static String reverse(String text) {
        return text.isEmpty() ? text : reverse(text.substring(1)) + text.charAt(0);
    }

    /** Fibonacci without memory: fine for 20, hopeless for 60. Counts its own calls to show why. */
    static long fibPlain(int n, long[] calls) {
        calls[0]++;
        return n < 2 ? n : fibPlain(n - 1, calls) + fibPlain(n - 2, calls);
    }

    static long fibMemo(int n, Map<Integer, Long> memo) {
        if (n < 2) {
            return n;
        }
        Long known = memo.get(n);
        if (known != null) {
            return known;
        }
        long value = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        memo.put(n, value);
        return value;
    }

    /** Backtracking: every subset of amounts (each used once) that adds up to total, in input order. */
    static List<List<Integer>> subsetsWithSum(int[] amounts, int total) {
        List<List<Integer>> found = new ArrayList<>();
        subsets(amounts, 0, total, new ArrayList<>(), found);
        return found;
    }

    private static void subsets(int[] amounts, int start, int remaining, List<Integer> chosen, List<List<Integer>> found) {
        if (remaining == 0) {
            found.add(List.copyOf(chosen));
            return;
        }
        for (int i = start; i < amounts.length; i++) {
            if (amounts[i] > remaining) {
                continue; // a dead end: skip it (amounts are positive)
            }
            chosen.add(amounts[i]);
            subsets(amounts, i + 1, remaining - amounts[i], chosen, found);
            chosen.remove(chosen.size() - 1); // undo the choice and try the next one
        }
    }

    static List<String> permutations(String text) {
        if (text.length() <= 1) {
            return List.of(text);
        }
        List<String> result = new ArrayList<>();
        for (int i = 0; i < text.length(); i++) {
            String rest = text.substring(0, i) + text.substring(i + 1);
            for (String p : permutations(rest)) {
                result.add(text.charAt(i) + p);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("5! = " + factorial(5));
        System.out.println("reverse of 'card' = " + reverse("card"));
        long[] calls = {0};
        System.out.println("fib(25) plain = " + fibPlain(25, calls) + " in " + calls[0] + " calls");
        System.out.println("fib(90) memoised = " + fibMemo(90, new HashMap<>()));
        System.out.println("refunds adding up to 500: " + subsetsWithSum(new int[] {100, 200, 300, 400}, 500));
        System.out.println("permutations of 'abc': " + permutations("abc"));
    }
}
