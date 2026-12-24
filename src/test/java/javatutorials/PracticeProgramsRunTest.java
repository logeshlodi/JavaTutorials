package javatutorials;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import javatutorials.support.LessonRunner;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

/**
 * Runs every program in {@code javatutorials.practiceprograms} (the original 2019 programs from
 * {@code All Programs.zip}) and checks that each one exits normally.
 *
 * <p>Each program runs in its own JVM, started in {@code target/practice-run}, because some of them call
 * {@code System.exit} or create files in the folder they start in. Most read from the keyboard: they get
 * {@link #DEFAULT_INPUT}, or their own input from {@link #INPUT}.
 */
class PracticeProgramsRunTest {

    static final String DEFAULT_INPUT = "5\n4\n3\n2\n1\n5\n6\n7\n8\n9\n";

    static final Map<String, String> INPUT = Map.of(
            "javatutorials.practiceprograms.CheckItIsPangramOrNot", "The quick brown fox jumps over the lazy dog\n",
            "javatutorials.practiceprograms.CheckAnagaramsOrNot", "listen\nsilent\n",
            "javatutorials.practiceprograms.CheckAnagramOrNot", "listen\nsilent\n");

    /** Interview "what does this print?" programs that end with an uncaught exception on purpose. */
    static final Set<String> ENDS_WITH_EXCEPTION = Set.of("ExceptionExample2", "ExceptionExample3",
            "ExceptionExample4", "ExceptionExample5", "ExceptionHanfling");

    @TestFactory
    Stream<DynamicTest> everyPracticeProgramRuns() throws IOException, URISyntaxException {
        return programs().stream().map(name -> DynamicTest.dynamicTest(name.substring(name.lastIndexOf('.') + 1),
                () -> {
                    Result result = assertTimeoutPreemptively(Duration.ofSeconds(30),
                            () -> runInOwnJvm(name, INPUT.getOrDefault(name, DEFAULT_INPUT)));
                    String simpleName = name.substring(name.lastIndexOf('.') + 1);
                    if (ENDS_WITH_EXCEPTION.contains(simpleName)) {
                        assertThat(result.output()).contains("java.lang.ArithmeticException: / by zero");
                        System.out.println("Practice program OK: " + simpleName + " (ends with its ArithmeticException)");
                    } else {
                        assertThat(result.exitCode()).as(name + " output:%n%s", result.output()).isZero();
                        System.out.println("Practice program OK: " + simpleName + " (exit 0)");
                    }
                }));
    }

    /**
     * The 161 programs from the laptop's {@code src/allCompletePrograms} folder are the classes of the same
     * name here. This fails if one of them is removed or loses its {@code main}, so none can go missing.
     */
    @Test
    void everyLaptopProgramRunsHere() throws IOException, URISyntaxException {
        List<String> laptopPrograms;
        try (var in = PracticeProgramsRunTest.class.getResourceAsStream("/laptop-allCompletePrograms.txt")) {
            assertThat(in).as("laptop-allCompletePrograms.txt on the test classpath").isNotNull();
            laptopPrograms = new String(in.readAllBytes(), StandardCharsets.UTF_8).lines()
                    .map(String::strip)
                    .filter(line -> !line.isEmpty() && !line.startsWith("#"))
                    .map(n -> "javatutorials.practiceprograms." + n)
                    .toList();
        }

        assertThat(laptopPrograms).hasSize(161);
        assertThat(programs()).containsAll(laptopPrograms);
        System.out.println("All " + laptopPrograms.size() + " laptop programs (src/allCompletePrograms) run above");
    }

    record Result(int exitCode, String output) {
    }

    static Result runInOwnJvm(String className, String keyboardInput) throws IOException, InterruptedException {
        Path workDir = Files.createDirectories(Path.of("target", "practice-run"));
        Path java = Path.of(System.getProperty("java.home"), "bin", "java");
        Process process = new ProcessBuilder(java.toString(), "-cp", System.getProperty("java.class.path"),
                className)
                .directory(workDir.toFile())
                .redirectErrorStream(true)
                .start();
        try (var stdin = process.getOutputStream()) {
            stdin.write(keyboardInput.getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            // the program finished before reading all the input: that is fine
        }
        String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        return new Result(process.waitFor(), output);
    }

    static List<String> programs() throws IOException, URISyntaxException {
        Path classes = Path.of(PracticeProgramsRunTest.class.getProtectionDomain().getCodeSource().getLocation()
                .toURI()).resolveSibling("classes");
        try (Stream<Path> files = Files.list(classes.resolve("javatutorials/practiceprograms"))) {
            return files.map(p -> p.getFileName().toString())
                    .filter(n -> n.endsWith(".class") && !n.contains("$"))
                    .map(n -> "javatutorials.practiceprograms." + n.substring(0, n.length() - ".class".length()))
                    .filter(PracticeProgramsRunTest::hasMain)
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
