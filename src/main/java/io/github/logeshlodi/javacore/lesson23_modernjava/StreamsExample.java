package io.github.logeshlodi.javacore.lesson23_modernjava;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Lesson 23.4: streams (Java 8+), describing what you want from a collection instead of writing the loop.
 *
 * <p>A stream pipeline has a source ({@code list.stream()}), zero or more intermediate steps ({@code filter},
 * {@code map}, {@code sorted}) and one terminal step ({@code toList}, {@code count}, {@code collect}). Nothing runs
 * until the terminal step. Streams don't change the source list. For simple loops a plain for loop is fine; streams
 * shine for filter-transform-group work.
 */
public class StreamsExample {

    record Employee(String name, String team, int salary) {
    }

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Asha", "QA", 60_000),
                new Employee("Ravi", "Dev", 75_000),
                new Employee("Meena", "QA", 70_000),
                new Employee("John", "Dev", 55_000),
                new Employee("Priya", "Ops", 65_000));

        List<String> wellPaid = employees.stream()
                .filter(e -> e.salary() >= 65_000)
                .map(Employee::name)
                .sorted()
                .toList();
        System.out.println("salary >= 65000: " + wellPaid);

        int total = employees.stream().mapToInt(Employee::salary).sum();
        System.out.println("total payroll: " + total);

        Map<String, Long> perTeam = employees.stream()
                .collect(Collectors.groupingBy(Employee::team, java.util.TreeMap::new, Collectors.counting()));
        System.out.println("people per team: " + perTeam);

        employees.stream()
                .max(java.util.Comparator.comparingInt(Employee::salary))
                .ifPresent(top -> System.out.println("highest paid: " + top.name()));

        String joined = employees.stream().map(Employee::name).collect(Collectors.joining(", ", "[", "]"));
        System.out.println("names: " + joined);

        System.out.println("squares of 1..5: " + IntStream.rangeClosed(1, 5).map(n -> n * n).boxed().toList());
    }
}
