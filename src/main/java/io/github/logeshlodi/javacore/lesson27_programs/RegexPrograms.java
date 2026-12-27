package io.github.logeshlodi.javacore.lesson27_programs;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Lesson 27.5: regular expressions with {@link Pattern} and {@link Matcher}.
 *
 * <p>Compile a pattern once and reuse it: {@code Pattern.compile} is the expensive part. {@code find()} looks for
 * the next match anywhere; {@code matches()} needs the whole input to match. Common character classes:
 * {@code \d} digit, {@code \w} letter, digit or underscore, {@code \s} whitespace, {@code [^...]} anything except.
 * Replaces {@code RegexExample}, {@code CharacterClassesExample} and {@code PredefinedCharacterClassesExample}
 * from the old zip.
 */
public final class RegexPrograms {

    private static final Pattern INDIAN_PIN_CODE = Pattern.compile("[1-9]\\d{5}");
    private static final Pattern SIMPLE_EMAIL = Pattern.compile("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+");

    private RegexPrograms() {
    }

    /** Every match of pattern in text, as "start-end:match". */
    public static List<String> findAll(String regex, String text) {
        List<String> found = new ArrayList<>();
        Matcher matcher = Pattern.compile(regex).matcher(text);
        while (matcher.find()) {
            found.add(matcher.start() + "-" + matcher.end() + ":" + matcher.group());
        }
        return found;
    }

    public static boolean isPinCode(String text) {
        return INDIAN_PIN_CODE.matcher(text).matches();
    }

    /** Good enough for test data; real email validation is much more complicated. */
    public static boolean isEmail(String text) {
        return SIMPLE_EMAIL.matcher(text).matches();
    }

    public static void main(String[] args) {
        System.out.println("'ab' in 'ababbab': " + findAll("ab", "ababbab"));
        String sample = "a7b@z #9";
        System.out.println("digits " + findAll("\\d", sample));
        System.out.println("word chars " + findAll("\\w", sample).size() + ", whitespace " + findAll("\\s", sample));
        System.out.println("not letters or digits " + findAll("[^a-zA-Z0-9]", sample));
        System.out.println("600001 is a PIN code: " + isPinCode("600001") + ", 060001: " + isPinCode("060001"));
        System.out.println("asha@example.com is an email: " + isEmail("asha@example.com")
                + ", asha@: " + isEmail("asha@"));
    }
}
