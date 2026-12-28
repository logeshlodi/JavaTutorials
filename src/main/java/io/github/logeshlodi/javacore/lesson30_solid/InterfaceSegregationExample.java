package io.github.logeshlodi.javacore.lesson30_solid;

/**
 * Lesson 30.4: the Interface Segregation Principle. No class should be forced to depend on methods it does not use.
 *
 * <p>One fat {@code PageElement} interface with click, type and select makes a read-only label implement
 * {@code type()} by throwing an exception. Small interfaces ({@code Clickable}, {@code Typeable},
 * {@code Readable}) let each element offer only what it can really do, and the compiler stops a test from typing
 * into a label.
 */
public class InterfaceSegregationExample {

    /** Too big: every element must pretend it can do everything. */
    interface FatPageElement {
        void click();

        void type(String text);

        String text();
    }

    static class FatLabel implements FatPageElement {
        @Override
        public void click() {
            throw new UnsupportedOperationException("a label cannot be clicked");
        }

        @Override
        public void type(String text) {
            throw new UnsupportedOperationException("a label cannot be typed into");
        }

        @Override
        public String text() {
            return "Total: 450";
        }
    }

    interface Clickable {
        String click();
    }

    interface Typeable {
        String type(String text);
    }

    interface Readable {
        String text();
    }

    record Label(String text) implements Readable {
    }

    record TextBox(String name) implements Typeable, Readable {
        public String type(String value) {
            return "typed '" + value + "' into " + name;
        }

        public String text() {
            return name + " box";
        }
    }

    record Button(String name) implements Clickable, Readable {
        public String click() {
            return "clicked " + name;
        }

        public String text() {
            return name;
        }
    }

    public static void main(String[] args) {
        try {
            new FatLabel().type("x");
        } catch (UnsupportedOperationException e) {
            System.out.println("fat interface fails at run time: " + e.getMessage());
        }

        System.out.println(new TextBox("Search").type("laptop"));
        System.out.println(new Button("Go").click());
        System.out.println("label reads: " + new Label("Total: 450").text());
        // new Label("x").type("y") does not compile: the mistake is caught before the test runs.
    }
}
