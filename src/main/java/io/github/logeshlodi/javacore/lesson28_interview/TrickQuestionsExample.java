package io.github.logeshlodi.javacore.lesson28_interview;

/**
 * Lesson 28.2: short Java questions that look simple and catch people out.
 *
 * <p>Each line prints the answer with the reason. These came from the old zip
 * ({@code UnicodeEscapeInCommentExample}, {@code LabelledBreakExample},
 * {@code GenerateNumbersUpTo100WithoutLoopExample}) and common interview lists.
 */
public class TrickQuestionsExample {

    static int countUpTo(int n) { // "print 1 to n without a loop": recursion
        if (n == 0) {
            return 0;
        }
        return countUpTo(n - 1) + 1;
    }

    @SuppressWarnings("finally")
    static int returnFromFinally() {
        try {
            return 1;
        } finally {
            return 2; // finally runs after the try's return and replaces it: never do this
        }
    }

    public static void main(String[] args) {
        String literal = "java";
        String built = new String("java");
        System.out.println("1. \"java\" == new String(\"java\"): " + (literal == built)
                + ", equals: " + literal.equals(built) + ", intern ==: " + (literal == built.intern()));

        System.out.println("2. equalsIgnoreCase(\"JAVA\"): " + literal.equalsIgnoreCase("JAVA"));

        Integer cachedFirst = 127;
        Integer cachedSecond = 127;
        Integer uncachedFirst = 128;
        Integer uncachedSecond = 128;
        System.out.println("3. Integer 127 == 127: " + (cachedFirst == cachedSecond) + ", 128 == 128: " + (uncachedFirst == uncachedSecond)
                + " (only -128..127 are cached)");

        System.out.println("4. 0.1 + 0.2 == 0.3: " + (0.1 + 0.2 == 0.3) + " (binary floating point)");

        System.out.println("5. 'a' + 'b' = " + ('a' + 'b') + ", \"\" + 'a' + 'b' = " + ("" + 'a' + 'b'));

        System.out.println("6. return in finally wins: " + returnFromFinally());

        StringBuilder labelled = new StringBuilder();
        outer:
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (i == 2) {
                    break outer;
                }
                if (j == 2) {
                    continue outer;
                }
                labelled.append(i).append(j).append(' ');
            }
        }
        System.out.println("7. labelled break/continue visits: " + labelled.toString().trim());

        System.out.println("8. count to 100 without a loop: " + countUpTo(100));

        System.out.println("9. Math.abs(Integer.MIN_VALUE) = " + Math.abs(Integer.MIN_VALUE)
                + " (still negative: overflow)");

        // 10. Unicode escapes are processed before comments, so a backslash-u-000d escape (a line break) inside a
        // comment can end
        // the comment and turn the rest of the line into code. Compilers and linters now warn about it.
        System.out.println("10. unicode escapes are translated before the compiler reads comments");
    }
}
