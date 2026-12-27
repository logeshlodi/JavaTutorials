package io.github.logeshlodi.javacore.lesson02_controlflow;

/**
 * Lesson 2.6: leaving a loop early and skipping a round.
 *
 * <ul>
 *   <li>{@code break} leaves the innermost loop (or switch) at once.</li>
 *   <li>{@code continue} skips the rest of this round and goes to the next one.</li>
 *   <li>A label ({@code outer:}) lets {@code break outer} leave several loops at once. Use it sparingly; moving
 *       the loops into a method and using {@code return} is often clearer.</li>
 * </ul>
 */
public class BreakAndContinueExample {

    public static void main(String[] args) {
        int[] numbers = {4, 8, 15, 16, 23, 42};
        for (int n : numbers) {
            if (n > 20) {
                System.out.println("break at " + n);
                break;
            }
            System.out.println("seen " + n);
        }

        StringBuilder odd = new StringBuilder();
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue;
            }
            odd.append(i).append(' ');
        }
        System.out.println("odd numbers: " + odd.toString().trim());

        int[][] grid = {{1, 2, 3}, {4, 99, 6}, {7, 8, 9}};
        outer:
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (grid[row][column] == 99) {
                    System.out.println("found 99 at row " + row + ", column " + column);
                    break outer;
                }
            }
        }
    }
}
