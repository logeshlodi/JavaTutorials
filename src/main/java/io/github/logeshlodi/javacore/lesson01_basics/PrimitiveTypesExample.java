package io.github.logeshlodi.javacore.lesson01_basics;

/**
 * Lesson 1.3: the eight primitive types, literals and casting.
 *
 * <table>
 *   <caption>Primitive types</caption>
 *   <tr><th>Type</th><th>Size</th><th>Use</th></tr>
 *   <tr><td>byte</td><td>8 bits</td><td>raw bytes, -128..127</td></tr>
 *   <tr><td>short</td><td>16 bits</td><td>rarely used</td></tr>
 *   <tr><td>int</td><td>32 bits</td><td>the default whole number</td></tr>
 *   <tr><td>long</td><td>64 bits</td><td>big whole numbers, timestamps (literal ends with L)</td></tr>
 *   <tr><td>float</td><td>32 bits</td><td>decimals with less precision (literal ends with f)</td></tr>
 *   <tr><td>double</td><td>64 bits</td><td>the default decimal</td></tr>
 *   <tr><td>char</td><td>16 bits</td><td>one UTF-16 character</td></tr>
 *   <tr><td>boolean</td><td>-</td><td>true or false</td></tr>
 * </table>
 *
 * <p>Widening (int to long) is automatic. Narrowing (double to int) needs an explicit cast and can lose data.
 * Whole-number arithmetic silently wraps around on overflow, which is a classic bug; {@link Math#addExact} throws
 * instead. For money, use {@link java.math.BigDecimal}, never double.
 */
public class PrimitiveTypesExample {

    public static void main(String[] args) {
        byte smallNumber = 127;
        short mediumNumber = 32_000;   // underscores make long numbers readable
        int count = 2_147_483_647;     // Integer.MAX_VALUE
        long population = 1_428_000_000L;
        float price = 9.99f;
        double distance = 384_400.5;
        char grade = 'A';
        boolean isJavaFun = true;

        System.out.println("byte " + smallNumber + ", short " + mediumNumber + ", int " + count);
        System.out.println("long " + population + ", float " + price + ", double " + distance);
        System.out.println("char " + grade + ", boolean " + isJavaFun);
        System.out.println("int range: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);

        long widened = count;          // widening: automatic and safe
        int narrowed = (int) 9.87;     // narrowing: the cast drops the decimal part
        System.out.println("widened " + widened + ", narrowed " + narrowed);

        System.out.println("char arithmetic: 'A' + 1 = " + (char) (grade + 1));
        System.out.println("overflow: MAX_VALUE + 1 = " + (count + 1));
        try {
            Math.addExact(count, 1);
        } catch (ArithmeticException e) {
            System.out.println("Math.addExact refuses to overflow: " + e.getMessage());
        }
        System.out.println("0.1 + 0.2 = " + (0.1 + 0.2) + " (why money needs BigDecimal)");
    }
}
