package io.github.logeshlodi.javacore.lesson21_collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Lesson 21.3: collections that cannot change.
 *
 * <p>{@code List.of}, {@code Set.of} and {@code Map.of} (Java 9+) create small unmodifiable collections in one
 * line. Trying to change them throws {@link UnsupportedOperationException}, and they refuse nulls. Returning
 * unmodifiable collections from a class protects its data: callers cannot add to your list behind your back.
 * {@code List.copyOf} makes an unmodifiable copy; {@code Collections.unmodifiableList} is only a read-only view of
 * a list that can still change underneath.
 */
public class ImmutableCollectionsExample {

    public static void main(String[] args) {
        List<String> browsers = List.of("chrome", "firefox", "edge");
        Set<Integer> ports = Set.of(80, 443);
        Map<String, Integer> timeouts = Map.of("page", 30, "script", 10);
        System.out.println(browsers + " " + ports.size() + " ports " + timeouts.get("page") + "s page timeout");

        try {
            browsers.add("safari");
        } catch (UnsupportedOperationException e) {
            System.out.println("List.of cannot be changed");
        }

        List<String> source = new ArrayList<>(browsers);
        List<String> copy = List.copyOf(source);
        List<String> view = Collections.unmodifiableList(source);
        source.add("safari");
        System.out.println("copy stays " + copy.size() + ", view now shows " + view.size());
    }
}
