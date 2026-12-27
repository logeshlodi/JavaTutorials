package io.github.logeshlodi.javacore.lesson17_wrappers;

import java.util.ArrayList;
import java.util.List;

/**
 * Lesson 17: wrapper classes, autoboxing and unboxing.
 *
 * <p>Each primitive has a wrapper class ({@code int}/{@link Integer}, {@code double}/{@link Double},
 * {@code boolean}/{@link Boolean}...). Collections hold objects, so {@code List<Integer>} stores wrappers. Java
 * converts automatically: boxing (int to Integer) and unboxing (Integer to int).
 *
 * <ul>
 *   <li>{@code new Integer(5)} is deprecated for removal; use {@code Integer.valueOf(5)} or just {@code 5}.</li>
 *   <li>Compare wrappers with {@code equals}: {@code ==} compares references and only works by luck for small
 *       values (-128 to 127 are cached).</li>
 *   <li>Unboxing a {@code null} throws a NullPointerException.</li>
 *   <li>{@code Integer.parseInt} turns text into a number and throws {@link NumberFormatException} on bad text.</li>
 * </ul>
 */
public class WrapperClassesExample {

    public static void main(String[] args) {
        int primitive = 5;
        Integer boxed = primitive;          // autoboxing
        int unboxed = boxed;                // auto-unboxing
        Integer explicit = Integer.valueOf(primitive);
        System.out.println(boxed + " " + unboxed + " " + explicit.intValue());

        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);                    // boxed for you
        int first = numbers.getFirst();     // unboxed for you
        System.out.println("first in list: " + first);

        int parsed = Integer.parseInt("123");
        double price = Double.parseDouble("99.50");
        System.out.println("parsed " + (parsed + 1) + ", price " + price);
        try {
            Integer.parseInt("12a");
        } catch (NumberFormatException e) {
            System.out.println("bad number: " + e.getMessage());
        }

        Integer small1 = 100;
        Integer small2 = 100;
        Integer big1 = 1000;
        Integer big2 = 1000;
        System.out.println("100 == 100: " + (small1 == small2) + " (cached), 1000 == 1000: " + (big1 == big2)
                + ", 1000 equals 1000: " + big1.equals(big2));

        Integer missing = null;
        try {
            int value = missing;
            System.out.println(value);
        } catch (NullPointerException e) {
            System.out.println("unboxing null throws NullPointerException");
        }
        System.out.println("max int: " + Integer.MAX_VALUE + ", binary of 10: " + Integer.toBinaryString(10));
    }
}
