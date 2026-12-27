package io.github.logeshlodi.javacore.lesson16_oopdesign;

import java.util.ArrayList;
import java.util.List;

/**
 * Lesson 16.3: composition, a "has-a" where the parts live and die with the whole.
 *
 * <p>An order creates its own order lines and nobody else holds them; when the order is gone, so are its lines.
 * "Favour composition over inheritance" means: build behaviour by holding objects (an order has lines) rather than
 * by extending classes, because composed parts are easier to change and test.
 */
public class CompositionExample {

    static final class Order {
        private record Line(String item, int quantity, double unitPrice) {
            double total() {
                return quantity * unitPrice;
            }
        }

        private final List<Line> lines = new ArrayList<>();

        void add(String item, int quantity, double unitPrice) {
            lines.add(new Line(item, quantity, unitPrice)); // the order creates and owns its lines
        }

        double total() {
            return lines.stream().mapToDouble(Line::total).sum();
        }

        int lineCount() {
            return lines.size();
        }
    }

    public static void main(String[] args) {
        Order order = new Order();
        order.add("Keyboard", 1, 1500);
        order.add("Mouse", 2, 450);
        System.out.println(order.lineCount() + " lines, total " + order.total());
    }
}
