package io.github.logeshlodi.javacore.lesson12_inheritance;

/**
 * Lesson 12.2: {@code super()} and the order constructors run in.
 *
 * <p>Every constructor starts by calling a superclass constructor. If you don't write {@code super(...)}, Java
 * inserts {@code super()} for you, so the superclass needs a no-argument constructor. The parent part of the
 * object is always built before the child part.
 */
public class SuperKeywordExample {

    static class Building {
        Building() {
            System.out.println("Building: foundation laid");
        }

        Building(int floors) {
            System.out.println("Building: foundation for " + floors + " floors");
        }
    }

    static class OfficeBlock extends Building {
        OfficeBlock() {
            // super() is added here automatically
            System.out.println("OfficeBlock: offices fitted");
        }

        OfficeBlock(int floors) {
            super(floors);
            System.out.println("OfficeBlock: " + floors + " floors of offices fitted");
        }
    }

    public static void main(String[] args) {
        new OfficeBlock();
        new OfficeBlock(12);
    }
}
