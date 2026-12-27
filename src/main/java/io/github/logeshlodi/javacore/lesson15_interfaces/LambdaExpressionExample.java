package io.github.logeshlodi.javacore.lesson15_interfaces;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Lesson 15.3: functional interfaces and lambda expressions (Java 8+).
 *
 * <p>An interface with exactly one abstract method is a functional interface; {@code @FunctionalInterface} makes
 * the compiler check that. Any lambda {@code (args) -> result} can stand in for it. {@code java.util.function}
 * already has the common shapes: {@link Predicate} (test), {@link Function} (transform), {@link Supplier} (create),
 * {@link BiFunction} (two inputs). A method reference such as {@code String::length} is an even shorter lambda.
 */
public class LambdaExpressionExample {

    @FunctionalInterface
    interface DiscountRule {
        double apply(double price);
    }

    public static void main(String[] args) {
        DiscountRule tenPercentOff = price -> price * 0.9;
        DiscountRule flatFiftyOff = price -> Math.max(0, price - 50);
        System.out.println("10% off 500: " + tenPercentOff.apply(500));
        System.out.println("50 off 500: " + flatFiftyOff.apply(500));

        Predicate<String> isEmail = text -> text.contains("@");
        Function<String, Integer> length = String::length;
        Supplier<String> greeting = () -> "Hello from a Supplier";
        BiFunction<Integer, Integer, Integer> add = Integer::sum;

        System.out.println("is email: " + isEmail.test("asha@example.com"));
        System.out.println("length: " + length.apply("lambda"));
        System.out.println(greeting.get());
        System.out.println("2 + 3 = " + add.apply(2, 3));
        System.out.println("not an email: " + isEmail.negate().test("asha"));
    }
}
