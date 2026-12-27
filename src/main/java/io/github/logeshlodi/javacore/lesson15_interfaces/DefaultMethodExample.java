package io.github.logeshlodi.javacore.lesson15_interfaces;

/**
 * Lesson 15.4: default methods (Java 8+).
 *
 * <p>Before Java 8 an interface could only declare methods. A {@code default} method has a body, so an interface
 * can gain a new method without breaking every class that already implements it. Implementations can keep the
 * default or override it. An interface still has no instance fields, which is the main difference from an
 * abstract class.
 */
public class DefaultMethodExample {

    interface Logger {
        void log(String message);

        default void warn(String message) {
            log("WARN " + message);
        }
    }

    static class ConsoleLogger implements Logger {
        @Override
        public void log(String message) {
            System.out.println(message);
        }
    }

    static class LoudLogger implements Logger {
        @Override
        public void log(String message) {
            System.out.println(message.toUpperCase());
        }

        @Override
        public void warn(String message) {
            log("!!! " + message);
        }
    }

    public static void main(String[] args) {
        Logger quiet = new ConsoleLogger();
        Logger loud = new LoudLogger();
        quiet.warn("disk almost full"); // uses the default
        loud.warn("disk almost full");  // uses the override
    }
}
