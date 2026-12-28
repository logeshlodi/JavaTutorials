package io.github.logeshlodi.javacore.lesson30_solid;

/**
 * Lesson 30.3: the Liskov Substitution Principle. A subclass must work wherever its parent is expected.
 *
 * <p>The classic trap: a {@code Square} that extends {@code Rectangle}. Code written for rectangles sets the
 * width, then the height, and expects width times height. The square changes both sides each time, so the
 * answer is wrong: the subclass broke a promise of the parent. Tests that run the parent's tests against every
 * subclass find exactly this. The fix is a common {@code Shape} interface instead of the inheritance.
 */
public class LiskovSubstitutionExample {

    static class Rectangle {
        protected int width;
        protected int height;

        void setWidth(int width) {
            this.width = width;
        }

        void setHeight(int height) {
            this.height = height;
        }

        int area() {
            return width * height;
        }
    }

    /** Breaks LSP: setting one side silently changes the other. */
    static class Square extends Rectangle {
        @Override
        void setWidth(int width) {
            this.width = width;
            this.height = width;
        }

        @Override
        void setHeight(int height) {
            this.width = height;
            this.height = height;
        }
    }

    /** What every caller relied on, written as a check. */
    static boolean resizeKeepsPromise(Rectangle shape) {
        shape.setWidth(5);
        shape.setHeight(4);
        return shape.area() == 20;
    }

    sealed interface Shape permits Box, EqualBox {
        int area();
    }

    record Box(int width, int height) implements Shape {
        public int area() {
            return width * height;
        }
    }

    record EqualBox(int side) implements Shape {
        public int area() {
            return side * side;
        }
    }

    public static void main(String[] args) {
        System.out.println("Rectangle keeps the promise: " + resizeKeepsPromise(new Rectangle()));
        System.out.println("Square keeps the promise: " + resizeKeepsPromise(new Square()));

        for (Shape shape : new Shape[] {new Box(5, 4), new EqualBox(4)}) {
            System.out.println(shape + " area " + shape.area());
        }
    }
}
