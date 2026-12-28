package io.github.logeshlodi.javacore.lesson34_concurrency;

import java.util.concurrent.CountDownLatch;

/**
 * Lesson 34.2: deadlock, and the simplest cure.
 *
 * <p>Thread 1 holds A and wants B. Thread 2 holds B and wants A. Neither can move. It happens when two
 * threads take the same locks in a different order, so the cure is one fixed order for everybody: here, the
 * lower account id first. To find a real one, run {@code jstack <pid>}: it prints "Found one Java-level
 * deadlock" with both threads.
 */
public class DeadlockExample {

    static class Account {
        final int id;
        long balance;

        Account(int id, long balance) {
            this.id = id;
            this.balance = balance;
        }
    }

    /** Safe in both directions, because the lock order never depends on who pays whom. */
    static void transfer(Account from, Account to, long amount) {
        if (from.id == to.id) {
            throw new IllegalArgumentException("same account");
        }
        Account first = from.id < to.id ? from : to;
        Account second = first == from ? to : from;
        synchronized (first) {
            synchronized (second) {
                from.balance -= amount;
                to.balance += amount;
            }
        }
    }

    /** Two threads move money in opposite directions at the same time. */
    static void transferBothWays(Account a, Account b, int times) throws InterruptedException {
        CountDownLatch start = new CountDownLatch(1);
        Thread there = Thread.ofPlatform().start(() -> repeat(start, a, b, times));
        Thread back = Thread.ofPlatform().start(() -> repeat(start, b, a, times));
        start.countDown(); // both begin together, the worst case
        there.join();
        back.join();
    }

    private static void repeat(CountDownLatch start, Account from, Account to, int times) {
        try {
            start.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        for (int i = 0; i < times; i++) {
            transfer(from, to, 1);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Account a = new Account(1, 1_000);
        Account b = new Account(2, 1_000);
        transferBothWays(a, b, 10_000);
        System.out.println("no deadlock; balances " + a.balance + " and " + b.balance);
    }
}
