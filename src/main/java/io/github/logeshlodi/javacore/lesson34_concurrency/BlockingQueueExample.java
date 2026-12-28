package io.github.logeshlodi.javacore.lesson34_concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/**
 * Lesson 34.3: producer and consumer with a {@link BlockingQueue}.
 *
 * <p>{@code put} waits while the queue is full and {@code take} waits while it is empty, so lesson 22's
 * wait/notify code disappears. The small capacity slows a fast producer down instead of filling the memory.
 * A special last message, the "poison pill", tells the consumer to stop.
 */
public class BlockingQueueExample {

    private static final String STOP = "STOP";

    static List<String> sendAndReceive(List<String> orders, int capacity) throws InterruptedException {
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(capacity);
        List<String> received = new ArrayList<>();

        Thread consumer = Thread.ofPlatform().start(() -> {
            try {
                for (String order = queue.take(); !order.equals(STOP); order = queue.take()) {
                    received.add(order);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        for (String order : orders) {
            queue.put(order);
        }
        queue.put(STOP);
        consumer.join(); // after join, reading the consumer's list is safe
        return received;
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("received " + sendAndReceive(List.of("tea", "coffee", "cocoa"), 1));
    }
}
