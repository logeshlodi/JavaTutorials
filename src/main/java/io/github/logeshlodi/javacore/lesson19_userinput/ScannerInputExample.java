package io.github.logeshlodi.javacore.lesson19_userinput;

import java.util.Scanner;

/**
 * Lesson 19: reading what the user types with {@link Scanner}.
 *
 * <ul>
 *   <li>{@code nextLine()} reads a whole line; {@code nextInt()} and {@code nextDouble()} read one number.</li>
 *   <li>Pitfall: {@code nextInt()} leaves the Enter key in the input, so a {@code nextLine()} straight after it
 *       returns an empty string. Call {@code nextLine()} once to throw that away.</li>
 *   <li>{@code hasNextInt()} checks before reading, so bad input can be handled without an exception.</li>
 *   <li>Don't close a Scanner on {@code System.in} if you need the keyboard again: closing it closes System.in.</li>
 * </ul>
 */
public class ScannerInputExample {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Your name: ");
        String name = scanner.nextLine();

        System.out.print("Your age: ");
        while (!scanner.hasNextInt()) {
            String bad = scanner.next();
            System.out.print("'" + bad + "' is not a number. Your age: ");
        }
        int age = scanner.nextInt();
        scanner.nextLine(); // throw away the rest of the line (the Enter key)

        System.out.print("Your city: ");
        String city = scanner.hasNextLine() ? scanner.nextLine() : "unknown";

        System.out.println();
        System.out.println("Hello " + name + ", " + age + ", from " + city);
        System.out.println(age >= 18 ? "You can vote." : "You can vote in " + (18 - age) + " years.");
    }
}
