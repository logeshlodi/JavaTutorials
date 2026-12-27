package io.github.logeshlodi.javacore.lesson21_collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Lesson 21.6: {@link Comparable}, the natural order of a class.
 *
 * <p>A class that implements {@code Comparable<T>} decides how it sorts by default: {@code compareTo} returns a
 * negative number, zero or a positive number. Always return 0 for equal values, and use {@code Integer.compare}
 * rather than subtraction, which can overflow. {@code Collections.sort}, {@code TreeSet} and {@code TreeMap} all use
 * this order. For other orders, use a Comparator (next lesson).
 */
public class ComparableInterfaceExample {

    record Release(String name, int major, int minor) implements Comparable<Release> {
        @Override
        public int compareTo(Release other) {
            int byMajor = Integer.compare(major, other.major);
            return byMajor != 0 ? byMajor : Integer.compare(minor, other.minor);
        }
    }

    public static void main(String[] args) {
        List<Release> releases = new ArrayList<>(List.of(
                new Release("Lime", 2, 10),
                new Release("Apple", 1, 4),
                new Release("Mango", 2, 3),
                new Release("Kiwi", 1, 12)));
        Collections.sort(releases);
        for (Release release : releases) {
            System.out.println(release.major() + "." + release.minor() + " " + release.name());
        }
    }
}
