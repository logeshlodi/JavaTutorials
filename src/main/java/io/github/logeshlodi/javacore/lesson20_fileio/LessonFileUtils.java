package io.github.logeshlodi.javacore.lesson20_fileio;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Where the file lessons read and write.
 *
 * <p>The old examples wrote text files into the project root, so every run left files that ended up committed.
 * Writing under {@code target/lesson-output} keeps the repository clean: {@code mvn clean} deletes it and git
 * ignores it.
 */
public final class LessonFileUtils {

    /** Folder for files the lessons create. Override with -Dlesson.output.dir=... if you want another place. */
    public static final Path OUTPUT_DIR = Path.of(System.getProperty("lesson.output.dir", "target/lesson-output"));

    private LessonFileUtils() {
    }

    /** Returns a path inside the output folder and creates the folder when it is missing. */
    public static Path outputFile(String fileName) {
        try {
            Files.createDirectories(OUTPUT_DIR);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not create " + OUTPUT_DIR, e);
        }
        return OUTPUT_DIR.resolve(fileName);
    }
}
