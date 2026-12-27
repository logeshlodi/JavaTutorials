package io.github.logeshlodi.javacore.lesson13_polymorphism;

import java.util.List;

/**
 * Lesson 13.3: dynamic method dispatch (run-time polymorphism).
 *
 * <p>The variable's type ({@code Notifier}) decides which methods you may call; the object's type decides which
 * version runs. So one loop can send every kind of notification without an if/else per type, and a new kind can
 * be added without touching the loop. Methods only on a subclass ({@code SmsNotifier.cost()}) are not reachable
 * through the superclass type without a cast.
 */
public class OverridingExample {

    static class Notifier {
        String send(String message) {
            return "log: " + message;
        }
    }

    static class EmailNotifier extends Notifier {
        @Override
        String send(String message) {
            return "email: " + message;
        }
    }

    static class SmsNotifier extends Notifier {
        @Override
        String send(String message) {
            return "sms: " + message;
        }

        double cost() {
            return 0.25;
        }
    }

    public static void main(String[] args) {
        List<Notifier> notifiers = List.of(new Notifier(), new EmailNotifier(), new SmsNotifier());
        for (Notifier notifier : notifiers) {
            System.out.println(notifier.send("build passed"));
        }

        Notifier notifier = new SmsNotifier();
        if (notifier instanceof SmsNotifier sms) {
            System.out.println("sms cost: " + sms.cost());
        }
    }
}
