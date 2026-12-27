package io.github.logeshlodi.javacore.lesson20_fileio;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Lesson 20.1: read what the user types, line by line, until they type {@code stop}.
 *
 * <p>The old version looped forever when the input ended without "stop", because {@code readLine()} returns
 * {@code null} at the end of the input and {@code null.equals(...)} was never true. Checking for {@code null}
 * fixes that.
 */
public class ReadConsoleInputExample {

    public static void main(String[] args) throws IOException {
        // Not closed on purpose: closing this reader would also close System.in for the rest of the program.
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String line;
        System.out.println("Enter data (type stop to finish): ");
        while ((line = reader.readLine()) != null && !line.equals("stop")) {
            System.out.println("data is: " + line);
            System.out.println("Enter data: ");
        }
        System.out.println("Stopped reading");
    }
}
