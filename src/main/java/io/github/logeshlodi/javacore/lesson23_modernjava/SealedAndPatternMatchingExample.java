package io.github.logeshlodi.javacore.lesson23_modernjava;

/**
 * Lesson 23.2: sealed types and pattern matching (Java 17 to 21).
 *
 * <ul>
 *   <li>{@code sealed interface Shape permits Circle, Square, Rectangle} lists every allowed subtype, so the
 *       compiler knows the full set.</li>
 *   <li>{@code if (obj instanceof String s)} tests and casts in one step.</li>
 *   <li>A switch can match on type and take records apart ({@code case Rectangle(var w, var h)}). Because the
 *       interface is sealed, no {@code default} is needed: adding a new shape makes the switch fail to compile
 *       until it is handled, instead of failing at run time.</li>
 *   <li>{@code when} adds a condition to a case; {@code _} (Java 22+) marks a part you don't need.</li>
 * </ul>
 */
public class SealedAndPatternMatchingExample {

    sealed interface Shape permits Circle, Square, Rectangle {
    }

    record Circle(double radius) implements Shape {
    }

    record Square(double side) implements Shape {
    }

    record Rectangle(double width, double height) implements Shape {
    }

    static double area(Shape shape) {
        return switch (shape) {
            case Circle c -> Math.PI * c.radius() * c.radius();
            case Square s -> s.side() * s.side();
            case Rectangle(var width, var height) -> width * height;
        };
    }

    static String describe(Shape shape) {
        return switch (shape) {
            case Square s when s.side() > 10 -> "a big square";
            case Square _ -> "a small square";
            case Circle _ -> "a circle";
            case Rectangle(double w, double h) when w == h -> "a rectangle that is really a square";
            case Rectangle _ -> "a rectangle";
        };
    }

    static String classify(Object value) {
        if (value instanceof String text && !text.isBlank()) {
            return "text of length " + text.length();
        }
        return switch (value) {
            case null -> "nothing";
            case Integer i when i < 0 -> "a negative number";
            case Integer i -> "the number " + i;
            case String _ -> "blank text";
            default -> "something else: " + value.getClass().getSimpleName();
        };
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(1), new Square(12), new Square(2), new Rectangle(3, 4), new Rectangle(5, 5)};
        for (Shape shape : shapes) {
            System.out.printf("%s: %s, area %.2f%n", shape, describe(shape), area(shape));
        }
        for (Object value : new Object[] {"Java", -3, 7, " ", null, 2.5}) {
            System.out.println(classify(value));
        }
    }
}
