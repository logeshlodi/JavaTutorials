package io.github.logeshlodi.javacore.lesson21_collections;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Lesson 21.8: {@link PriorityQueue}, a queue that always hands out the smallest (or highest-priority) item next.
 *
 * <p>{@code offer} adds, {@code peek} looks at the head, {@code poll} removes it. It is a heap, so adding and
 * removing are O(log n). Printing the queue does not show sorted order; only polling does. Pass a
 * {@link Comparator} to change the order, for example to process the most severe bug first.
 */
public class PriorityQueueExample {

    record Job(String name, int priority) {
    }

    public static void main(String[] args) {
        Queue<Integer> numbers = new PriorityQueue<>();
        numbers.offer(40);
        numbers.offer(10);
        numbers.offer(30);
        numbers.offer(20);
        System.out.println("head: " + numbers.peek());
        StringBuilder order = new StringBuilder();
        while (!numbers.isEmpty()) {
            order.append(numbers.poll()).append(' ');
        }
        System.out.println("polled in order: " + order.toString().trim());

        Queue<Job> jobs = new PriorityQueue<>(Comparator.comparingInt(Job::priority).reversed());
        jobs.offer(new Job("send report", 1));
        jobs.offer(new Job("fix production bug", 10));
        jobs.offer(new Job("update docs", 3));
        while (!jobs.isEmpty()) {
            System.out.println("next job: " + jobs.poll().name());
        }
    }
}
