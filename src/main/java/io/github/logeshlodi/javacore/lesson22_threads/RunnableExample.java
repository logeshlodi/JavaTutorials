package io.github.logeshlodi.javacore.lesson22_threads;

/**
 * Lesson 22.2: implementing {@link Runnable} instead of extending Thread.
 *
 * <p>This is usually the better choice: your class stays free to extend something else, and the task (what to do)
 * is separate from the thread (how it runs), so the same Runnable can later go to an executor (lesson 23).
 */
public class RunnableExample {

    static class Upload implements Runnable {
        private final String file;

        Upload(String file) {
            this.file = file;
        }

        @Override
        public void run() {
            for (int part = 1; part <= 3; part++) {
                System.out.println(Thread.currentThread().getName() + " uploading " + file + " part " + part);
                PauseUtils.briefly();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread first = new Thread(new Upload("logs.zip"), "uploader-1");
        Thread second = new Thread(new Upload("screenshots.zip"), "uploader-2");
        first.start();
        second.start();
        first.join();
        second.join();
        System.out.println("uploads finished");
    }
}
