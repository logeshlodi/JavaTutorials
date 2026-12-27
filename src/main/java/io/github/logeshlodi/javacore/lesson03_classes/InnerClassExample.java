package io.github.logeshlodi.javacore.lesson03_classes;

/**
 * Lesson 3.2: classes inside classes.
 *
 * <ul>
 *   <li>A static nested class is just a class grouped inside another; it needs no outer object
 *       ({@code new Library.Book(...)}). Prefer it unless you need the outer object.</li>
 *   <li>An inner (non-static) class belongs to one outer object and can read its fields; you create it with
 *       {@code outer.new Inner()} or from inside the outer class.</li>
 *   <li>A local class lives inside a method; an anonymous class (lesson 3.3) is a local class without a name.</li>
 * </ul>
 * The compiler writes nested classes to files named like {@code Library$Book.class}.
 */
public class InnerClassExample {

    static class Library {
        private final String name;
        private int loans;

        Library(String name) {
            this.name = name;
        }

        /** Static nested: does not need a Library object. */
        static class Book {
            final String title;

            Book(String title) {
                this.title = title;
            }
        }

        /** Inner: each Desk belongs to one Library and can update its loan count. */
        class Desk {
            void lend(Book book) {
                loans++;
                System.out.println(name + " lent '" + book.title + "', loans so far: " + loans);
            }
        }
    }

    public static void main(String[] args) {
        Library.Book book = new Library.Book("Clean Code");
        Library city = new Library("City Library");
        Library.Desk desk = city.new Desk();
        desk.lend(book);
        desk.lend(new Library.Book("Effective Java"));

        class Stamp { // a local class, only visible in this method
            String mark(String title) {
                return "[" + title + "]";
            }
        }
        System.out.println("stamped: " + new Stamp().mark(book.title));
    }
}
