package io.github.logeshlodi.javacore.lesson16_oopdesign;

/**
 * Lesson 16.4: the Singleton pattern, exactly one instance of a class.
 *
 * <p>A private constructor stops {@code new}, and a static method hands out the one instance. The old version
 * created the instance lazily without any locking, so two threads could create two instances. Two thread-safe
 * ways are shown: an enum (the simplest and recommended way) and the holder-class idiom, which creates the
 * instance only when first used. Use singletons sparingly: they are global state, which makes tests harder; in
 * test frameworks, prefer one object per test (for example one WebDriver per thread).
 */
public class SingletonExample {

    /** Enum singleton: the JVM guarantees one instance, even with serialization or reflection. */
    enum AppConfig {
        INSTANCE;

        private final String environment = System.getProperty("env", "qa");

        String environment() {
            return environment;
        }
    }

    /** Holder idiom: Holder is loaded, and the instance created, only when instance() is first called. */
    static final class ReportRegistry {
        private int reports;

        private ReportRegistry() {
        }

        private static final class Holder {
            private static final ReportRegistry INSTANCE = new ReportRegistry();
        }

        static ReportRegistry instance() {
            return Holder.INSTANCE;
        }

        synchronized int register() {
            return ++reports;
        }
    }

    public static void main(String[] args) {
        System.out.println("environment: " + AppConfig.INSTANCE.environment());

        ReportRegistry x = ReportRegistry.instance();
        ReportRegistry y = ReportRegistry.instance();
        x.register();
        System.out.println("reports after one register via y: " + y.register());
        System.out.println("x and y are the same object: " + (x == y));
    }
}
