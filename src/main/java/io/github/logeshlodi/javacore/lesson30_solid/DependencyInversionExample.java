package io.github.logeshlodi.javacore.lesson30_solid;

import java.util.ArrayList;
import java.util.List;

/**
 * Lesson 30.5: the Dependency Inversion Principle. Depend on abstractions, not on concrete classes.
 *
 * <p>A test runner that does {@code new EmailSender()} inside can only ever send e-mail, and its own tests send
 * real e-mail. When it asks for a {@code Notifier} in its constructor (dependency injection), the caller decides:
 * e-mail in production, a console notifier on a laptop, a recording fake in a unit test. Selenium tests that take
 * a {@code WebDriver} instead of creating {@code new ChromeDriver()} follow the same rule.
 */
public class DependencyInversionExample {

    interface Notifier {
        void notify(String message);
    }

    static class ConsoleNotifier implements Notifier {
        @Override
        public void notify(String message) {
            System.out.println("[console] " + message);
        }
    }

    /** A fake for tests: it remembers instead of sending. */
    static class RecordingNotifier implements Notifier {
        final List<String> sent = new ArrayList<>();

        @Override
        public void notify(String message) {
            sent.add(message);
        }
    }

    static class NightlyRun {
        private final Notifier notifier;

        NightlyRun(Notifier notifier) {
            this.notifier = notifier;
        }

        void finish(int failed) {
            notifier.notify(failed == 0 ? "Nightly run is green" : "Nightly run has " + failed + " failures");
        }
    }

    public static void main(String[] args) {
        new NightlyRun(new ConsoleNotifier()).finish(2);

        RecordingNotifier fake = new RecordingNotifier();
        new NightlyRun(fake).finish(0);
        System.out.println("the fake recorded: " + fake.sent);
    }
}
