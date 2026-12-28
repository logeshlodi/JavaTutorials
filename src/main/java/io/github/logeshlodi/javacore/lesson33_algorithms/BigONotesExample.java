package io.github.logeshlodi.javacore.lesson33_algorithms;

/**
 * Lesson 33.1: Big-O, how the work grows when the input grows.
 *
 * <p>Big-O counts steps, not seconds: O(1) stays flat, O(log n) adds a step each time n doubles, O(n) doubles
 * with n, O(n log n) a little more, O(n^2) quadruples. This program counts the steps of three ways to answer
 * "is there a duplicate?" so the growth is visible without a stopwatch.
 */
public class BigONotesExample {

    /** O(n^2): compare every pair. */
    static long pairSteps(int n) {
        long steps = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                steps++;
            }
        }
        return steps;
    }

    /** O(n log n): sort, then compare neighbours. Roughly n * log2(n) steps for the sort. */
    static long sortSteps(int n) {
        return Math.round(n * (Math.log(n) / Math.log(2))) + n;
    }

    /** O(n): one pass with a hash set. */
    static long setSteps(int n) {
        return n;
    }

    public static void main(String[] args) {
        System.out.printf("%8s %14s %14s %10s%n", "n", "pairs O(n^2)", "sort O(nlogn)", "set O(n)");
        for (int n : new int[] {10, 100, 1_000, 10_000}) {
            System.out.printf("%8d %14d %14d %10d%n", n, pairSteps(n), sortSteps(n), setSteps(n));
        }
        System.out.println("Ten times more input: about 100x the pair steps, but only 10x the set steps.");
    }
}
