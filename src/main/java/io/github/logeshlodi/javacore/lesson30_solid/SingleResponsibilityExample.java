package io.github.logeshlodi.javacore.lesson30_solid;

import java.util.List;

/**
 * Lesson 30.1: the Single Responsibility Principle. A class should have one reason to change.
 *
 * <p>{@code GodReport} formats results <i>and</i> decides where they go. A new output (HTML instead of text) and a
 * new destination (a file instead of the console) both force a change to the same class. Split, each class has
 * one job: {@code ResultSummary} counts, {@code TextFormatter} formats, {@code ConsolePublisher} publishes.
 */
public class SingleResponsibilityExample {

    record TestResult(String name, boolean passed) {
    }

    /** Breaks SRP: counting, formatting and printing in one class. */
    static class GodReport {
        void print(List<TestResult> results) {
            long passed = results.stream().filter(TestResult::passed).count();
            System.out.println("[god] " + passed + "/" + results.size() + " passed");
        }
    }

    /** Knows how to count, nothing else. */
    record ResultSummary(long passed, long failed) {
        static ResultSummary of(List<TestResult> results) {
            long passed = results.stream().filter(TestResult::passed).count();
            return new ResultSummary(passed, results.size() - passed);
        }
    }

    /** Knows how a summary looks as text. An HtmlFormatter could sit next to it. */
    static class TextFormatter {
        String format(ResultSummary summary) {
            return summary.passed() + " passed, " + summary.failed() + " failed";
        }
    }

    /** Knows where a report goes. A FilePublisher or a SlackPublisher could replace it. */
    static class ConsolePublisher {
        void publish(String report) {
            System.out.println("[split] " + report);
        }
    }

    public static void main(String[] args) {
        List<TestResult> results = List.of(
                new TestResult("login", true), new TestResult("search", true), new TestResult("checkout", false));

        new GodReport().print(results);

        ResultSummary summary = ResultSummary.of(results);
        new ConsolePublisher().publish(new TextFormatter().format(summary));
    }
}
