package io.github.logeshlodi.javacore.lesson31_designpatterns;

import java.util.List;
import java.util.Map;

/**
 * Lesson 31.7: Adapter. Make an existing class fit the interface the rest of the code expects.
 *
 * <p>A dashboard reads results through {@code ResultSource}. The old suite only writes a map of test names to
 * "P"/"F" strings and cannot be changed. An adapter translates, so the dashboard and the old suite both stay
 * as they are. Moving from one reporting tool to another is often done with an adapter in between.
 */
public class AdapterPatternExample {

    record Result(String test, boolean passed) {
    }

    /** What the new dashboard understands. */
    interface ResultSource {
        List<Result> results();
    }

    /** The old suite's output, which nobody wants to touch. */
    static class LegacySuite {
        Map<String, String> statusByTest() {
            return Map.of("TC001_Login", "P", "TC002_Search", "F");
        }
    }

    static class LegacySuiteAdapter implements ResultSource {
        private final LegacySuite legacy;

        LegacySuiteAdapter(LegacySuite legacy) {
            this.legacy = legacy;
        }

        @Override
        public List<Result> results() {
            return legacy.statusByTest().entrySet().stream()
                    .map(e -> new Result(e.getKey(), "P".equals(e.getValue())))
                    .sorted(java.util.Comparator.comparing(Result::test))
                    .toList();
        }
    }

    static String dashboard(ResultSource source) {
        long passed = source.results().stream().filter(Result::passed).count();
        return passed + " of " + source.results().size() + " passed " + source.results();
    }

    public static void main(String[] args) {
        System.out.println(dashboard(new LegacySuiteAdapter(new LegacySuite())));
    }
}
