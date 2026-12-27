package io.github.logeshlodi.javacore.lesson22_threads;

/**
 * Lesson 22.5: thread names and priorities.
 *
 * <p>A priority from 1 ({@code MIN_PRIORITY}) to 10 ({@code MAX_PRIORITY}) is only a hint to the scheduler; most
 * operating systems ignore it, so never rely on it for correctness. Naming threads, on the other hand, really
 * helps when reading logs and thread dumps.
 */
public class ThreadPriorityExample {

    public static void main(String[] args) throws InterruptedException {
        Runnable work = () -> {
            Thread me = Thread.currentThread();
            for (int i = 1; i <= 2; i++) {
                System.out.println(me.getName() + " (priority " + me.getPriority() + ") round " + i);
                PauseUtils.briefly();
            }
        };
        Thread cleanup = new Thread(work, "cleanup");
        Thread checkout = new Thread(work, "checkout");
        cleanup.setPriority(Thread.MIN_PRIORITY);
        checkout.setPriority(Thread.MAX_PRIORITY);
        System.out.println(cleanup.getName() + " " + cleanup.getPriority() + ", "
                + checkout.getName() + " " + checkout.getPriority());
        cleanup.start();
        checkout.start();
        cleanup.join();
        checkout.join();
        System.out.println("main thread priority: " + Thread.currentThread().getPriority());
    }
}
