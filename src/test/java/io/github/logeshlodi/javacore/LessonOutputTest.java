package io.github.logeshlodi.javacore;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import io.github.logeshlodi.javacore.lesson04_constructors.ConstructorClassicExample;
import io.github.logeshlodi.javacore.lesson09_arrays.ArrayManipulationExample;
import io.github.logeshlodi.javacore.lesson10_strings.DuplicateElementsExample;
import io.github.logeshlodi.javacore.lesson14_abstraction.AbstractionClassicExample;
import io.github.logeshlodi.javacore.lesson16_oopdesign.SingletonClassicExample;
import io.github.logeshlodi.javacore.lesson18_exceptions.UserDefinedExceptionExample;
import io.github.logeshlodi.javacore.lesson20_fileio.ReadFileWithBufferedReaderExample;
import io.github.logeshlodi.javacore.lesson20_fileio.ReadPropertiesExample;
import io.github.logeshlodi.javacore.lesson20_fileio.ReadPropertiesFromFileExample;
import io.github.logeshlodi.javacore.lesson20_fileio.WriteFileWithFilesApiExample;
import io.github.logeshlodi.javacore.lesson21_collections.ComparableInterfaceExample;
import io.github.logeshlodi.javacore.lesson21_collections.ComparatorInterfaceExample;
import io.github.logeshlodi.javacore.lesson21_collections.TextFileToHashMapExample;
import io.github.logeshlodi.javacore.lesson22_threads.SynchronizedExample;
import io.github.logeshlodi.javacore.lesson22_threads.ThreadSafetyExample;
import io.github.logeshlodi.javacore.lesson24_logging.XmlConfigExample;
import io.github.logeshlodi.javacore.lesson25_exceldata.ExcelReaderExample;
import io.github.logeshlodi.javacore.lesson25_exceldata.ExcelReaderFromFileExample;
import io.github.logeshlodi.javacore.lesson25_exceldata.ExcelReaderWithFormatterExample;
import io.github.logeshlodi.javacore.lesson26_jdbc.JdbcExample;
import io.github.logeshlodi.javacore.lesson27_programs.TrianglePatternExample;
import io.github.logeshlodi.javacore.lesson28_interview.TimeAgoFormatter;
import io.github.logeshlodi.javacore.lesson29_miniproject.UseLoanExample;
import io.github.logeshlodi.javacore.support.LessonRunner;
import org.junit.jupiter.api.Test;

/** Checks that the lessons print the right answers, not just that they run. */
class LessonOutputTest {

    @Test
    void arrayManipulationPrintsTheLargestValue() {
        String output = LessonRunner.run(ArrayManipulationExample.class, "5 3\n1 2 100\n2 5 100\n3 4 100\n");
        assertThat(output.lines()).containsExactly("[100, 200, 200, 200, 100]", "200");
    }

    @Test
    void duplicatesAreFoundWithEquals() {
        assertThat(LessonRunner.run(DuplicateElementsExample.class)).contains("Duplicate count : 2");
    }

    @Test
    void userDefinedExceptionCarriesItsMessage() {
        assertThat(LessonRunner.run(UserDefinedExceptionExample.class).lines())
                .containsExactly("2", "Error 8 / 9 rounds down to 0");
    }

    @Test
    void filesAreWrittenUnderTargetAndReadBack() throws Exception {
        assertThat(LessonRunner.run(WriteFileWithFilesApiExample.class))
                .contains("Read back: Learning is Fun if it is in proper way");
        assertThat(LessonRunner.run(ReadFileWithBufferedReaderExample.class)).contains("Winter is Coming!!!");
        assertThat(Files.readString(Path.of("target/lesson-output/UsingPath.txt")))
                .isEqualTo("Learning is Fun if it is in proper way");
    }

    @Test
    void propertiesHoldNoSecrets() {
        assertThat(ReadPropertiesExample.class.getClassLoader().getResource("config/app.properties")).isNotNull();
        String output = LessonRunner.run(ReadPropertiesExample.class);
        assertThat(output).contains("Base URL: https://www.saucedemo.com").doesNotContain("@gmail.com");
    }

    @Test
    void classicSingletonHandsOutOneObject() {
        String output = LessonRunner.run(SingletonClassicExample.class);
        assertThat(output).contains("all three variables point to the same object");
        assertThat(output.lines().filter(line -> line.startsWith("hash code of")).map(line -> line.replaceAll(".*:\\s+", ""))
                .distinct()).hasSize(1);
    }

    @Test
    void propertiesCanBeReadFromAFilePath() {
        assertThat(LessonRunner.run(ReadPropertiesFromFileExample.class).lines())
                .containsExactly("https://www.saucedemo.com", "chrome", "missing key with a default: not set");
    }

