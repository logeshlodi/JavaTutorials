package io.github.logeshlodi.javacore.lesson14_abstraction;

/**
 * Lesson 14.1: abstract classes and abstract methods.
 *
 * <p>An abstract class cannot be created with {@code new}; it is a partial design for subclasses. An abstract
 * method has no body, and every concrete subclass must provide one. The abstract class can still have fields,
 * constructors and finished methods that all subclasses share, here the {@code commute} method.
 */
public class AbstractClassExample {

    abstract static class Vehicle {
        private final String name;

        Vehicle(String name) {
            this.name = name;
        }

        abstract int wheels();

        abstract String move();

        String commute() {
            return name + " with " + wheels() + " wheels: " + move();
        }
    }

    static class Bicycle extends Vehicle {
        Bicycle() {
            super("Bicycle");
        }

        @Override
        int wheels() {
            return 2;
        }

        @Override
        String move() {
            return "pedals";
        }
    }

    static class Bus extends Vehicle {
        Bus() {
            super("Bus");
        }

        @Override
        int wheels() {
            return 6;
        }

        @Override
        String move() {
            return "drives on diesel";
        }
    }

    public static void main(String[] args) {
        // new Vehicle("x"); // does not compile: Vehicle is abstract
        Vehicle[] vehicles = {new Bicycle(), new Bus()};
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.commute());
        }
    }
}
