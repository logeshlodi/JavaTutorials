package io.github.logeshlodi.javacore.lesson14_abstraction;

/**
 * Lesson 14.2: why abstract classes? Write the common steps once and leave only the differences open.
 *
 * <p>This is the Template Method pattern, which test frameworks use all the time: a base test class runs set-up,
 * the test steps and tear-down in a fixed order, and each subclass fills in only its own steps. Without the
 * abstract class, every test would copy the set-up and tear-down and they would drift apart.
 */
public class WhyAbstractExample {

    abstract static class UiTest {
        final void run() { // final: the order of the steps cannot be changed by a subclass
            System.out.println("open browser");
            steps();
            System.out.println("close browser");
        }

        abstract void steps();
    }

    static class LoginTest extends UiTest {
        @Override
        void steps() {
            System.out.println("  type user name and password, check the dashboard");
        }
    }

    static class SearchTest extends UiTest {
        @Override
        void steps() {
            System.out.println("  search for 'java', check the results");
        }
    }

    public static void main(String[] args) {
        new LoginTest().run();
        new SearchTest().run();
    }
}
