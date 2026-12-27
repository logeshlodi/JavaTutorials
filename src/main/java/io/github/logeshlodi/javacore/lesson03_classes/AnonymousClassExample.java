package io.github.logeshlodi.javacore.lesson03_classes;

/**
 * Lesson 3.3: an anonymous class is a one-off subclass written where it is used.
 *
 * <p>Instead of writing {@code class LoudGreeter extends Greeter} in its own file, you override the method right
 * in the {@code new} expression. It is handy for a single use; if you need the class twice, give it a name. For
 * interfaces with one method, a lambda is shorter still (lesson 15).
 */
public class AnonymousClassExample {

    static class Greeter {
        String greet(String name) {
            return "Hello, " + name;
        }
    }

    public static void main(String[] args) {
        Greeter polite = new Greeter();
        Greeter loud = new Greeter() {
            @Override
            String greet(String name) {
                return "HELLO, " + name.toUpperCase() + "!";
            }
        };
        System.out.println(polite.greet("Ravi"));
        System.out.println(loud.greet("Ravi"));
        System.out.println("anonymous class name: " + loud.getClass().getName());
    }
}
