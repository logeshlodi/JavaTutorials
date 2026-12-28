package io.github.logeshlodi.javacore.lesson16_oopdesign;

/**
 * Lesson 16.4a: the classic Singleton, the version most interviews ask for first.
 *
 * <p>Restored from the old version of this repo, written again in this repo's own words. Three steps make a
 * class a singleton:
 * <ol>
 *   <li>a {@code private static} field that holds the one instance,</li>
 *   <li>a {@code private} constructor, so no other class can call {@code new},</li>
 *   <li>a {@code public static getInstance()} that creates the instance the first time it is asked for
 *       ("lazy" creation) and returns the same one every time after that.</li>
 * </ol>
 * Three calls to {@code getInstance()} give three variables, but one object: the hash codes are equal and
 * {@code ==} is true.
 *
 * <p>This simple version is fine with one thread. Two threads could both see {@code instance == null} at the
 * same moment and create two objects; {@link SingletonExample} shows the thread-safe ways (an enum and the
 * holder idiom).
 */
public class SingletonClassicExample {

    /** The class that may have only one object. */
    static final class DatabaseConnection {

        private static DatabaseConnection instance; // 1. holds the one instance

        private final String message;

        private DatabaseConnection() { // 2. private: no "new DatabaseConnection()" outside this class
            message = "I am the only DatabaseConnection object";
        }

        static DatabaseConnection getInstance() { // 3. the only way to get the object
            if (instance == null) {
                instance = new DatabaseConnection(); // created the first time only
            }
            return instance;
        }

        String message() {
            return message;
        }
    }

    public static void main(String[] args) {
        DatabaseConnection first = DatabaseConnection.getInstance();
        DatabaseConnection second = DatabaseConnection.getInstance();
        DatabaseConnection third = DatabaseConnection.getInstance();

        System.out.println(first.message());
        System.out.println("hash code of first:  " + first.hashCode());
        System.out.println("hash code of second: " + second.hashCode());
        System.out.println("hash code of third:  " + third.hashCode());

        if (first == second && second == third) {
            System.out.println("all three variables point to the same object");
        } else {
            System.out.println("the variables point to different objects");
        }
    }
}
