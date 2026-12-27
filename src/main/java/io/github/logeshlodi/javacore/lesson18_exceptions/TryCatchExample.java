package io.github.logeshlodi.javacore.lesson18_exceptions;

/**
 * Lesson 18.0: try, catch and finally.
 *
 * <p>Code that may fail goes in {@code try}. If an exception is thrown, Java jumps to the matching {@code catch}
 * and the rest of {@code try} is skipped. {@code finally} runs either way, which makes it the place for clean-up.
 * Catch the most specific exception you can handle, and never leave a catch block empty.
 */
public class TryCatchExample {

    static String splitBill(int amount, int people) {
        try {
            int share = amount / people;
            return "each pays " + share;
        } catch (ArithmeticException e) {
            return "cannot split between 0 people (" + e.getMessage() + ")";
        } finally {
            System.out.println("checked a bill of " + amount + " for " + people + " people");
        }
    }

    public static void main(String[] args) {
        System.out.println(splitBill(1200, 4));
        System.out.println(splitBill(1200, 0));
    }
}
