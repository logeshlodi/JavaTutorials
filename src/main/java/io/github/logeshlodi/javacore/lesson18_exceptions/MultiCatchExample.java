package io.github.logeshlodi.javacore.lesson18_exceptions;

/**
 * Lesson 18.2: several catch blocks, and one catch for several exceptions.
 *
 * <p>Catch blocks are tried top to bottom, so put specific exceptions before general ones ({@code Exception} last;
 * the compiler rejects the opposite order). When two exceptions get the same handling, the multi-catch form
 * {@code catch (A | B e)} (Java 7+) avoids copying the block.
 */
public class MultiCatchExample {

    static String readScore(String[] scores, int index) {
        try {
            int score = Integer.parseInt(scores[index]);
            return "score " + index + " is " + (100 / score) + "% of the maximum";
        } catch (ArithmeticException e) {
            return "score " + index + " is 0, cannot divide";
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
            return "score " + index + " is missing or not a number: " + e.getClass().getSimpleName();
        } catch (Exception e) {
            return "unexpected problem: " + e;
        } finally {
            System.out.println("finished reading score " + index);
        }
    }

    public static void main(String[] args) {
        String[] scores = {"50", "0", "abc"};
        for (int i = 0; i <= scores.length; i++) {
            System.out.println(readScore(scores, i));
        }
    }
}
