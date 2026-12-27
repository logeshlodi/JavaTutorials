package io.github.logeshlodi.javacore.lesson18_exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Lesson 18.1: catch blocks are checked from top to bottom, most specific first.
 *
 * <p>The division by zero is on purpose, to show {@link ArithmeticException}. Typing something that is not a
 * number shows {@link InputMismatchException}. The last {@code catch (Exception e)} used to be empty: an empty
 * catch hides bugs, so it now prints what happened.
 */
public class ExceptionHandlingBasicsExample {

    public static void main(String[] args) {
        System.out.println("Enter some input");
        // Scanner on System.in is not closed: that would close System.in for the rest of the program.
        Scanner scanner = new Scanner(System.in);
        try {
            int number = scanner.nextInt();
            int divisor = 0;
            int a = number % divisor;
            System.out.println(a);
        } catch (ArithmeticException e) {
            System.out.println("Divisible by 0 not possible");
        } catch (InputMismatchException e) {
            System.out.println("Input must be number");
        } catch (Exception e) {
            System.out.println("Something else went wrong: " + e);
        } finally {
            System.out.println("Finally Block");
        }
        System.out.println("completed");
    }
}
