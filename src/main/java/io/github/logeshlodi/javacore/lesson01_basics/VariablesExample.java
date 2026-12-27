package io.github.logeshlodi.javacore.lesson01_basics;

/**
 * Lesson 1.2: variables.
 *
 * <p>A variable is a named box with a type. Java checks the type when compiling, so a mistake like putting text
 * in an {@code int} is caught before the program runs.
 *
 * <ul>
 *   <li>Declare, then assign, or do both at once.</li>
 *   <li>{@code final} makes a variable a constant: it can be assigned only once.</li>
 *   <li>{@code var} (Java 10+) lets the compiler work out the type of a local variable from its value. The type is
 *       still fixed; {@code var} only saves typing. Use it when the type is obvious from the right-hand side.</li>
 *   <li>Names use camelCase; constants use UPPER_SNAKE_CASE.</li>
 * </ul>
 */
public class VariablesExample {

    static final int DAYS_IN_WEEK = 7;

    public static void main(String[] args) {
        int apples;          // declaration
        apples = 4;          // assignment
        int oranges = 6;     // declaration and assignment together
        int fruit = apples + oranges;
        System.out.println("Fruit in the basket: " + fruit);

        apples = apples + 2; // a variable can change
        System.out.println("Apples after buying two more: " + apples);

        var city = "Chennai"; // the compiler infers String
        var temperature = 31.5; // the compiler infers double
        System.out.println(city + " is " + temperature + " degrees today");

        System.out.println("Days in a week: " + DAYS_IN_WEEK);
        // DAYS_IN_WEEK = 8;  // does not compile: a final variable cannot be reassigned
    }
}
