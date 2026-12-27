package io.github.logeshlodi.javacore.lesson01_basics;

/**
 * Lesson 1.5: comparing values and combining conditions.
 *
 * <p>Relational operators ({@code == != > < >= <=}) give a boolean. Logical operators combine booleans:
 * {@code &&} (and), {@code ||} (or), {@code !} (not). {@code &&} and {@code ||} short-circuit: the right side is
 * skipped when the left side already decides the answer, which is why {@code name != null && name.isEmpty()}
 * never throws a NullPointerException.
 *
 * <p>Compare objects such as Strings with {@code equals}, not {@code ==} (see lesson 10).
 */
public class RelationalAndLogicalOperatorsExample {

    public static void main(String[] args) {
        int age = 21;
        boolean hasTicket = true;

        System.out.println("age >= 18: " + (age >= 18));
        System.out.println("age == 21: " + (age == 21));
        System.out.println("age != 30: " + (age != 30));

        boolean canEnter = age >= 18 && hasTicket;
        boolean getsDiscount = age < 12 || age > 60;
        System.out.println("can enter: " + canEnter + ", gets discount: " + getsDiscount + ", !hasTicket: "
                + !hasTicket);

        String name = null;
        boolean blank = name == null || name.isBlank(); // isBlank() is never called, so no exception
        System.out.println("name is missing or blank: " + blank);

        int flags = 0b0110;
        System.out.println("bitwise: 0110 & 0011 = " + Integer.toBinaryString(flags & 0b0011)
                + ", 0110 | 0001 = " + Integer.toBinaryString(flags | 0b0001));
    }
}
