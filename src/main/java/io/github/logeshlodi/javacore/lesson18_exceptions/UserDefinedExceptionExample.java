package io.github.logeshlodi.javacore.lesson18_exceptions;

/**
 * Lesson 18.5: your own exception type.
 *
 * <p>Extend {@link Exception} for a checked exception (callers must handle it) or {@link RuntimeException} for an
 * unchecked one. Give it a name that says what went wrong, and pass the message (and the cause, if there is one)
 * to {@code super}.
 */
public class UserDefinedExceptionExample {

    /** Thrown when a calculation gives a result the program cannot use. */
    static class InvalidResultException extends Exception {
        private static final long serialVersionUID = 1L;

        InvalidResultException(String message) {
            super(message);
        }
    }

    static int divide(int dividend, int divisor) throws InvalidResultException {
        int result = dividend / divisor;
        if (result == 0) {
            throw new InvalidResultException(dividend + " / " + divisor + " rounds down to 0");
        }
        return result;
    }

    public static void main(String[] args) {
        try {
            System.out.println(divide(18, 9));
            System.out.println(divide(8, 9));
        } catch (InvalidResultException e) {
            System.out.println("Error " + e.getMessage());
        }
    }
}