    @Test
    void excelFromAFilePathPrintsTheSameAsFromTheClasspath() {
        assertThat(LessonRunner.run(ExcelReaderFromFileExample.class))
                .isEqualTo(LessonRunner.run(ExcelReaderExample.class));
    }

    @Test
    void comparatorsSortConsistently() {
        assertThat(LessonRunner.run(ComparableInterfaceExample.class).lines())
                .containsExactly("1.4 Apple", "1.12 Kiwi", "2.3 Mango", "2.10 Lime");
        assertThat(LessonRunner.run(ComparatorInterfaceExample.class).lines()).containsExactly(
                "by severity: [Payment fails, Login button hidden, Search slow, Typo on footer]",
                "by severity, oldest first: [Payment fails, Search slow, Login button hidden, Typo on footer]",
                "by title: [Login button hidden, Payment fails, Search slow, Typo on footer]");
    }

    @Test
    void textFileBecomesAMapInFileOrder() {
        Map<String, Integer> ages = TextFileToHashMapExample.readNameAges("data/people-ages.txt");
        assertThat(ages).containsExactly(Map.entry("Jack", 26), Map.entry("Ryan", 32), Map.entry("Mary", 22),
                Map.entry("Emily", 24), Map.entry("John", 45));
    }

    @Test
    void synchronizedAndAtomicCountersNeverLoseUpdates() {
        assertThat(LessonRunner.run(SynchronizedExample.class)).contains("safe count 20000");
        assertThat(LessonRunner.run(ThreadSafetyExample.class).lines()).containsExactly("requests 2000",
                "home 1000, cart 1000");
    }

    @Test
    void xmlLoggingConfigFiltersDebugAndWritesAFile() throws Exception {
        String output = LessonRunner.run(XmlConfigExample.class);
        assertThat(output).contains("This is an info message").doesNotContain("This is a debug message");
        assertThat(Path.of("target/logs/xml-lesson.log")).exists();
    }

    @Test
    void excelRowsBecomeADataProvider() {
        String[][] data = ExcelReaderWithFormatterExample.getExcelData("data/test-data.xlsx");
        assertThat(data).hasNumberOfRows(3);
        assertThat(data[0]).containsExactly("Asha", "Kumar", "asha.kumar@example.com", "9000000001", "12 Lake Road");
    }

    @Test
    void jdbcReadsBackTheInsertedRows() {
        assertThat(LessonRunner.run(JdbcExample.class).lines())
                .containsExactly("ID:1", "Name:Asha", "ID:2", "Name:Ravi");
    }

    @Test
    void invertedTrianglesHaveTheRightWidth() {
        String output = LessonRunner.run(TrianglePatternExample.class);
        assertThat(output.lines().filter(line -> line.startsWith("*")).toList())
                .containsExactly("* ", "* * ", "* * * ", "* * * * ", "* * * * * ",
                        "* * * * * ", "* * * * ", "* * * ", "* * ", "* ");
    }

    @Test
    void timeAgoFormatterCoversEveryUnit() {
        assertThat(LessonRunner.run(TimeAgoFormatter.class).lines()).containsExactly("now", "2 sec ago", "1 min ago");
        assertThat(LessonRunner.run(TimeAgoFormatter.class, "", "10:00:00", "1", "12:30:00").strip())
                .isEqualTo("2 hour ago");
    }

    @Test
    void loanMenuCalculatesCompoundInterestAndExitsOnZero() {
        String output = LessonRunner.run(UseLoanExample.class, "1\nAsha\n100000\n5\n8\n0\n");
        assertThat(output).contains("Total Amount: 146932.81", "Monthly Payment: 2448.88", "Goodbye")
                .doesNotContain("Invalid Loan Type");
    }

    @Test
    void carLoanTakesTheDiscountOff() {
        String output = LessonRunner.run(UseLoanExample.class, "2\nRavi\n100000\n5\n8\n1000\n0\n");
        assertThat(output).contains("Loan Type: Car Loan", "Total Amount: 145932.81", "Discount Amount: 1000.00");
    }

    @Test
    void loanMenuSurvivesBadInput() {
        String output = LessonRunner.run(UseLoanExample.class, "abc\n7\n");
        assertThat(output).contains("Invalid Loan Type", "No more input, exiting");
    }

    @Test
    void classicCalcPicksTheConstructorByItsArguments() {
        assertThat(LessonRunner.run(ConstructorClassicExample.class).lines())
                .containsExactly("in constructor", "17", "5 5 0", "3 3 0");
    }

    @Test
    void classicAbstractionRunsTheAbstractConstructorFirst() {
        assertThat(LessonRunner.run(AbstractionClassicExample.class).lines()).containsExactly(
                "Shape constructor called", "Circle constructor called",
                "Shape constructor called", "Rectangle constructor called",
                "Circle color is Red and area is : " + Math.PI * Math.pow(2.2, 2),
                "Rectangle color is Yellow and area is : 8.0");
    }
}
