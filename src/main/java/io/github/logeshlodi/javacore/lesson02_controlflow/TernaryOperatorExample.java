package io.github.logeshlodi.javacore.lesson02_controlflow;

/**
 * Lesson 2.2: the ternary operator {@code condition ? valueIfTrue : valueIfFalse}.
 *
 * <p>It is an expression, so it gives a value you can assign or print. Use it for simple two-way choices; for
 * anything longer, an if/else is easier to read. Avoid nesting ternaries.
 */
public class TernaryOperatorExample {

    public static void main(String[] args) {
        int number = 7;
        String parity = number % 2 == 0 ? "even" : "odd";
        System.out.println(number + " is " + parity);

        int a = 12;
        int b = 30;
        int larger = a > b ? a : b;
        System.out.println("Larger of " + a + " and " + b + " is " + larger + " (same as Math.max: "
                + Math.max(a, b) + ")");

        int items = 1;
        System.out.println("You have " + items + (items == 1 ? " item" : " items"));
    }
}
