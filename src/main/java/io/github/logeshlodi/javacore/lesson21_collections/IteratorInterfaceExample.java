package io.github.logeshlodi.javacore.lesson21_collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/**
 * Lesson 21.4: the {@link Iterator}, how every collection is walked.
 *
 * <p>Every {@link Collection} can give you an Iterator: {@code hasNext()} asks if there is more, {@code next()}
 * returns it. The for-each loop uses an Iterator behind the scenes. Removing items while looping must go through
 * {@code iterator.remove()}; calling {@code list.remove()} inside a for-each throws
 * {@link ConcurrentModificationException}. {@code removeIf} (Java 8+) does the same job in one line.
 */
public class IteratorInterfaceExample {

    public static void main(String[] args) {
        Collection<String> testNames = new ArrayList<>(List.of("login_ok", "login_flaky", "search_ok", "pay_flaky"));

        Iterator<String> iterator = testNames.iterator();
        while (iterator.hasNext()) {
            String name = iterator.next();
            if (name.endsWith("_flaky")) {
                iterator.remove(); // safe removal while iterating
            }
        }
        System.out.println("after removing flaky tests: " + testNames);

        List<String> again = new ArrayList<>(List.of("a_flaky", "b_ok"));
        try {
            for (String name : again) {
                if (name.endsWith("_flaky")) {
                    again.remove(name);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("list.remove inside for-each: ConcurrentModificationException");
        }
        again.removeIf(name -> name.endsWith("_flaky"));
        System.out.println("removeIf: " + again);
    }
}
