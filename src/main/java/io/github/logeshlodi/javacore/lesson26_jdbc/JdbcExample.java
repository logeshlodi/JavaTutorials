package io.github.logeshlodi.javacore.lesson26_jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Lesson 26: connect to a database with JDBC, insert rows and read them back.
 *
 * <p>The old version needed a MySQL server started from XAMPP and an existing {@code student_details} table, so it
 * failed for anyone else. It now uses H2, a Java database that runs in memory, so the lesson works anywhere.
 * The JDBC code is the same for MySQL, PostgreSQL or Oracle: only the URL and the driver dependency change, for
 * example {@code jdbc:mysql://localhost:3306/test} with the {@code com.mysql:mysql-connector-j} dependency.
 *
 * <p>Modern habits shown here:
 * <ul>
 *   <li>No {@code Class.forName(...)}: JDBC 4 drivers register themselves.</li>
 *   <li>try-with-resources closes the connection, statement and result set.</li>
 *   <li>{@link PreparedStatement} with {@code ?} placeholders prevents SQL injection.</li>
 *   <li>Credentials come from environment variables, never from the source code.</li>
 * </ul>
 */
public class JdbcExample {

    static final String URL = System.getenv().getOrDefault("DB_URL", "jdbc:h2:mem:lesson26;DB_CLOSE_DELAY=-1");
    static final String USER = System.getenv().getOrDefault("DB_USER", "sa");
    static final String PASSWORD = System.getenv().getOrDefault("DB_PASSWORD", "");

    public static void main(String[] args) throws SQLException {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
            createTable(connection);
            insertStudent(connection, 1, "Asha");
            insertStudent(connection, 2, "Ravi");

            try (Statement statement = connection.createStatement();
                 ResultSet result = statement.executeQuery("SELECT id, name FROM student_details ORDER BY id")) {
                while (result.next()) {
                    System.out.println("ID:" + result.getInt("id"));
                    System.out.println("Name:" + result.getString("name"));
                }
            }
        }
    }

    static void createTable(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.execute("DROP TABLE IF EXISTS student_details");
            statement.execute("CREATE TABLE student_details (id INT PRIMARY KEY, name VARCHAR(50) NOT NULL)");
        }
    }

    static void insertStudent(Connection connection, int id, String name) throws SQLException {
        try (PreparedStatement insert = connection.prepareStatement(
                "INSERT INTO student_details (id, name) VALUES (?, ?)")) {
            insert.setInt(1, id);
            insert.setString(2, name);
            insert.executeUpdate();
        }
    }
}
