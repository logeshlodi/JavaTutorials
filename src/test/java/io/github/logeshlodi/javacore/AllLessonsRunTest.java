package io.github.logeshlodi.javacore;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import io.github.logeshlodi.javacore.support.LessonRunner;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

/**
 * Runs every lesson that has a {@code main} method and checks that it finishes without an exception and prints
 * something. A new lesson is picked up automatically: no change to this test is needed.
 *
 * <p>Lessons that read from the keyboard get their input from {@link #KEYBOARD_INPUT}.
 */
class AllLessonsRunTest {

    /** The package every lesson lives under. */
    static final String BASE_PACKAGE = "io.github.logeshlodi.javacore";

    /** What a learner would type for the lessons that read from System.in. */
    static final Map<String, String> KEYBOARD_INPUT = Map.of(
            "io.github.logeshlodi.javacore.lesson09_arrays.ArrayManipulationExample", "5 3\n1 2 100\n2 5 100\n3 4 100\n",
            "io.github.logeshlodi.javacore.lesson18_exceptions.CheckedExceptionExample", "45\n",
            "io.github.logeshlodi.javacore.lesson18_exceptions.ExceptionHandlingBasicsExample", "7\n",
            "io.github.logeshlodi.javacore.lesson19_userinput.ScannerInputExample", "Asha Kumar\nabc\n21\nChennai\n",
            "io.github.logeshlodi.javacore.lesson19_userinput.SumOfNumbersExample", "4 5 x 6\n",
            "io.github.logeshlodi.javacore.lesson20_fileio.ReadConsoleInputExample", "hello\nstop\n",
            "io.github.logeshlodi.javacore.lesson27_programs.PrimeNumberExample", "20\n",
            "io.github.logeshlodi.javacore.lesson29_miniproject.UseLoanExample", "1\nAsha\n100000\n5\n8\n0\n");

    @TestFactory
    Stream<DynamicTest> everyLessonRuns() throws IOException, URISyntaxException {
        return lessonClasses().stream()
                .map(name -> DynamicTest.dynamicTest(name.substring(BASE_PACKAGE.length() + 1), () -> {
                    Class<?> lesson = Class.forName(name);
                    String output = assertTimeoutPreemptively(Duration.ofSeconds(30),
                            () -> LessonRunner.run(lesson, KEYBOARD_INPUT.getOrDefault(name, "")));
                    assertThat(output).as("console output of " + name).isNotBlank();
                }));
    }

    /** Every compiled class under io.github.logeshlodi.javacore.lessonNN_* that declares a main method. */
    static List<String> lessonClasses() throws IOException, URISyntaxException {
        Path classes = Path.of(AllLessonsRunTest.class.getProtectionDomain().getCodeSource().getLocation().toURI())
                .resolveSibling("classes");
        try (Stream<Path> files = Files.walk(classes.resolve(BASE_PACKAGE.replace('.', '/')))) {
            return files.filter(p -> p.toString().endsWith(".class"))
                    .map(p -> classes.relativize(p).toString().replace('\\', '/').replace('/', '.'))
                    .map(n -> n.substring(0, n.length() - ".class".length()))
                    .filter(n -> n.matches("io\\.github\\.logeshlodi\\.javacore\\.lesson\\d\\d_[a-z]+\\.[A-Za-z0-9]+"))
                    .filter(AllLessonsRunTest::hasMain)
                    .sorted()
                    .toList();
        }
    }

    private static boolean hasMain(String className) {
        try {
            return LessonRunner.hasMain(Class.forName(className));
        } catch (ClassNotFoundException e) {
            return false;
        }
    }
}
