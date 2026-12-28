package io.github.logeshlodi.javacore.lesson35_functional;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Lesson 35.2: more from streams.
 *
 * <p>{@code flatMap} turns a list of lists into one list. {@code groupingBy} is SQL's GROUP BY. A stream does
 * nothing until a terminal step such as {@code toList} or {@code count} asks for a result, and it can be used
 * only once.
 */
public class StreamCollectorsExample {

    record TestResult(String suite, String name, boolean passed, List<String> tags) {
    }

    static final List<TestResult> RESULTS = List.of(
            new TestResult("login", "valid user", true, List.of("smoke", "ui")),
            new TestResult("login", "wrong password", false, List.of("ui")),
            new TestResult("cart", "add item", true, List.of("smoke", "api")));

    static List<String> allTags(List<TestResult> results) {
        return results.stream().flatMap(r -> r.tags().stream()).distinct().sorted().toList();
    }

    static Map<String, Long> countBySuite(List<TestResult> results) {
        return results.stream().collect(Collectors.groupingBy(TestResult::suite, TreeMap::new, Collectors.counting()));
    }

    /** partitioningBy always has both keys, true and false, even when one side is empty. */
    static Map<Boolean, List<String>> namesByPassed(List<TestResult> results) {
        return results.stream().collect(Collectors.partitioningBy(TestResult::passed,
                Collectors.mapping(TestResult::name, Collectors.toList())));
    }

    public static void main(String[] args) {
        System.out.println("tags " + allTags(RESULTS));
        System.out.println("per suite " + countBySuite(RESULTS));
        System.out.println("passed and failed " + namesByPassed(RESULTS));

        Stream<String> lazy = Stream.of("a", "b").filter(s -> {
            System.out.println("  looking at " + s);
            return true;
        });
        System.out.println("nothing has run yet");
        System.out.println("now it runs: " + lazy.toList());
    }
}
