package io.github.logeshlodi.javacore.lesson20_fileio;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Lesson 20.3: write text with a {@link BufferedWriter}.
 *
 * <p>A buffered writer collects characters in memory and writes them in larger blocks, which is faster than a bare
 * FileWriter when you write many lines. {@link Files#newBufferedWriter} is the modern way to create one.
 */
public class WriteFileWithBufferedWriterExample {

    static final String FILE_NAME = "UsingBufferedWriter.txt";

    public static void main(String[] args) throws IOException {
        Path location = LessonFileUtils.outputFile(FILE_NAME);
        String content = "Winter is Coming!!!";

        try (BufferedWriter bufferedWriter = Files.newBufferedWriter(location, StandardCharsets.UTF_8)) {
            bufferedWriter.write(content);
            bufferedWriter.newLine();
        }
        System.out.println("Wrote '" + content + "' to " + location);
    }
}
