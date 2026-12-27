package io.github.logeshlodi.javacore.lesson23_modernjava;

import java.util.Map;
import java.util.Optional;

/**
 * Lesson 23.5: {@link Optional}, a box that may be empty.
 *
 * <p>Returning {@code Optional<String>} instead of a String that might be null makes "there may be no answer"
 * part of the method's signature, so callers have to think about it. Use it for return values, not for fields or
 * parameters. Prefer {@code orElse}, {@code map} and {@code ifPresent} over {@code get()}, which throws when empty.
 */
public class OptionalExample {

    static final Map<Integer, String> USERS = Map.of(1, "asha", 2, "ravi");

    static Optional<String> findUser(int id) {
        return Optional.ofNullable(USERS.get(id));
    }

    public static void main(String[] args) {
        System.out.println("user 1: " + findUser(1).map(String::toUpperCase).orElse("unknown"));
        System.out.println("user 9: " + findUser(9).map(String::toUpperCase).orElse("unknown"));
        findUser(2).ifPresent(name -> System.out.println("found " + name));
        System.out.println("user 9 present? " + findUser(9).isPresent() + ", empty? " + findUser(9).isEmpty());
        String name = findUser(1).filter(n -> n.startsWith("a")).orElseGet(() -> "default");
        System.out.println("filtered: " + name);
        try {
            findUser(9).orElseThrow(() -> new IllegalArgumentException("no user 9"));
        } catch (IllegalArgumentException e) {
            System.out.println("orElseThrow: " + e.getMessage());
        }
    }
}
