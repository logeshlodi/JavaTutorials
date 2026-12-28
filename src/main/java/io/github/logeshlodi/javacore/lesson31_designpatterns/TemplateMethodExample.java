package io.github.logeshlodi.javacore.lesson31_designpatterns;

import java.util.ArrayList;
import java.util.List;

/**
 * Lesson 31.6: Template Method. A base class fixes the order of the steps; subclasses fill in some of them.
 *
 * <p>The old "BaseTest" class is a template: set up, run, always tear down, in that order, whatever the test.
 * {@code run()} is final so no subclass can forget the tear-down. JUnit's {@code @BeforeEach} and
 * {@code @AfterEach} give the same guarantee without inheritance, which is why modern frameworks prefer them.
 */
public class TemplateMethodExample {

    abstract static class UiTest {
        final List<String> steps = new ArrayList<>();

        /** The template: the order never changes, and tearDown always runs. */
        final boolean run() {
            setUp();
            try {
                test();
                return true;
            } catch (AssertionError e) {
                steps.add("failed: " + e.getMessage());
                return false;
            } finally {
                tearDown();
            }
        }

        void setUp() {
            steps.add("start browser");
        }

        abstract void test();

        void tearDown() {
            steps.add("quit browser");
        }
    }

    static class SearchTest extends UiTest {
        @Override
        void test() {
            steps.add("search for 'java'");
        }
    }

    static class BrokenCartTest extends UiTest {
        @Override
        void test() {
            steps.add("open cart");
            throw new AssertionError("cart is empty");
        }
    }

    public static void main(String[] args) {
        for (UiTest test : new UiTest[] {new SearchTest(), new BrokenCartTest()}) {
            boolean passed = test.run();
            System.out.println(test.getClass().getSimpleName() + " passed=" + passed + " " + test.steps);
        }
    }
}
