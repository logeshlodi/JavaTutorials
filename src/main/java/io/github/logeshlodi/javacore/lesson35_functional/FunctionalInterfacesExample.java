package io.github.logeshlodi.javacore.lesson35_functional;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/**
 * Lesson 35.1: the functional interfaces Java already has.
 *
 * <ul>
 *   <li>{@link Predicate}: value in, true or false out</li>
 *   <li>{@link Function}: one type in, another out; {@link UnaryOperator}: same type in and out</li>
 *   <li>{@link BiFunction}: two values in, one out</li>
 *   <li>{@link Supplier}: nothing in, a value out, made only when asked</li>
 * </ul>
 * Selenium's {@code wait.until(...)} takes a {@code Function}: driver in, element or boolean out.
 */
public class FunctionalInterfacesExample {

    static final Predicate<String> LONG_ENOUGH = password -> password.length() >= 8;
    static final Predicate<String> HAS_DIGIT = password -> password.chars().anyMatch(Character::isDigit);
    /** Small rules join into a bigger one. */
    static final Predicate<String> STRONG = LONG_ENOUGH.and(HAS_DIGIT);

    static final UnaryOperator<String> TRIM = String::trim;
    /** andThen: left to right. compose: the other way round. */
    static final Function<String, Integer> TRIMMED_LENGTH = TRIM.andThen(String::length);

    static final BiFunction<Integer, Integer, Integer> ADD = Integer::sum;

    /** The message is built only when the check fails, like JUnit's assertTrue(condition, messageSupplier). */
    static void check(boolean condition, Supplier<String> message) {
        if (!condition) {
            throw new IllegalStateException(message.get());
        }
    }

    public static void main(String[] args) {
        System.out.println("strong? " + STRONG.test("secret") + " " + STRONG.test("secret123"));
        System.out.println("weak? " + STRONG.negate().test("secret"));
        System.out.println("trimmed length " + TRIMMED_LENGTH.apply("  tea "));
        System.out.println("sum " + ADD.apply(2, 3));
        check(true, () -> "never built");
    }
}
