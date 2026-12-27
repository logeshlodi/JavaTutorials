package io.github.logeshlodi.javacore.lesson22_threads;

/**
 * Lesson 22.6: race conditions and {@code synchronized}.
 *
 * <p>{@code count++} is three steps: read, add one, write back. Two threads can read the same value and both write
 * the same result, so an update is lost. The unsafe counter usually ends below 20,000. A {@code synchronized}
 * method lets only one thread in at a time, so the safe counter always reaches 20,000.
 */
public class SynchronizedExample {

    static class Counter {
        private int unsafe;
        private int safe;

        void incrementUnsafe() {
            unsafe++;
        }

        synchronized void incrementSafe() {
            safe++;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Runnable task = () -> {
            for (int i = 0; i < 10_000; i++) {
                counter.incrementUnsafe();
                counter.incrementSafe();
            }
        };
        Thread firstThread = new Thread(task);
        Thread secondThread = new Thread(task);
        firstThread.start();
        secondThread.start();
        firstThread.join();
        secondThread.join();
        System.out.println("safe count " + counter.safe);
        System.out.println("unsafe count " + counter.unsafe + (counter.unsafe < 20_000 ? " (updates were lost)" : ""));
    }
}
