package io.github.logeshlodi.javacore.lesson18_exceptions;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

/**
 * Lesson 18.4: try-with-resources.
 *
 * <p>Anything that implements {@link AutoCloseable} and is declared in the brackets after {@code try} is closed
 * automatically, even when an exception is thrown, so you no longer need a {@code finally} block for clean-up.
 * The reader here reads from a string so the example runs without typing; the input comes from the first
 * program argument when you pass one.
 */
public class TryWithResourcesExample {

    public static void main(String[] args) throws IOException {
        String input = args.length > 0 ? args[0] : "45";
        int number;
        try (BufferedReader reader = new BufferedReader(new StringReader(input))) {
            number = Integer.parseInt(reader.readLine());
        }
        System.out.println(number);
    }
}
