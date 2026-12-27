package io.github.logeshlodi.javacore.lesson22_threads;

/**
 * Small helper for the thread lessons.
 *
 * <p>The old examples wrote {@code try { Thread.sleep(1000); } catch (Exception e) {}} everywhere. Swallowing
 * {@link InterruptedException} hides the request to stop the thread; the right move is to restore the interrupt
 * flag so the caller can see it. The pause is 200 ms instead of a full second so the lessons (and their tests)
 * finish quickly; the interleaving of the threads looks the same.
 */
final class PauseUtils {

    static final long MILLIS = 200;

    private PauseUtils() {
    }

    static void briefly() {
        try {
            Thread.sleep(MILLIS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
