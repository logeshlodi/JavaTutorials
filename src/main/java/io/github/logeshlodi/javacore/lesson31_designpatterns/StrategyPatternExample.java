package io.github.logeshlodi.javacore.lesson31_designpatterns;

import java.util.Map;

/**
 * Lesson 31.3: Strategy. Several interchangeable ways to do one job, chosen at run time.
 *
 * <p>A test needs a logged-in user. On a laptop it may log in through the page; in CI it calls the API and sets a
 * token, which is ten times faster; against a mock it uses a fixed token. Each is a {@code LoginStrategy}; the
 * test only says "log in", and configuration picks the strategy.
 */
public class StrategyPatternExample {

    interface LoginStrategy {
        String logIn(String user);
    }

    static class UiLogin implements LoginStrategy {
        @Override
        public String logIn(String user) {
            return "typed " + user + "'s name and password into the login page";
        }
    }

    static class ApiLogin implements LoginStrategy {
        @Override
        public String logIn(String user) {
            return "POST /api/login for " + user + ", stored the token in a cookie";
        }
    }

    static class MockLogin implements LoginStrategy {
        @Override
        public String logIn(String user) {
            return "used the fixed mock token for " + user;
        }
    }

    static final Map<String, LoginStrategy> STRATEGIES = Map.of(
            "ui", new UiLogin(), "api", new ApiLogin(), "mock", new MockLogin());

    public static void main(String[] args) {
        String chosen = System.getProperty("login", "api");
        for (String name : new String[] {"ui", chosen, "mock"}) {
            System.out.println(name + ": " + STRATEGIES.get(name).logIn("asha"));
        }
    }
}
