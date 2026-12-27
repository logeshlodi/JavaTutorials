package io.github.logeshlodi.javacore.lesson01_basics;

/**
 * Lesson 1.4: arithmetic, assignment and increment operators.
 *
 * <ul>
 *   <li>Dividing two ints gives an int: the decimal part is dropped, not rounded.</li>
 *   <li>{@code %} gives the remainder; {@code n % 2 == 0} tests for even numbers.</li>
 *   <li>{@code x += 5} is short for {@code x = x + 5} (and also casts back to x's type).</li>
 *   <li>{@code x++} uses the value and then adds one; {@code ++x} adds one first.</li>
 *   <li>{@code * / %} bind tighter than {@code + -}. Brackets make the order clear.</li>
 * </ul>
 */
public class ArithmeticOperatorsExample {

    public static void main(String[] args) {
        int a = 17;
        int b = 5;
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b) + " (int division)");
        System.out.println("a / (double) b = " + (a / (double) b));
        System.out.println("a % b = " + (a % b));

        int total = 10;
        total += 5;
        total -= 3;
        total *= 2;
        System.out.println("total after += 5, -= 3, *= 2: " + total);

        int x = 7;
        int postfix = x++; // postfix gets 7, then x becomes 8
        int prefix = ++x;  // x becomes 9, then prefix gets 9
        System.out.println("postfix " + postfix + ", prefix " + prefix + ", x " + x);

        System.out.println("5 squared " + Math.pow(5, 2) + ", cubed " + Math.pow(5, 3) + ", square root of 81 "
                + Math.sqrt(81));
        System.out.println("2 + 3 * 4 = " + (2 + 3 * 4) + ", (2 + 3) * 4 = " + ((2 + 3) * 4));
    }
}
