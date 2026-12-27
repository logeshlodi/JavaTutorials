package io.github.logeshlodi.javacore.lesson20_fileio;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

/**
 * Lesson 20.4: write raw bytes with {@link FileOutputStream}.
 *
 * <p>Streams work with bytes, writers work with characters. Use a stream for binary data such as images or PDFs;
 * for text, turn the string into bytes with an explicit charset first.
 */
public class WriteFileWithFileOutputStreamExample {

    public static void main(String[] args) throws IOException {
        Path location = LessonFileUtils.outputFile("UsingFileOutputStream.txt");
        String content = "Learn Selenium & TestNG";

        try (OutputStream outputStream = new FileOutputStream(location.toFile())) {
            outputStream.write(content.getBytes(StandardCharsets.UTF_8));
        }
        System.out.println("Wrote " + content.length() + " bytes to " + location);
    }
}
