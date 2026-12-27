package io.github.logeshlodi.javacore.lesson14_abstraction;

/**
 * Lesson 14.4: abstraction, using something through what it does and hiding how.
 *
 * <p>The caller asks any {@code Shape} for its area and never needs the formula. The abstract class also shows
 * that an abstract class can have a constructor (run through {@code super(...)}) and finished methods.
 */
public class AbstractionExample {

    abstract static class Shape {
        private final String colour;

        Shape(String colour) {
            this.colour = colour;
        }

        abstract double area();

        String colour() {
            return colour;
        }

        @Override
        public String toString() {
            return String.format("%s %s with area %.2f", colour, getClass().getSimpleName(), area());
        }
    }

    static class Circle extends Shape {
        private final double radius;

        Circle(String colour, double radius) {
            super(colour);
            this.radius = radius;
        }

        @Override
        double area() {
            return Math.PI * radius * radius;
        }
    }

    static class Rectangle extends Shape {
        private final double length;
        private final double width;

        Rectangle(String colour, double length, double width) {
            super(colour);
            this.length = length;
            this.width = width;
        }

        @Override
        double area() {
            return length * width;
        }
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle("red", 2.2), new Rectangle("yellow", 2, 4)};
        for (Shape shape : shapes) {
            System.out.println(shape);
        }
    }
}
