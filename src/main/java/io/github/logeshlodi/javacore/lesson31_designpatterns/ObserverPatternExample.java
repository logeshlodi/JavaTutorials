package io.github.logeshlodi.javacore.lesson31_designpatterns;

import java.util.ArrayList;
import java.util.List;

/**
 * Lesson 31.4: Observer. Objects subscribe to events and are told when they happen.
 *
 * <p>TestNG's {@code ITestListener}, JUnit's extensions and Cucumber's plugins are observers: the runner fires
 * "test failed" and every listener reacts in its own way, one takes a screenshot, one writes the report, one
 * posts to the team channel. The runner does not know any of them.
 */
public class ObserverPatternExample {

    interface TestListener {
        void onFinish(String test, boolean passed);
    }

    static class Runner {
        private final List<TestListener> listeners = new ArrayList<>();

        void subscribe(TestListener listener) {
            listeners.add(listener);
        }

        void run(String test, boolean passed) {
            listeners.forEach(listener -> listener.onFinish(test, passed));
        }
    }

    static class ReportListener implements TestListener {
        final List<String> lines = new ArrayList<>();

        @Override
        public void onFinish(String test, boolean passed) {
            lines.add(test + ": " + (passed ? "PASS" : "FAIL"));
        }
    }

    public static void main(String[] args) {
        Runner runner = new Runner();
        ReportListener report = new ReportListener();
        runner.subscribe(report);
        runner.subscribe((test, passed) -> {
            if (!passed) {
                System.out.println("screenshot saved for " + test);
            }
        });

        runner.run("login", true);
        runner.run("checkout", false);

        System.out.println("report: " + report.lines);
    }
}
