package io.github.logeshlodi.javacore.lesson07_finalandvarargs;

/**
 * Lesson 7.2: varargs, a method that takes any number of arguments.
 *
 * <p>{@code int... scores} lets callers pass zero, one or many ints; inside the method it is a plain array. Only
 * the last parameter can be varargs. {@code String.format} and {@code List.of} use the same idea.
 */
public class VarargsExample {

    static double average(String label, int... scores) {
        if (scores.length == 0) {
            System.out.println(label + ": no scores");
            return 0;
        }
        int sum = 0;
        for (int score : scores) {
            sum += score;
        }
        double average = (double) sum / scores.length;
        System.out.println(label + ": " + scores.length + " scores, average " + average);
        return average;
    }

    public static void main(String[] args) {
        average("none");
        average("one", 90);
        average("many", 70, 85, 90, 65);
        average("from an array", new int[] {50, 60});
    }
}
