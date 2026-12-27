package io.github.logeshlodi.javacore.lesson15_interfaces;

/**
 * Lesson 15.6: static methods and constants in interfaces.
 *
 * <p>A static interface method belongs to the interface and is called on it ({@code Temperature.celsiusToFahrenheit}),
 * never on an object, and it is not inherited by implementing classes. Fields in an interface are always
 * {@code public static final} constants.
 */
public class StaticInterfaceMethodExample {

    interface Temperature {
        double FREEZING_C = 0.0; // implicitly public static final

        double celsius();

        static double celsiusToFahrenheit(double celsius) {
            return celsius * 9 / 5 + 32;
        }
    }

    record Reading(double celsius) implements Temperature {
    }

    public static void main(String[] args) {
        Reading today = new Reading(31);
        System.out.println(today.celsius() + " C = " + Temperature.celsiusToFahrenheit(today.celsius()) + " F");
        System.out.println("freezing point: " + Temperature.FREEZING_C + " C = "
                + Temperature.celsiusToFahrenheit(Temperature.FREEZING_C) + " F");
        // today.celsiusToFahrenheit(31); // does not compile: static interface methods are not inherited
    }
}
