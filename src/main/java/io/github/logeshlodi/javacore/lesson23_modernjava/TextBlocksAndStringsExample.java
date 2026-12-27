package io.github.logeshlodi.javacore.lesson23_modernjava;

/**
 * Lesson 23.3: text blocks (Java 15+) and newer String methods.
 *
 * <p>A text block {@code """ ... """} keeps line breaks and quotes as written, so JSON, SQL and HTML no longer
 * need {@code \n} and {@code \"} everywhere. Indentation common to all lines is removed. {@code formatted} fills
 * in placeholders like {@code String.format}.
 */
public class TextBlocksAndStringsExample {

    public static void main(String[] args) {
        String json = """
                {
                  "name": "%s",
                  "role": "tester"
                }""".formatted("Asha");
        System.out.println(json);

        String sql = """
                SELECT id, name
                FROM student_details
                WHERE name LIKE 'A%'""";
        System.out.println("SQL has " + sql.lines().count() + " lines");

        System.out.println("'  padded  '.strip() = '" + "  padded  ".strip() + "'");
        System.out.println("isBlank: " + "   ".isBlank() + ", repeat: " + "ab".repeat(3));
        System.out.println("chars: " + "hello".chars().filter(c -> c == 'l').count() + " letters l");
    }
}
