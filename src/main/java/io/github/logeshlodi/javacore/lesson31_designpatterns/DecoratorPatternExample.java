package io.github.logeshlodi.javacore.lesson31_designpatterns;

import java.util.ArrayList;
import java.util.List;

/**
 * Lesson 31.5: Decorator. Wrap an object to add behaviour, keeping the same interface.
 *
 * <p>An API client gets logging and retries without changing its code: {@code new Retrying(new Logging(client))}.
 * Each wrapper does one thing and can be added or left out per environment. Selenium's
 * {@code EventFiringDecorator} wraps a WebDriver the same way.
 */
public class DecoratorPatternExample {

    interface ApiClient {
        String get(String path);
    }

    /** Fails the first {@code failures} calls, like a service that is still starting up. */
    static class FlakyService implements ApiClient {
        private int failures;

        FlakyService(int failures) {
            this.failures = failures;
        }

        @Override
        public String get(String path) {
            if (failures-- > 0) {
                throw new IllegalStateException("503 Service Unavailable");
            }
            return "200 OK " + path;
        }
    }

    static class Logging implements ApiClient {
        private final ApiClient inner;
        final List<String> log = new ArrayList<>();

        Logging(ApiClient inner) {
            this.inner = inner;
        }

        @Override
        public String get(String path) {
            log.add("GET " + path);
            return inner.get(path);
        }
    }

    static class Retrying implements ApiClient {
        private final ApiClient inner;
        private final int attempts;

        Retrying(ApiClient inner, int attempts) {
            this.inner = inner;
            this.attempts = attempts;
        }

        @Override
        public String get(String path) {
            IllegalStateException last = null;
            for (int i = 1; i <= attempts; i++) {
                try {
                    return inner.get(path);
                } catch (IllegalStateException e) {
                    last = e;
                }
            }
            throw last;
        }
    }

    public static void main(String[] args) {
        Logging logging = new Logging(new FlakyService(2));
        ApiClient client = new Retrying(logging, 3);

        System.out.println(client.get("/orders/42"));
        System.out.println("calls logged: " + logging.log.size());
    }
}
