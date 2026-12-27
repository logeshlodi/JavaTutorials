package io.github.logeshlodi.javacore.lesson22_threads;

/**
 * Lesson 22.8: {@code wait()} and {@code notifyAll()}, one thread waiting for another.
 *
 * <p>A withdrawal that finds too little money waits; a deposit wakes it up. Rules: call wait/notify only while
 * holding the object's lock (inside {@code synchronized}), and always wait in a {@code while} loop, because a
 * thread can wake up without the condition being true. The old zip version ({@code BankWithdrawExample}) used
 * {@code if}, swallowed the InterruptedException and used float for money. Modern code would use
 * {@code java.util.concurrent} (a Lock with a Condition, or a BlockingQueue) instead.
 */
public class WaitNotifyExample {

    static class Account {
        private long balancePaise = 5_000_00;

        synchronized void withdraw(long amountPaise) throws InterruptedException {
            System.out.println("withdraw " + amountPaise / 100 + " requested");
            while (balancePaise < amountPaise) {
                System.out.println("not enough money, waiting for a deposit");
                wait();
            }
            balancePaise -= amountPaise;
            System.out.println("withdraw done, balance " + balancePaise / 100);
        }

        synchronized void deposit(long amountPaise) {
            balancePaise += amountPaise;
            System.out.println("deposit " + amountPaise / 100 + " done, balance " + balancePaise / 100);
            notifyAll();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Account account = new Account();
        Thread customer = new Thread(() -> {
            try {
                account.withdraw(8_000_00);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        customer.start();
        PauseUtils.briefly(); // let the withdrawal start waiting first
        account.deposit(4_000_00);
        customer.join();
    }
}
