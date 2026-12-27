package io.github.logeshlodi.javacore.lesson20_fileio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Lesson 20.5: the one-line way, {@link Files#writeString} and {@link Files#readString} (Java 11+).
 *
 * <p>For small files this is the simplest and clearest option. {@code Path.of} replaces the older
 * {@code Paths.get}.
 */
public class WriteFileWithFilesApiExample {

    public static void main(String[] args) throws IOException {
        Path path = LessonFileUtils.outputFile("UsingPath.txt");
        String content = "Learning is Fun if it is in proper way";

        Files.writeString(path, content);
        System.out.println("Read back: " + Files.readString(path));
    }
}
