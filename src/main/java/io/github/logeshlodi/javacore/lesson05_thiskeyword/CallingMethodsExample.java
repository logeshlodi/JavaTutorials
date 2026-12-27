package io.github.logeshlodi.javacore.lesson05_thiskeyword;

/**
 * Lesson 5.2: {@code this.method()} calls another method on the same object.
 *
 * <p>Writing {@code this.} is optional here ({@code format(...)} means the same), but it can make clear that the
 * method belongs to the current object.
 */
public class CallingMethodsExample {

    private final String name;

    CallingMethodsExample(String name) {
        this.name = name;
    }

    String format(String text) {
        return "[" + name + "] " + text;
    }

    void announce(String text) {
        System.out.println(this.format(text));
    }

    public static void main(String[] args) {
        new CallingMethodsExample("build-bot").announce("pipeline started");
    }
}
