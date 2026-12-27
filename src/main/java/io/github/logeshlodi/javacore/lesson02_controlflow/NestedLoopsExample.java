package io.github.logeshlodi.javacore.lesson02_controlflow;

/**
 * Lesson 2.5: a loop inside a loop.
 *
 * <p>The inner loop runs completely for every round of the outer loop, so two loops of n rounds do n * n steps.
 * That is fine for a table, but worth noticing for large data (it is the O(n^2) you hear about in interviews).
 * Lesson 27 uses nested loops to print patterns.
 */
public class NestedLoopsExample {

    public static void main(String[] args) {
        int size = 5;
        for (int row = 1; row <= size; row++) {
            StringBuilder line = new StringBuilder();
            for (int column = 1; column <= size; column++) {
                line.append(String.format("%4d", row * column));
            }
            System.out.println(line);
        }
    }
}
