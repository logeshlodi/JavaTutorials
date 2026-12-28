package io.github.logeshlodi.javacore.lesson31_designpatterns;

/**
 * Lesson 31.2: Builder. Build an object step by step, with sensible defaults for what a test does not care about.
 *
 * <p>Test data is the classic use. A test about an expired card should say only "expired card"; the name, the
 * address and the rest come from defaults. {@code build()} checks the object once, so no test can create a
 * customer without an e-mail address.
 */
public class BuilderPatternExample {

    record Customer(String name, String email, String country, boolean premium, int age) {
    }

    static final class CustomerBuilder {
        private String name = "Test Customer";
        private String email = "customer@example.test";
        private String country = "IN";
        private boolean premium;
        private int age = 30;

        static CustomerBuilder aCustomer() {
            return new CustomerBuilder();
        }

        CustomerBuilder named(String value) {
            this.name = value;
            return this;
        }

        CustomerBuilder withEmail(String value) {
            this.email = value;
            return this;
        }

        CustomerBuilder from(String value) {
            this.country = value;
            return this;
        }

        CustomerBuilder premium() {
            this.premium = true;
            return this;
        }

        CustomerBuilder aged(int value) {
            this.age = value;
            return this;
        }

        Customer build() {
            if (email == null || !email.contains("@")) {
                throw new IllegalStateException("A customer needs an e-mail address, got " + email);
            }
            if (age < 18) {
                throw new IllegalStateException("A customer must be an adult, got age " + age);
            }
            return new Customer(name, email, country, premium, age);
        }
    }

    public static void main(String[] args) {
        System.out.println(CustomerBuilder.aCustomer().build());
        System.out.println(CustomerBuilder.aCustomer().named("Asha").from("SG").premium().build());
        try {
            CustomerBuilder.aCustomer().aged(16).build();
        } catch (IllegalStateException e) {
            System.out.println("refused: " + e.getMessage());
        }
    }
}
