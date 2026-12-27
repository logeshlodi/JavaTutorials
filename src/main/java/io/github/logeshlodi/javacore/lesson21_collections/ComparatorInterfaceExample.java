package io.github.logeshlodi.javacore.lesson21_collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Lesson 21.7: {@link Comparator}, any order you like, defined outside the class.
 *
 * <p>Use a Comparator when a class has no natural order, or you need several orders. Since Java 8 the helpers
 * {@code comparing}, {@code thenComparing} and {@code reversed} build comparators without writing
 * {@code compare} by hand. {@code List.sort} is stable: items that compare equal keep their order.
 */
public class ComparatorInterfaceExample {

    record Bug(String title, int severity, int ageDays) {
    }

    public static void main(String[] args) {
        List<Bug> bugs = new ArrayList<>(List.of(
                new Bug("Login button hidden", 2, 5),
                new Bug("Payment fails", 1, 1),
                new Bug("Typo on footer", 3, 30),
                new Bug("Search slow", 2, 12)));

        Comparator<Bug> bySeverity = new Comparator<>() {
            @Override
            public int compare(Bug a, Bug b) {
                return Integer.compare(a.severity(), b.severity());
            }
        };
        bugs.sort(bySeverity);
        System.out.println("by severity: " + titles(bugs));

        bugs.sort(Comparator.comparingInt(Bug::severity).thenComparing(Bug::ageDays, Comparator.reverseOrder()));
        System.out.println("by severity, oldest first: " + titles(bugs));

        bugs.sort(Comparator.comparing(Bug::title));
        System.out.println("by title: " + titles(bugs));
    }

    private static List<String> titles(List<Bug> bugs) {
        return bugs.stream().map(Bug::title).toList();
    }
}
