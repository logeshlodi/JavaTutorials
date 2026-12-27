package io.github.logeshlodi.javacore.lesson22_threads;

/**
 * Lesson 22.1: running code at the same time by extending {@link Thread}.
 *
 * <p>Put the work in {@code run()} and call {@code start()}: {@code start} creates a new thread that calls
 * {@code run}. Calling {@code run()} yourself just runs it on the current thread, one after the other. The two
 * downloads below take turns, and the exact order can change between runs.
 */
public class ThreadClassExample {

    static class Download extends Thread {
        private final String file;

        Download(String file) {
            this.file = file;
        }

        @Override
        public void run() {
            for (int percent = 25; percent <= 100; percent += 25) {
                System.out.println(file + " " + percent + "%");
                PauseUtils.briefly();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Download report = new Download("report.pdf");
        Download video = new Download("demo.mp4");
        report.start();
        video.start();
        report.join(); // wait for both before printing the last line (lesson 22.4)
        video.join();
        System.out.println("all downloads finished");
    }
}
