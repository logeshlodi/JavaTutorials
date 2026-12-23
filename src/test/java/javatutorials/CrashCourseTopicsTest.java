package javatutorials;

import static org.assertj.core.api.Assertions.assertThat;

import javatutorials.lesson01_basics.ArithmeticOperators;
import javatutorials.lesson01_basics.PrimitiveTypes;
import javatutorials.lesson02_controlflow.BreakAndContinueDemo;
import javatutorials.lesson02_controlflow.IfElseDemo;
import javatutorials.lesson02_controlflow.SwitchDemo;
import javatutorials.lesson08_accessmodifiers.AccessModifiersDemo;
import javatutorials.lesson19_userinput.ScannerInputDemo;
import javatutorials.lesson19_userinput.SumOfNumbers;
import javatutorials.lesson21_collections.GenericsDemo;
import javatutorials.lesson21_collections.MapInterfaceDemo;
import javatutorials.lesson23_modernjava.RecordsDemo;
import javatutorials.lesson23_modernjava.SealedAndPatternMatchingDemo;
import javatutorials.lesson23_modernjava.StreamsDemo;
import javatutorials.lesson23_modernjava.VirtualThreadsDemo;
import javatutorials.support.LessonRunner;
import org.junit.jupiter.api.Test;

/** Output checks for the beginner topics from the crash course and the modern Java lessons. */
class CrashCourseTopicsTest {

    @Test
    void integerDivisionAndIncrements() {
        assertThat(LessonRunner.run(ArithmeticOperators.class))
                .contains("a / b = 3 (int division)", "a % b = 2", "postfix 7, prefix 9, x 9");
    }

    @Test
    void overflowAndCasting() {
        assertThat(LessonRunner.run(PrimitiveTypes.class))
                .contains("narrowed 9", "MAX_VALUE + 1 = -2147483648", "integer overflow");
    }

    @Test
    void gradesFollowTheFirstTrueBranch() {
        assertThat(LessonRunner.run(IfElseDemo.class))
                .contains("95 -> A", "80 -> B", "55 -> C", "30 -> Fail", "120 -> invalid");
    }

    @Test
    void switchStatementAndExpression() {
        assertThat(LessonRunner.run(SwitchDemo.class)).contains("Month 1: Winter", "SATURDAY is a Weekend, hours: 4",
                "FRIDAY is a Weekday, hours: 6", "Stopping");
    }

    @Test
    void breakContinueAndLabels() {
        assertThat(LessonRunner.run(BreakAndContinueDemo.class))
                .contains("break at 23", "odd numbers: 1 3 5 7 9", "found 99 at row 1, column 1");
    }

    @Test
    void accessLevels() {
        assertThat(LessonRunner.run(AccessModifiersDemo.class))
                .contains("public method: 1500.0", "interest 90.0", "Deposit must be positive");
    }

    @Test
    void scannerHandlesBadNumbersAndTheLeftoverNewline() {
        assertThat(LessonRunner.run(ScannerInputDemo.class, "Asha Kumar\nabc\n21\nChennai\n"))
                .contains("'abc' is not a number", "Hello Asha Kumar, 21, from Chennai", "You can vote.");
        assertThat(LessonRunner.run(SumOfNumbers.class, "4 5 x 6\n"))
                .contains("Skipping 'x'", "Count: 3, total: 15.0, average: 5.0");
    }

    @Test
    void genericsAndMaps() {
        assertThat(LessonRunner.run(GenericsDemo.class))
                .contains("Box[Asha] Box[21]", "sum of ints: 6.0", "integers added to a List<Number>: [1, 2]");
        assertThat(LessonRunner.run(MapInterfaceDemo.class))
                .contains("Ravi is now Architect, map size 3", "word count in order seen: {to=2, be=2, or=1, not=1}");
    }

    @Test
    void recordsCompareByValue() {
        assertThat(LessonRunner.run(RecordsDemo.class)).contains("equal by value: true",
                "set size after adding an equal record: 1", "salary cannot be negative");
    }

    @Test
    void sealedSwitchCoversEveryShape() {
        assertThat(LessonRunner.run(SealedAndPatternMatchingDemo.class)).contains(
                "Square[side=12.0]: a big square, area 144.00",
                "Rectangle[width=5.0, height=5.0]: a rectangle that is really a square", "nothing");
    }

    @Test
    void streamsFilterGroupAndJoin() {
        assertThat(LessonRunner.run(StreamsDemo.class)).contains("salary >= 65000: [Meena, Priya, Ravi]",
                "total payroll: 325000", "people per team: {Dev=2, Ops=1, QA=2}", "highest paid: Ravi");
    }

    @Test
    void virtualThreadsRunAThousandTasks() {
        assertThat(LessonRunner.run(VirtualThreadsDemo.class))
                .contains("1000 tasks done, sum 500500", "virtual: true");
    }
}
