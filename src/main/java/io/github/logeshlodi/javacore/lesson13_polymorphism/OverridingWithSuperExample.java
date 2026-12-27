package io.github.logeshlodi.javacore.lesson13_polymorphism;

/**
 * Lesson 13.4: calling the parent's version with {@code super.method()}.
 *
 * <p>An override can add to the parent's behaviour instead of replacing it. Without {@code super.}, calling
 * {@code describe()} inside {@code describe()} would call itself forever (StackOverflowError).
 * {@code @Override} asks the compiler to check that you really are overriding something.
 */
public class OverridingWithSuperExample {

    static class Report {
        String describe() {
            return "Report";
        }
    }

    static class TestReport extends Report {
        private final int passed;
        private final int failed;

        TestReport(int passed, int failed) {
            this.passed = passed;
            this.failed = failed;
        }

        @Override
        String describe() {
            return super.describe() + ": " + passed + " passed, " + failed + " failed";
        }
    }

    public static void main(String[] args) {
        System.out.println(new Report().describe());
        System.out.println(new TestReport(42, 3).describe());
    }
}
