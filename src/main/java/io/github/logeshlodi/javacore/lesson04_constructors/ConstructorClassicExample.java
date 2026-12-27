package io.github.logeshlodi.javacore.lesson04_constructors;

/**
 * Lesson 4.1, second way: constructor overloading with a small calculator, the version from your laptop.
 *
 * <p>{@code Calc} has three constructors: one with no parameters, one with an {@code int} and one with a
 * {@code double} and an {@code int}. Java picks the constructor by the arguments you pass to {@code new}: that is
 * constructor overloading. Only the last one adds the numbers, so {@code new Calc()} leaves {@code result} at 0.
 *
 * <p>How it differs from {@link ConstructorExample}: that lesson chains its constructors with {@code this(...)} so the
 * set-up code lives in one place and checks its input. Here each constructor sets the fields itself, which is the
 * simpler first way, and the {@code double} constructor shows a narrowing cast ({@code (int) 9.5} is 9).
 * Kept from the laptop-files branch (December 2026), where it was {@code src/constructorConcepts/ConstructorExample.java}.
 */
public class ConstructorClassicExample {

    static class Calc {
        int num1;
        int num2;
        int result;

        Calc() {
            num1 = 5;
            num2 = 5;
            System.out.println("in constructor");
        }

        Calc(int number) {
            num1 = number;
            num2 = number;
        }

        Calc(double d, int number) {
            num1 = (int) d; // narrowing cast: 9.5 becomes 9
            num2 = number;
            result = num1 + num2;
        }
    }

    public static void main(String[] args) {
        Calc calc = new Calc(9.5, 8); // the (double, int) constructor
        Calc secondCalc = new Calc(); // the no-argument constructor, added on your laptop
        Calc thirdCalc = new Calc(3); // the (int) constructor
        System.out.println(calc.result);
        System.out.println(secondCalc.num1 + " " + secondCalc.num2 + " " + secondCalc.result);
        System.out.println(thirdCalc.num1 + " " + thirdCalc.num2 + " " + thirdCalc.result);
    }
}
