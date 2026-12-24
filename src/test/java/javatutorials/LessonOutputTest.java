package javatutorials;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import javatutorials.lesson04_constructors.ConstructorDemoClassic;
import javatutorials.lesson09_arrays.ArrayManipulation;
import javatutorials.lesson10_strings.DuplicateElements;
import javatutorials.lesson14_abstraction.AbstractionExampleClassic;
import javatutorials.lesson18_exceptions.UserDefinedExceptionDemo;
import javatutorials.lesson20_fileio.ReadFileWithBufferedReader;
import javatutorials.lesson20_fileio.ReadProperties;
import javatutorials.lesson20_fileio.WriteFileWithFilesApi;
import javatutorials.lesson21_collections.ComparableInterfaceDemo;
import javatutorials.lesson21_collections.ComparatorInterfaceDemo;
import javatutorials.lesson21_collections.TextFileToHashMapExample;
import javatutorials.lesson22_threads.SynchronizedDemo;
import javatutorials.lesson22_threads.ThreadSafetyDemo;
import javatutorials.lesson24_logging.XmlConfigExample;
import javatutorials.lesson25_exceldata.ExcelReaderWithFormatter;
import javatutorials.lesson26_jdbc.JdbcDemo;
import javatutorials.lesson27_programs.TrianglePattern;
import javatutorials.lesson28_interview.TimeAgoFormatter;
import javatutorials.lesson29_miniproject.UseLoan;
import javatutorials.support.LessonRunner;
import org.junit.jupiter.api.Test;

/** Checks that the lessons print the right answers, not just that they run. */
class LessonOutputTest {

    @Test
    void arrayManipulationPrintsTheLargestValue() {
        String output = LessonRunner.run(ArrayManipulation.class, "5 3\n1 2 100\n2 5 100\n3 4 100\n");
        assertThat(output.lines()).containsExactly("[100, 200, 200, 200, 100]", "200");
    }

    @Test
    void duplicatesAreFoundWithEquals() {
        assertThat(LessonRunner.run(DuplicateElements.class)).contains("Duplicate count : 2");
    }

    @Test
    void userDefinedExceptionCarriesItsMessage() {
        assertThat(LessonRunner.run(UserDefinedExceptionDemo.class).lines())
                .containsExactly("2", "Error 8 / 9 rounds down to 0");
    }

    @Test
    void filesAreWrittenUnderTargetAndReadBack() throws Exception {
        assertThat(LessonRunner.run(WriteFileWithFilesApi.class))
                .contains("Read back: Learning is Fun if it is in proper way");
        assertThat(LessonRunner.run(ReadFileWithBufferedReader.class)).contains("Winter is Coming!!!");
        assertThat(Files.readString(Path.of("target/lesson-output/UsingPath.txt")))
                .isEqualTo("Learning is Fun if it is in proper way");
    }

    @Test
    void propertiesHoldNoSecrets() {
        assertThat(ReadProperties.class.getClassLoader().getResource("config/app.properties")).isNotNull();
        String output = LessonRunner.run(ReadProperties.class);
        assertThat(output).contains("Base URL: https://www.saucedemo.com").doesNotContain("@gmail.com");
    }

    @Test
    void comparatorsSortConsistently() {
        assertThat(LessonRunner.run(ComparableInterfaceDemo.class).lines())
                .containsExactly("1.4 Apple", "1.12 Kiwi", "2.3 Mango", "2.10 Lime");
        assertThat(LessonRunner.run(ComparatorInterfaceDemo.class).lines()).containsExactly(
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
        assertThat(LessonRunner.run(SynchronizedDemo.class)).contains("safe count 20000");
        assertThat(LessonRunner.run(ThreadSafetyDemo.class).lines()).containsExactly("requests 2000",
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
        String[][] data = ExcelReaderWithFormatter.getExcelData("data/TestData.xlsx");
        assertThat(data).hasNumberOfRows(3);
        assertThat(data[0]).containsExactly("Asha", "Kumar", "asha.kumar@example.com", "9000000001", "12 Lake Road");
    }

    @Test
    void jdbcReadsBackTheInsertedRows() {
        assertThat(LessonRunner.run(JdbcDemo.class).lines())
                .containsExactly("ID:1", "Name:Asha", "ID:2", "Name:Ravi");
    }

    @Test
    void invertedTrianglesHaveTheRightWidth() {
        String output = LessonRunner.run(TrianglePattern.class);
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
        String output = LessonRunner.run(UseLoan.class, "1\nAsha\n100000\n5\n8\n0\n");
        assertThat(output).contains("Total Amount: 146932.81", "Monthly Payment: 2448.88", "Goodbye")
                .doesNotContain("Invalid Loan Type");
    }

    @Test
    void carLoanTakesTheDiscountOff() {
        String output = LessonRunner.run(UseLoan.class, "2\nRavi\n100000\n5\n8\n1000\n0\n");
        assertThat(output).contains("Loan Type: Car Loan", "Total Amount: 145932.81", "Discount Amount: 1000.00");
    }

    @Test
    void loanMenuSurvivesBadInput() {
        String output = LessonRunner.run(UseLoan.class, "abc\n7\n");
        assertThat(output).contains("Invalid Loan Type", "No more input, exiting");
    }

    @Test
    void classicCalcPicksTheConstructorByItsArguments() {
        assertThat(LessonRunner.run(ConstructorDemoClassic.class).lines())
                .containsExactly("in constructor", "17", "5 5 0", "3 3 0");
    }

    @Test
    void classicAbstractionRunsTheAbstractConstructorFirst() {
        assertThat(LessonRunner.run(AbstractionExampleClassic.class).lines()).containsExactly(
                "Shape constructor called", "Circle constructor called",
                "Shape constructor called", "Rectangle constructor called",
                "Circle color is Red and area is : " + Math.PI * Math.pow(2.2, 2),
                "Rectangle color is Yellow and area is : 8.0");
    }
}
