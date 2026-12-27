package io.github.logeshlodi.javacore.lesson04_constructors;

/**
 * Lesson 4.1: constructors and constructor overloading.
 *
 * <p>A constructor runs when you call {@code new}. It has the class name and no return type. A class can have
 * several constructors with different parameters (overloading). {@code this(...)} calls another constructor of the
 * same class, so the set-up code lives in one place. If you write no constructor at all, Java adds an empty one
 * with no parameters; as soon as you write any constructor, that default one disappears.
 */
public class ConstructorExample {

    static class Rectangle {
        final double width;
        final double height;

        Rectangle() {
            this(1, 1); // a unit square
            System.out.println("no-argument constructor");
        }

        Rectangle(double side) {
            this(side, side);
            System.out.println("one-argument constructor");
        }

        Rectangle(double width, double height) {
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("sides must be positive");
            }
            this.width = width;
            this.height = height;
        }

        double area() {
            return width * height;
        }
    }

    public static void main(String[] args) {
        System.out.println("area " + new Rectangle().area());
        System.out.println("area " + new Rectangle(3).area());
        System.out.println("area " + new Rectangle(2.5, 4).area());
    }
}
