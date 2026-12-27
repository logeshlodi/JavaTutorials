package io.github.logeshlodi.javacore.lesson14_abstraction;

/**
 * Lesson 14.4, second way: abstraction with a getter and constructor messages, the version from your laptop.
 *
 * <p>Each constructor prints a line, so the output shows the order Java runs them in: the abstract class's
 * constructor ({@code super(color)}) always runs before the subclass's own constructor body. {@code Shape} also
 * declares {@code toString()} abstract, which forces every subclass to write its own.
 *
 * <p>How it differs from {@link AbstractionExample}: that lesson keeps one {@code toString()} in the abstract class
 * and formats the area to two decimals. Here each subclass builds its own text with {@code super.getColor()}, and
 * the area is printed in full. The missing space before "and area is" was the fix you made on your laptop.
 * Kept from the laptop-files branch (December 2026), where it was {@code src/abstractConcepts/AbstractionExample.java}.
 */
public class AbstractionClassicExample {

    abstract static class Shape {
        final String color;

        // an abstract class can have a constructor; subclasses call it with super(...)
        Shape(String color) {
            System.out.println("Shape constructor called");
            this.color = color;
        }

        abstract double area();

        @Override
        public abstract String toString();

        // a finished (concrete) method in an abstract class
        public String getColor() {
            return color;
        }
    }

    static class Circle extends Shape {
        final double radius;

        Circle(String color, double radius) {
            super(color);
            System.out.println("Circle constructor called");
            this.radius = radius;
        }

        @Override
        double area() {
            return Math.PI * Math.pow(radius, 2);
        }

        @Override
        public String toString() {
            return "Circle color is " + super.getColor() + " and area is : " + area();
        }
    }

    static class Rectangle extends Shape {
        final double length;
        final double width;

        Rectangle(String color, double length, double width) {
            super(color);
            System.out.println("Rectangle constructor called");
            this.length = length;
            this.width = width;
        }

        @Override
        double area() {
            return length * width;
        }

        @Override
        public String toString() {
            return "Rectangle color is " + super.getColor() + " and area is : " + area();
        }
    }

    public static void main(String[] args) {
        Shape firstShape = new Circle("Red", 2.2);
        Shape secondShape = new Rectangle("Yellow", 2, 4);

        System.out.println(firstShape);
        System.out.println(secondShape);
    }
}
