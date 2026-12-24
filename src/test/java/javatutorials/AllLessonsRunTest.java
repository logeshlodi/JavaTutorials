package javatutorials;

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
import javatutorials.support.LessonRunner;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

/**
 * Runs every lesson that has a {@code main} method and checks that it finishes without an exception and prints
 * something. A new lesson is picked up automatically: no change to this test is needed.
 *
 * <p>Lessons that read from the keyboard get their input from {@link #KEYBOARD_INPUT}.
 */
class AllLessonsRunTest {

    /** What a learner would type for the lessons that read from System.in. */
    static final Map<String, String> KEYBOARD_INPUT = Map.of(
            "javatutorials.lesson09_arrays.ArrayManipulation", "5 3\n1 2 100\n2 5 100\n3 4 100\n",
            "javatutorials.lesson18_exceptions.CheckedExceptionDemo", "45\n",
            "javatutorials.lesson18_exceptions.LearnExceptionHandling", "7\n",
            "javatutorials.lesson19_userinput.ScannerInputDemo", "Asha Kumar\nabc\n21\nChennai\n",
            "javatutorials.lesson19_userinput.SumOfNumbers", "4 5 x 6\n",
            "javatutorials.lesson20_fileio.ReadConsoleInput", "hello\nstop\n",
            "javatutorials.lesson27_programs.PrimeNumber", "20\n",
            "javatutorials.lesson29_miniproject.UseLoan", "1\nAsha\n100000\n5\n8\n0\n");

    @TestFactory
    Stream<DynamicTest> everyLessonRuns() throws IOException, URISyntaxException {
        return lessonClasses().stream()
                .map(name -> DynamicTest.dynamicTest(name.substring("javatutorials.".length()), () -> {
                    Class<?> lesson = Class.forName(name);
                    String output = assertTimeoutPreemptively(Duration.ofSeconds(30),
                            () -> LessonRunner.run(lesson, KEYBOARD_INPUT.getOrDefault(name, "")));
                    assertThat(output).as("console output of " + name).isNotBlank();
                }));
    }

    /** Every compiled class under javatutorials.lessonNN_* that declares a main method. */
    static List<String> lessonClasses() throws IOException, URISyntaxException {
        Path classes = Path.of(AllLessonsRunTest.class.getProtectionDomain().getCodeSource().getLocation().toURI())
                .resolveSibling("classes");
        try (Stream<Path> files = Files.walk(classes.resolve("javatutorials"))) {
            return files.filter(p -> p.toString().endsWith(".class"))
                    .map(p -> classes.relativize(p).toString().replace('\\', '/').replace('/', '.'))
                    .map(n -> n.substring(0, n.length() - ".class".length()))
                    .filter(n -> n.matches("javatutorials\\.lesson\\d\\d_[a-z]+\\.[A-Za-z0-9]+"))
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
