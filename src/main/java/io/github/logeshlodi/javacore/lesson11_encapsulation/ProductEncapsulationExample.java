package io.github.logeshlodi.javacore.lesson11_encapsulation;

/**
 * Lesson 11.1: encapsulation, keeping data private and changing it only through methods.
 *
 * <p>If {@code stock} were public, any code could set it to -50. With a private field and methods, the class
 * enforces its own rules in one place, and can change how it stores the data later without breaking callers.
 * Getters and setters are not the goal; meaningful methods like {@code sell} are better than a bare
 * {@code setStock}.
 */
public class ProductEncapsulationExample {

    static class Product {
        private final String name;
        private int stock;

        Product(String name, int stock) {
            this.name = name;
            setStock(stock);
        }

        String getName() {
            return name;
        }

        int getStock() {
            return stock;
        }

        void setStock(int stock) {
            if (stock < 0) {
                throw new IllegalArgumentException("stock cannot be negative");
            }
            this.stock = stock;
        }

        boolean sell(int quantity) {
            if (quantity <= 0 || quantity > stock) {
                return false;
            }
            stock -= quantity;
            return true;
        }
    }

    public static void main(String[] args) {
        Product keyboard = new Product("Keyboard", 10);
        System.out.println("sell 3: " + keyboard.sell(3) + ", left " + keyboard.getStock());
        System.out.println("sell 20: " + keyboard.sell(20) + ", left " + keyboard.getStock());
        try {
            keyboard.setStock(-5);
        } catch (IllegalArgumentException e) {
            System.out.println(keyboard.getName() + ": " + e.getMessage());
        }
        // keyboard.stock = -50; // does not compile: the field is private
    }
}
