package io.github.logeshlodi.javacore.lesson09_arrays;

/**
 * Lesson 9.3: the enhanced for loop ("for-each").
 *
 * <p>{@code for (String city : cities)} visits every element without an index, so there is no off-by-one risk. Use
 * the classic for loop when you need the index, want to skip elements, or want to change the array: assigning to
 * the loop variable does not change the array.
 */
public class EnhancedForLoopExample {

    public static void main(String[] args) {
        String[] cities = {"Chennai", "Mumbai", "Kolkata"};
        for (String city : cities) {
            System.out.println("visiting " + city);
        }

        double[][] temperatures = {{31.5, 32.0}, {29.0, 30.5, 28.0}};
        for (double[] week : temperatures) {
            double max = Double.NEGATIVE_INFINITY;
            for (double t : week) {
                max = Math.max(max, t);
            }
            System.out.println("hottest day of the week: " + max);
        }

        int[] values = {1, 2, 3};
        for (int v : values) {
            v = v * 10; // changes only the copy in v
        }
        System.out.println("array unchanged by for-each: " + values[0] + ", " + values[1] + ", " + values[2]);
    }
}
