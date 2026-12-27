package io.github.logeshlodi.javacore.lesson05_thiskeyword;

/**
 * Lesson 5.3: {@code return this} lets calls be chained (a fluent API).
 *
 * <p>Each method changes the object and hands the same object back, so the next call can follow with a dot. This
 * is how StringBuilder, Selenium waits and many builders read like a sentence.
 */
public class CallingObjectsExample {

    private final StringBuilder query = new StringBuilder("SELECT *");

    CallingObjectsExample from(String table) {
        query.append(" FROM ").append(table);
        return this;
    }

    CallingObjectsExample where(String condition) {
        query.append(" WHERE ").append(condition);
        return this;
    }

    String build() {
        return query.toString();
    }

    public static void main(String[] args) {
        String sql = new CallingObjectsExample().from("orders").where("status = 'OPEN'").build();
        System.out.println(sql);
    }
}
