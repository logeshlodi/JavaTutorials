package io.github.logeshlodi.javacore.lesson20_fileio;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

/**
 * Lesson 20.2: write text with {@link FileWriter}.
 *
 * <p>FileWriter writes characters straight to the file. Every write call can reach the disk, so for many small
 * writes wrap it in a BufferedWriter (next lesson). Two modern habits are shown here: try-with-resources closes the
 * file even when an exception is thrown, and the charset is given explicitly so the result is the same on Windows
 * and Linux.
 */
public class WriteFileWithFileWriterExample {

    public static void main(String[] args) throws IOException {
        Path location = LessonFileUtils.outputFile("UsingFileWriter.txt");
        String content = "Learning Java is Simple!";

        try (Writer fileWriter = new FileWriter(location.toFile(), StandardCharsets.UTF_8)) {
            fileWriter.write(content);
        }
        System.out.println("Wrote '" + content + "' to " + location);
    }
}
