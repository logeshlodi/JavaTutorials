package io.github.logeshlodi.javacore.lesson21_collections;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Lesson 21: read {@code name:age} lines from a text file into a {@link Map}.
 *
 * <p>The file is {@code src/main/resources/data/people-ages.txt}. It is read from the classpath, so the lesson
 * does not depend on the folder you start it from. {@link LinkedHashMap} keeps the file order when printing;
 * swap in {@code HashMap} to see that a plain HashMap does not promise any order. Bad lines are reported and
 * skipped instead of stopping the whole read.
 */
public class TextFileToHashMapExample {

    static final String RESOURCE = "data/people-ages.txt";

    public static void main(String[] args) {
        Map<String, Integer> mapFromFile = readNameAges(RESOURCE);
        for (Map.Entry<String, Integer> entry : mapFromFile.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
    }

    public static Map<String, Integer> readNameAges(String resource) {
        Map<String, Integer> contents = new LinkedHashMap<>();
        InputStream stream = TextFileToHashMapExample.class.getClassLoader().getResourceAsStream(resource);
        if (stream == null) {
            throw new IllegalStateException(resource + " is not on the classpath");
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length != 2 || parts[0].isBlank()) {
                    System.out.println("Skipping line: " + line);
                    continue;
                }
                try {
                    contents.put(parts[0].trim(), Integer.parseInt(parts[1].trim()));
                } catch (NumberFormatException e) {
                    System.out.println("Skipping line with a bad age: " + line);
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return contents;
    }
}
