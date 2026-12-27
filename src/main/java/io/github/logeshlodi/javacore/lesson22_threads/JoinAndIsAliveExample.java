package io.github.logeshlodi.javacore.lesson22_threads;

/**
 * Lesson 22.4: {@code join()} waits for a thread, {@code isAlive()} tells you if it is still running.
 *
 * <p>Without {@code join}, main carries on and may print its summary before the workers finish.
 */
public class JoinAndIsAliveExample {

    public static void main(String[] args) throws InterruptedException {
        Thread backup = new Thread(() -> {
            for (int step = 1; step <= 3; step++) {
                System.out.println("backup step " + step);
                PauseUtils.briefly();
            }
        });
        backup.start();
        System.out.println("backup alive after start: " + backup.isAlive());
        backup.join();
        System.out.println("backup alive after join: " + backup.isAlive());
        System.out.println("main continues only now");
    }
}
