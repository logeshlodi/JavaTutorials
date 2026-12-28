package io.github.logeshlodi.javacore.lesson32_lowleveldesign;

import java.util.HashMap;
import java.util.Map;

/**
 * Lesson 32.2: design a vending machine, with the State pattern.
 *
 * <p>The machine behaves differently when idle, when money is in and when a product is sold out. Instead of
 * {@code if (state == ...)} in every method, each state is a class with the same methods; the machine forwards
 * each call to its current state, and a state moves it to the next one. A tester draws the same states as a
 * diagram and tests every arrow: insert in idle, select without money, select a sold-out item, cancel and refund.
 */
public class VendingMachineExample {

    interface State {
        String insert(Machine machine, int rupees);

        String select(Machine machine, String product);

        String cancel(Machine machine);
    }

    static final class Machine {
        final Map<String, Integer> prices = new HashMap<>();
        final Map<String, Integer> stock = new HashMap<>();
        State state = new Idle();
        int balance;

        Machine add(String product, int price, int count) {
            prices.put(product, price);
            stock.put(product, count);
            return this;
        }

        String insert(int rupees) {
            return state.insert(this, rupees);
        }

        String select(String product) {
            return state.select(this, product);
        }

        String cancel() {
            return state.cancel(this);
        }
    }

    static final class Idle implements State {
        public String insert(Machine machine, int rupees) {
            machine.balance = rupees;
            machine.state = new HasMoney();
            return "balance " + machine.balance;
        }

        public String select(Machine machine, String product) {
            return "insert money first";
        }

        public String cancel(Machine machine) {
            return "nothing to refund";
        }
    }

    static final class HasMoney implements State {
        public String insert(Machine machine, int rupees) {
            machine.balance += rupees;
            return "balance " + machine.balance;
        }

        public String select(Machine machine, String product) {
            Integer price = machine.prices.get(product);
            if (price == null) {
                return "unknown product " + product;
            }
            if (machine.stock.get(product) == 0) {
                return product + " is sold out";
            }
            if (machine.balance < price) {
                return "need " + (price - machine.balance) + " more";
            }
            machine.stock.merge(product, -1, Integer::sum);
            int change = machine.balance - price;
            machine.balance = 0;
            machine.state = new Idle();
            return "here is your " + product + ", change " + change;
        }

        public String cancel(Machine machine) {
            int refund = machine.balance;
            machine.balance = 0;
            machine.state = new Idle();
            return "refunded " + refund;
        }
    }

    public static void main(String[] args) {
        Machine machine = new Machine().add("coffee", 30, 1).add("tea", 20, 5);
        System.out.println(machine.select("tea"));
        System.out.println(machine.insert(20));
        System.out.println(machine.select("coffee"));
        System.out.println(machine.insert(20));
        System.out.println(machine.select("coffee"));
        System.out.println(machine.insert(50));
        System.out.println(machine.select("coffee"));
        System.out.println(machine.cancel());
    }
}
