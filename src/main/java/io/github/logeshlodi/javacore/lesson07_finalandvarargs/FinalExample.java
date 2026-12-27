package io.github.logeshlodi.javacore.lesson07_finalandvarargs;

/**
 * Lesson 7.1: three uses of {@code final}.
 *
 * <ul>
 *   <li>A final variable is assigned once. A final field must be set by the end of the constructor.</li>
 *   <li>A final method cannot be overridden: subclasses keep its behaviour.</li>
 *   <li>A final class cannot be extended at all ({@code String} is final).</li>
 * </ul>
 * Final on a reference stops reassignment, not changes inside the object: a final list can still grow.
 */
public class FinalExample {

    static class Payment {
        final double amount;

        Payment(double amount) {
            this.amount = amount;
        }

        /** Final: every kind of payment must round the same way. */
        final long amountInPaise() {
            return Math.round(amount * 100);
        }

        String describe() {
            return "payment of " + amount;
        }
    }

    static final class CardPayment extends Payment {
        CardPayment(double amount) {
            super(amount);
        }

        @Override
        String describe() {
            return "card " + super.describe();
        }

        // long amountInPaise() { ... } // does not compile: the method is final
    }

    // static class PremiumCard extends CardPayment {} // does not compile: CardPayment is final

    public static void main(String[] args) {
        final int maxRetries = 3;
        // maxRetries = 4; // does not compile

        Payment payment = new CardPayment(499.995);
        System.out.println(payment.describe() + " = " + payment.amountInPaise() + " paise, retries " + maxRetries);

        final java.util.List<String> log = new java.util.ArrayList<>();
        log.add("final reference, but the list itself can still change");
        System.out.println(log.getFirst());
    }
}
