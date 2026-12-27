package io.github.logeshlodi.javacore.lesson22_threads;

/**
 * Lesson 22.3: Runnable has one method, so a lambda can be the task.
 *
 * <p>{@code new Thread(() -> ...)} needs no extra class. Variables used inside the lambda must be effectively
 * final (never reassigned).
 */
public class ThreadLambdaExample {

    public static void main(String[] args) throws InterruptedException {
        String[] browsers = {"chrome", "firefox"};
        Thread[] runs = new Thread[browsers.length];
        for (int i = 0; i < browsers.length; i++) {
            String browser = browsers[i]; // effectively final copy for the lambda
            runs[i] = new Thread(() -> {
                for (int test = 1; test <= 3; test++) {
                    System.out.println(browser + " ran test " + test);
                    PauseUtils.briefly();
                }
            });
            runs[i].start();
        }
        for (Thread run : runs) {
            run.join();
        }
        System.out.println("both browsers done");
    }
}
