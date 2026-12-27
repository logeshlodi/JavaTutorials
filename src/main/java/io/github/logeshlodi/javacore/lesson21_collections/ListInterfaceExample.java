package io.github.logeshlodi.javacore.lesson21_collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Lesson 21.5: the List interface and the Collections helper class.
 *
 * <p>A List keeps insertion order, allows duplicates and has an index. Declare variables as the interface
 * ({@code List<Integer>}) and pick the class once ({@code new ArrayList<>()}), so you can switch to a LinkedList
 * later without touching the rest of the code. {@link Collections} has ready-made algorithms: sort, reverse,
 * shuffle, max, frequency. The shuffle uses a fixed seed here so the output is the same every run.
 */
public class ListInterfaceExample {

    public static void main(String[] args) {
        List<Integer> responseTimesMs = new ArrayList<>(List.of(320, 180, 450, 180, 210));
        System.out.println("as recorded: " + responseTimesMs);

        Collections.sort(responseTimesMs);
        System.out.println("sorted: " + responseTimesMs);
        Collections.reverse(responseTimesMs);
        System.out.println("reversed: " + responseTimesMs);
        System.out.println("slowest: " + Collections.max(responseTimesMs)
                + ", 180 appears " + Collections.frequency(responseTimesMs, 180) + " times");

        Collections.shuffle(responseTimesMs, new Random(42));
        System.out.println("shuffled with seed 42: " + responseTimesMs);

        responseTimesMs.set(0, 999);
        responseTimesMs.remove(Integer.valueOf(999)); // remove(Object), not remove(int index)
        System.out.println("after set and remove: " + responseTimesMs + ", size " + responseTimesMs.size());
    }
}
