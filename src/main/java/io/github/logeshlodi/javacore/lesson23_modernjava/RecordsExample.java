package io.github.logeshlodi.javacore.lesson23_modernjava;

import java.util.HashSet;
import java.util.Set;

/**
 * Lesson 23.1: records (Java 16+), classes that just carry data.
 *
 * <p>{@code record Employee(String name, int salary)} gives you a constructor, accessor methods {@code name()} and
 * {@code salary()}, and correct {@code equals}, {@code hashCode} and {@code toString}: about 40 lines of a
 * hand-written class in one line. Fields are final, so a record cannot change after it is made. A compact
 * constructor can check the values. Use records for DTOs, API payloads, map keys and test data.
 */
public class RecordsExample {

    record Employee(String name, int salary) {
        Employee {
            if (salary < 0) {
                throw new IllegalArgumentException("salary cannot be negative");
            }
        }

        Employee withRaise(int percent) {
            return new Employee(name, salary + salary * percent / 100); // a new record, the old one is unchanged
        }
    }

    public static void main(String[] args) {
        Employee asha = new Employee("Asha", 50_000);
        System.out.println(asha);
        System.out.println(asha.name() + " earns " + asha.salary());

        Employee same = new Employee("Asha", 50_000);
        System.out.println("equal by value: " + asha.equals(same));
        Set<Employee> unique = new HashSet<>(Set.of(asha));
        unique.add(same);
        System.out.println("set size after adding an equal record: " + unique.size());

        System.out.println("after a 10% raise: " + asha.withRaise(10) + ", original: " + asha);
        try {
            new Employee("Bad", -1);
        } catch (IllegalArgumentException e) {
            System.out.println("compact constructor check: " + e.getMessage());
        }
    }
}
