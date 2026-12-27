package io.github.logeshlodi.javacore.lesson21_collections;

import java.util.ArrayList;
import java.util.List;

/**
 * Lesson 21.1: generics, the {@code <T>} in {@code List<String>}.
 *
 * <p>Generics let one class or method work with many types while the compiler still checks them. Before Java 5 a
 * list held plain {@code Object}s: you could add an Integer to a list of names and only find out with a
 * ClassCastException at run time. With {@code List<String>} that mistake does not compile.
 *
 * <ul>
 *   <li>Generic class: {@code Box<T>} holds one value of any type.</li>
 *   <li>Generic method: {@code <T> T firstOf(List<T>)} works for any list.</li>
 *   <li>Bounded type: {@code <T extends Number>} accepts only numbers, so {@code doubleValue()} is allowed.</li>
 *   <li>Wildcards: {@code List<? extends Number>} to read numbers, {@code List<? super Integer>} to add integers
 *       ("producer extends, consumer super").</li>
 *   <li>Generics only exist at compile time (type erasure), and they work with objects, so use
 *       {@code List<Integer>}, not {@code List<int>}.</li>
 * </ul>
 */
public class GenericsExample {

    /** A box that holds one value of type T. */
    static final class Box<T> {
        private final T value;

        Box(T value) {
            this.value = value;
        }

        T get() {
            return value;
        }

        @Override
        public String toString() {
            return "Box[" + value + "]";
        }
    }

    static <T> T firstOf(List<T> items) {
        return items.getFirst();
    }

    static <T extends Number> double sum(List<T> numbers) {
        double total = 0;
        for (T n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }

    static double sumAnyNumbers(List<? extends Number> numbers) {
        return numbers.stream().mapToDouble(Number::doubleValue).sum();
    }

    static void addSomeIntegers(List<? super Integer> target) {
        target.add(1);
        target.add(2);
    }

    public static void main(String[] args) {
        Box<String> nameBox = new Box<>("Asha"); // the diamond <> lets the compiler fill in String
        Box<Integer> ageBox = new Box<>(21);
        String name = nameBox.get();             // no cast needed
        System.out.println(nameBox + " " + ageBox + ", name length " + name.length());

        List<String> cities = new ArrayList<>(List.of("Chennai", "Pune", "Delhi"));
        System.out.println("first city: " + firstOf(cities));
        // cities.add(42); // does not compile: the list only takes Strings

        System.out.println("sum of ints: " + sum(List.of(1, 2, 3)));
        System.out.println("sum of doubles: " + sumAnyNumbers(List.of(1.5, 2.5)));

        List<Number> numbers = new ArrayList<>();
        addSomeIntegers(numbers);
        System.out.println("integers added to a List<Number>: " + numbers);
    }
}
