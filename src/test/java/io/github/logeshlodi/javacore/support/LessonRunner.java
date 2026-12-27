package io.github.logeshlodi.javacore.support;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;

/**
 * Runs a lesson's {@code main} method the way a learner would, but with typed input supplied up front and the
 * console output captured, so a test can check what the lesson printed.
 */
public final class LessonRunner {

    private LessonRunner() {
    }

    /** Runs {@code main} with the given keyboard input and program arguments and returns everything printed. */
    public static String run(Class<?> lesson, String keyboardInput, String... args) {
        Method main = mainMethod(lesson);
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        PrintStream originalErr = System.err;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try (PrintStream sink = new PrintStream(captured, true, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream(keyboardInput.getBytes(StandardCharsets.UTF_8)));
            System.setOut(sink);
            System.setErr(sink);
            main.invoke(null, (Object) args);
        } catch (InvocationTargetException e) {
            throw new AssertionError(lesson.getName() + " threw " + e.getCause(), e.getCause());
        } catch (IllegalAccessException e) {
            throw new AssertionError("Cannot call main of " + lesson.getName(), e);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
            System.setErr(originalErr);
        }
        return captured.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    public static String run(Class<?> lesson) {
        return run(lesson, "");
    }

    /** True when the class declares {@code public static void main(String[])}. */
    public static boolean hasMain(Class<?> type) {
        try {
            Method main = type.getDeclaredMethod("main", String[].class);
            return Modifier.isStatic(main.getModifiers()) && main.getReturnType() == void.class;
        } catch (NoSuchMethodException e) {
            return false;
        }
    }

    private static Method mainMethod(Class<?> lesson) {
        try {
            Method main = lesson.getDeclaredMethod("main", String[].class);
            main.setAccessible(true); // some lesson classes are package-private on purpose
            return main;
        } catch (NoSuchMethodException e) {
            throw new AssertionError(lesson.getName() + " has no main method", e);
        }
    }
}
