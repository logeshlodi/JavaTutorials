package io.github.logeshlodi.javacore.lesson01_basics;

/**
 * Lesson 1.1: the smallest Java program.
 *
 * <p>Java code lives in classes. The JVM starts a program by calling {@code public static void main(String[])}:
 * {@code public} so the JVM can reach it, {@code static} so no object is needed, {@code void} because it returns
 * nothing, and {@code String[] args} for the command-line arguments.
 *
 * <p>Run it with {@code java HelloWorldExample.java} (Java 11+ runs a single source file directly) or from your IDE.
 * The JDK compiles {@code .java} source into {@code .class} bytecode, and the JVM runs the bytecode on any
 * operating system: "write once, run anywhere".
 */
public class HelloWorldExample {

    public static void main(String[] args) {
        System.out.println("Hello, Java!");
        System.out.println("Running on Java " + Runtime.version().feature());
    }
}
