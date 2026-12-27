package io.github.logeshlodi.javacore.lesson16_oopdesign;

import java.lang.ref.Cleaner;

/**
 * Lesson 16: when does an object become garbage?
 *
 * <p>An object can be collected once nothing refers to it any more: for example after its reference is set to
 * {@code null}, or after the reference is pointed at another object.
 *
 * <p>The old version printed a message from {@code finalize()}. Finalization is deprecated for removal since
 * Java 18 because it is slow and may never run. {@link Cleaner} is its replacement: it runs an action after the
 * object becomes unreachable. Like finalize, it is not guaranteed to run before the program ends, and
 * {@code System.gc()} is only a request, so the "cleaned" lines may or may not appear.
 */
public class GarbageCollectionExample {

    private static final Cleaner CLEANER = Cleaner.create();

    private final String name;

    GarbageCollectionExample(String name) {
        this.name = name;
        // The action must not refer to "this", otherwise the object would never become unreachable.
        String label = name;
        CLEANER.register(this, () -> System.out.println("Cleaned up " + label));
    }

    public static void main(String[] args) throws InterruptedException {
        GarbageCollectionExample obj = new GarbageCollectionExample("first");
        System.out.println("Created " + obj.name);
        obj = null; // "first" is now unreachable

        GarbageCollectionExample a = new GarbageCollectionExample("second");
        GarbageCollectionExample b = new GarbageCollectionExample("third");
        b = a; // "third" is now unreachable; a and b both point to "second"
        System.out.println("a and b point to the same object: " + (a == b));

        System.gc(); // a request, not a command
        Thread.sleep(100);
        System.out.println("Done. The JVM decides if and when unreachable objects are collected.");
    }
}
