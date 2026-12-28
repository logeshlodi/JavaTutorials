package io.github.logeshlodi.javacore.lesson30_solid;

import java.util.List;

/**
 * Lesson 30.2: the Open/Closed Principle. Open for extension, closed for modification.
 *
 * <p>A checkout with an {@code if/else} per discount must be edited, and retested, for every new campaign. With a
 * {@code DiscountRule} interface, a new campaign is a new class; {@code Checkout} does not change. This is also
 * why test frameworks take listeners and plugins instead of growing one huge class.
 */
public class OpenClosedExample {

    interface DiscountRule {
        /** The discount, in rupees, this rule gives on the amount; 0 when it does not apply. */
        double discount(double amount);
    }

    static class FestivalDiscount implements DiscountRule {
        @Override
        public double discount(double amount) {
            return amount * 0.10;
        }
    }

    static class BulkOrderDiscount implements DiscountRule {
        @Override
        public double discount(double amount) {
            return amount >= 5000 ? 250 : 0;
        }
    }

    /** Never changes when a campaign is added: it only knows the interface. */
    static class Checkout {
        private final List<DiscountRule> rules;

        Checkout(List<DiscountRule> rules) {
            this.rules = rules;
        }

        double total(double amount) {
            double discount = rules.stream().mapToDouble(rule -> rule.discount(amount)).sum();
            return Math.max(0, amount - discount);
        }
    }

    public static void main(String[] args) {
        Checkout normalDay = new Checkout(List.of());
        Checkout festival = new Checkout(List.of(new FestivalDiscount(), new BulkOrderDiscount()));
        // A new rule is a lambda or a class; Checkout stays as it is.
        Checkout firstOrder = new Checkout(List.of(amount -> 100));

        System.out.println("normal day: " + normalDay.total(6000));
        System.out.println("festival: " + festival.total(6000));
        System.out.println("first order: " + firstOrder.total(6000));
    }
}
