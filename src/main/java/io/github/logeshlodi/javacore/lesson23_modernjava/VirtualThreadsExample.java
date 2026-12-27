package io.github.logeshlodi.javacore.lesson23_modernjava;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Lesson 23.7: executors and virtual threads (Java 21+).
 *
 * <p>Creating {@code new Thread(...)} by hand (lesson 22) is fine for learning. Real code hands tasks to an
 * {@link ExecutorService} and gets {@link Future}s back. A platform thread is a heavy operating-system thread, so
 * pools keep only a few. A virtual thread is cheap: the JVM can run thousands, which suits work that mostly waits
 * (HTTP calls, database queries). Here 1,000 tasks that each wait 50 ms finish in well under a second.
 * An executor is {@link AutoCloseable} since Java 19: try-with-resources waits for every task.
 */
public class VirtualThreadsExample {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        long start = System.nanoTime();
        List<Future<Integer>> results = new ArrayList<>();
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 1; i <= 1_000; i++) {
                int taskNumber = i;
                results.add(executor.submit(() -> {
                    Thread.sleep(Duration.ofMillis(50)); // pretend to wait for a slow service
                    return taskNumber;
                }));
            }
        } // waits here until all tasks are done

        long sum = 0;
        for (Future<Integer> result : results) {
            sum += result.get();
        }
        long millis = Duration.ofNanos(System.nanoTime() - start).toMillis();
        System.out.println("1000 tasks done, sum " + sum);
        System.out.println("took about " + millis + " ms; one platform thread would need 50 seconds");

        Thread virtual = Thread.ofVirtual().name("lesson-virtual").start(
                () -> System.out.println("running in " + Thread.currentThread().getName()
                        + ", virtual: " + Thread.currentThread().isVirtual()));
        virtual.join();
    }
}
