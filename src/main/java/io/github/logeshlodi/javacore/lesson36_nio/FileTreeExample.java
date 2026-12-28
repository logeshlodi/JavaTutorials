package io.github.logeshlodi.javacore.lesson36_nio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

/**
 * Lesson 36.1: work with a whole folder using {@link Files} and {@link Path}.
 *
 * <p>Typical use in a test project: find every screenshot, copy a report, clean a results folder.
 * {@code Files.walk} keeps folders open, so always use it in try-with-resources.
 */
public class FileTreeExample {

    static List<String> find(Path root, String ending) throws IOException {
        try (Stream<Path> paths = Files.walk(root)) {
            return paths.filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(ending))
                    .map(path -> root.relativize(path).toString().replace('\\', '/'))
                    .sorted()
                    .toList();
        }
    }

    static void copyTree(Path source, Path target) throws IOException {
        try (Stream<Path> paths = Files.walk(source)) {
            for (Path path : paths.toList()) { // parents come before children
                Files.copy(path, target.resolve(source.relativize(path).toString()));
            }
        }
    }

    /** A folder must be empty before it can go, so delete the deepest paths first. */
    static void deleteTree(Path root) throws IOException {
        try (Stream<Path> paths = Files.walk(root)) {
            for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) {
                Files.delete(path);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        Path work = Files.createTempDirectory("lesson36");
        try {
            Path report = Files.createDirectories(work.resolve("report/images")).getParent();
            Files.writeString(report.resolve("index.html"), "<h1>Report</h1>");
            Files.writeString(report.resolve("images/login.png"), "not a real picture");

            copyTree(report, work.resolve("copy"));
            System.out.println("pictures: " + find(work, ".png"));
        } finally {
            deleteTree(work);
        }
        System.out.println("cleaned up: " + Files.notExists(work));
    }
}
