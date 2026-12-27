package io.github.logeshlodi.javacore.lesson22_threads;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Lesson 22.7: thread-safe building blocks from {@code java.util.concurrent}.
 *
 * <p>{@link AtomicInteger} does read-add-write as one indivisible step without a lock, which is faster than
 * {@code synchronized} for a simple counter. {@link ConcurrentHashMap} is a map that many threads can update at
 * once; {@code merge} on it is atomic per key. Prefer these to building your own locking.
 */
public class ThreadSafetyExample {

    public static void main(String[] args) throws InterruptedException {
        AtomicInteger requests = new AtomicInteger();
        Map<String, Integer> hitsPerPage = new ConcurrentHashMap<>();

        Runnable visitor = () -> {
            for (int i = 0; i < 1_000; i++) {
                requests.incrementAndGet();
                hitsPerPage.merge(i % 2 == 0 ? "home" : "cart", 1, Integer::sum);
            }
        };
        Thread first = new Thread(visitor);
        Thread second = new Thread(visitor);
        first.start();
        second.start();
        first.join();
        second.join();

        System.out.println("requests " + requests.get());
        System.out.println("home " + hitsPerPage.get("home") + ", cart " + hitsPerPage.get("cart"));
    }
}
