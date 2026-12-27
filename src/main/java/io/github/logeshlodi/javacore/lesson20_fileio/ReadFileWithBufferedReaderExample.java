package io.github.logeshlodi.javacore.lesson20_fileio;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Lesson 20.6: read a file line by line with a {@link BufferedReader}.
 *
 * <p>It reads the file that {@link WriteFileWithBufferedWriterExample} creates, and runs that lesson first when the file
 * is not there yet. {@code readLine()} returns {@code null} at the end of the file.
 */
public class ReadFileWithBufferedReaderExample {

    public static void main(String[] args) throws IOException {
        Path location = LessonFileUtils.outputFile(WriteFileWithBufferedWriterExample.FILE_NAME);
        if (Files.notExists(location)) {
            WriteFileWithBufferedWriterExample.main(args);
        }

        try (BufferedReader bufferedReader = Files.newBufferedReader(location, StandardCharsets.UTF_8)) {
            String currentLine;
            while ((currentLine = bufferedReader.readLine()) != null) {
                System.out.println(currentLine);
            }
        }
    }
}
