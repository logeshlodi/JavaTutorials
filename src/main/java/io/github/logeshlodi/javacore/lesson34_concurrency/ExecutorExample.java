package io.github.logeshlodi.javacore.lesson34_concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Lesson 34.4: thread pools, {@link Future} and {@link CompletableFuture}.
 *
 * <p>A pool reuses a few threads for many tasks; this is what TestNG and JUnit do when they run tests in
 * parallel. {@code get()} waits for the answer. A task's exception stays hidden until {@code get()}, which
 * throws it inside an {@link ExecutionException}: ignore the future and you never see the failure.
 */
public class ExecutorExample {

    static List<Integer> squares(List<Integer> numbers) throws InterruptedException, ExecutionException {
        // try-with-resources (Java 19+) waits for the tasks and shuts the pool down.
        try (ExecutorService pool = Executors.newFixedThreadPool(3)) {
            List<Callable<Integer>> tasks = new ArrayList<>();
            for (int number : numbers) {
                tasks.add(() -> number * number);
            }
            List<Integer> results = new ArrayList<>();
            for (Future<Integer> future : pool.invokeAll(tasks)) {
                results.add(future.get()); // same order as the tasks, whichever finished first
            }
            return results;
        }
    }

    static String failureOf(Callable<?> task) throws InterruptedException {
        try (ExecutorService pool = Executors.newSingleThreadExecutor()) {
            pool.submit(task).get();
            return "none";
        } catch (ExecutionException e) {
            return e.getCause().getMessage();
        }
    }

    /** Two calls side by side, joined into one answer, with a fallback when either fails. */
    static CompletableFuture<String> summary(CompletableFuture<String> user, CompletableFuture<Integer> orders) {
        return user.thenCombine(orders, (name, count) -> name + " has " + count + " orders")
                .exceptionally(error -> "summary not available");
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        System.out.println("squares " + squares(List.of(1, 2, 3, 4)));
        System.out.println("hidden failure: " + failureOf(() -> {
            throw new IllegalStateException("payment service down");
        }));
        System.out.println(summary(CompletableFuture.supplyAsync(() -> "Asha"),
                CompletableFuture.supplyAsync(() -> 3)).join());
    }
}
