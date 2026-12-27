package io.github.logeshlodi.javacore.lesson09_arrays;

import java.util.Arrays;

/**
 * Lesson 9.2: one-dimensional, two-dimensional and jagged arrays.
 *
 * <p>An array has a fixed length, set when it is created; indexes run from 0 to {@code length - 1}, and going
 * past the end throws {@link ArrayIndexOutOfBoundsException}. A 2D array is an array of arrays. Because each row
 * is its own array, rows can have different lengths: that is a jagged array. Use {@code row.length}, never a
 * hard-coded number, when looping.
 */
public class ForLoopAndJaggedArrayExample {

    public static void main(String[] args) {
        int[] dailySteps = new int[3]; // elements start at 0
        dailySteps[0] = 4200;
        dailySteps[1] = 8100;
        dailySteps[2] = 6300;
        for (int i = 0; i < dailySteps.length; i++) {
            System.out.println("day " + (i + 1) + ": " + dailySteps[i] + " steps");
        }

        int[][] seatsBooked = {
            {1, 0, 1, 1},
            {0, 0, 1, 0},
            {1, 1, 1, 1},
        };
        System.out.println("row 2, seat 3 booked: " + (seatsBooked[1][2] == 1));

        int[][] testsPerSprint = new int[3][]; // jagged: the row lengths come later
        testsPerSprint[0] = new int[] {5, 8};
        testsPerSprint[1] = new int[] {3, 4, 6, 2};
        testsPerSprint[2] = new int[] {7};
        for (int sprint = 0; sprint < testsPerSprint.length; sprint++) {
            int total = 0;
            for (int day = 0; day < testsPerSprint[sprint].length; day++) {
                total += testsPerSprint[sprint][day];
            }
            System.out.println("sprint " + (sprint + 1) + " " + Arrays.toString(testsPerSprint[sprint])
                    + " total " + total);
        }
        System.out.println(Arrays.deepToString(testsPerSprint));

        try {
            System.out.println(dailySteps[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("index 3 is past the end: " + e.getMessage());
        }
    }
}
