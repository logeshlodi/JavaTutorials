package javatutorials.lesson20_fileio;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Lesson 20.6: read a file line by line with a {@link BufferedReader}.
 *
 * <p>It reads the file that {@link WriteFileWithBufferedWriter} creates, and runs that lesson first when the file
 * is not there yet. {@code readLine()} returns {@code null} at the end of the file.
 */
public class ReadFileWithBufferedReader {

    public static void main(String[] args) throws IOException {
        Path location = LessonFiles.outputFile(WriteFileWithBufferedWriter.FILE_NAME);
        if (Files.notExists(location)) {
            WriteFileWithBufferedWriter.main(args);
        }

        try (BufferedReader bufferedReader = Files.newBufferedReader(location, StandardCharsets.UTF_8)) {
            String currentLine;
            while ((currentLine = bufferedReader.readLine()) != null) {
                System.out.println(currentLine);
            }
        }
    }
}
