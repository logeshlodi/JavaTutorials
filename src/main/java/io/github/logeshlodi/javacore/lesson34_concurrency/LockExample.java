package io.github.logeshlodi.javacore.lesson34_concurrency;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Lesson 34.1: {@link ReentrantLock}, a lock you can give up on.
 *
 * <p>{@code synchronized} waits for ever. {@code tryLock} waits for a time you choose and then tells you it
 * failed. The price: you must unlock yourself, always in {@code finally}, or one exception blocks everyone.
 */
public class LockExample {

    static class Account {
        private final ReentrantLock lock = new ReentrantLock();
        private long balance;

        Account(long balance) {
            this.balance = balance;
        }

        /** Returns false when the account stays busy for longer than the limit. */
        boolean deposit(long amount, long waitMillis) throws InterruptedException {
            if (!lock.tryLock(waitMillis, TimeUnit.MILLISECONDS)) {
                return false;
            }
            try {
                balance += amount;
                return true;
            } finally {
                lock.unlock();
            }
        }

        long balance() {
            lock.lock();
            try {
                return balance;
            } finally {
                lock.unlock();
            }
        }

        ReentrantLock lock() {
            return lock;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Account account = new Account(100);
        System.out.println("free account, deposit worked: " + account.deposit(50, 100));

        account.lock().lock(); // this thread keeps the account busy
        try {
            Thread other = Thread.ofPlatform().start(() -> {
                try {
                    System.out.println("busy account, deposit worked: " + account.deposit(50, 50));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            other.join();
        } finally {
            account.lock().unlock();
        }
        System.out.println("balance: " + account.balance());
    }
}
