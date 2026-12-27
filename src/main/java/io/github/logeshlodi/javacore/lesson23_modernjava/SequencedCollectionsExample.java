package io.github.logeshlodi.javacore.lesson23_modernjava;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.SequencedMap;
import java.util.SequencedSet;

/**
 * Lesson 23.8: sequenced collections (Java 21+).
 *
 * <p>Lists, LinkedHashSet, LinkedHashMap, TreeSet and Deque all have an order, but before Java 21 each had its own
 * way to reach the first and last element ({@code list.get(list.size() - 1)}, {@code deque.peekLast()}...). They
 * now share {@code getFirst}, {@code getLast}, {@code addFirst}, {@code addLast} and {@code reversed}.
 */
public class SequencedCollectionsExample {

    public static void main(String[] args) {
        List<String> steps = new ArrayList<>(List.of("open browser", "log in", "check out"));
        steps.addFirst("start grid");
        System.out.println("first " + steps.getFirst() + ", last " + steps.getLast());
        System.out.println("reversed " + steps.reversed());

        SequencedSet<Integer> seen = new LinkedHashSet<>(List.of(3, 1, 2));
        System.out.println("set first " + seen.getFirst() + ", reversed " + seen.reversed());

        SequencedMap<String, Integer> scores = new LinkedHashMap<>();
        scores.put("Asha", 90);
        scores.put("Ravi", 85);
        scores.putFirst("Meena", 95);
        System.out.println("map first " + scores.firstEntry() + ", last " + scores.lastEntry());
    }
}
