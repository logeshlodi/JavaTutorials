package io.github.logeshlodi.javacore.lesson18_exceptions;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Lesson 18.3: checked exceptions and the {@code finally} block.
 *
 * <p>{@code readLine()} throws {@link IOException}, a checked exception: the compiler makes you either catch it or
 * declare it with {@code throws}. {@code finally} always runs, so it is where clean-up used to go. The old version
 * closed the reader twice and threw a NullPointerException from {@code finally} when the reader was never created;
 * the null check below fixes that. Lesson 18.4 shows the shorter try-with-resources way.
 */
public class CheckedExceptionExample {

    public static void main(String[] args) {
        int number = 0;
        System.out.println("Enter a number");
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new InputStreamReader(System.in));
            number = Integer.parseInt(reader.readLine().trim()); // for example 45
        } catch (IOException | NumberFormatException | NullPointerException e) {
            System.out.println("Could not read a number: " + e);
        } finally {
            System.out.println("finally always runs");
            // Not closing br here: closing it would also close System.in. With a file you would close it.
            if (reader == null) {
                System.out.println("reader was never created");
            }
        }
        System.out.println(number);
    }
}
