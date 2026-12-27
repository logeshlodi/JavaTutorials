package io.github.logeshlodi.javacore.lesson21_collections;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * Lesson 21.2: Map stores key-value pairs; each key appears once.
 *
 * <ul>
 *   <li>{@link HashMap}: fastest, no order promised, one null key allowed.</li>
 *   <li>{@link LinkedHashMap}: keeps insertion order.</li>
 *   <li>{@link TreeMap}: keeps keys sorted.</li>
 *   <li>{@code Hashtable} is the old synchronized version; use {@code ConcurrentHashMap} for threads instead.</li>
 *   <li>{@code put} with an existing key replaces the value. {@code getOrDefault}, {@code putIfAbsent} and
 *       {@code merge} handle missing keys without if/else.</li>
 *   <li>Keys must have correct {@code equals} and {@code hashCode}; records get both for free.</li>
 * </ul>
 */
public class MapInterfaceExample {

    public static void main(String[] args) {
        Map<String, String> roles = new HashMap<>();
        roles.put("Asha", "Tester");
        roles.put("Ravi", "Developer");
        roles.put("Meena", "Manager");
        roles.put("Ravi", "Architect"); // same key: the value is replaced
        System.out.println("Ravi is now " + roles.get("Ravi") + ", map size " + roles.size());
        System.out.println("Unknown person: " + roles.getOrDefault("John", "no role"));

        for (Map.Entry<String, String> entry : new TreeMap<>(roles).entrySet()) {
            System.out.println("sorted: " + entry.getKey() + " -> " + entry.getValue());
        }

        Map<String, Integer> wordCount = new LinkedHashMap<>();
        for (String word : "to be or not to be".split(" ")) {
            wordCount.merge(word, 1, Integer::sum); // add 1, or start at 1 for a new word
        }
        System.out.println("word count in order seen: " + wordCount);

        wordCount.putIfAbsent("question", 0);
        wordCount.remove("not");
        wordCount.forEach((word, count) -> System.out.println(word + "=" + count));
        System.out.println("contains key 'be': " + wordCount.containsKey("be")
                + ", contains value 2: " + wordCount.containsValue(2));
    }
}
