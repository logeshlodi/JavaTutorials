package io.github.logeshlodi.javacore.lesson20_fileio;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

/**
 * Lesson 20.7: read settings from a {@code .properties} file on the classpath.
 *
 * <p>The old example kept a real email address and password in {@code locators.properties} at the project root.
 * Secrets should never be committed: anyone who can read the repository can use them, and they stay in the git
 * history. This version keeps only harmless settings in {@code src/main/resources/config/app.properties} and reads
 * the password from an environment variable, with a fallback that is clearly not a real secret.
 */
public class ReadPropertiesExample {

    static final String CONFIG = "config/app.properties";

    public static void main(String[] args) {
        Properties properties = load(CONFIG);

        System.out.println("Base URL: " + properties.getProperty("app.baseUrl"));
        System.out.println("Browser: " + properties.getProperty("app.browser", "chrome"));
        System.out.println("Timeout (s): " + Integer.parseInt(properties.getProperty("app.timeoutSeconds", "10")));

        // Secret values come from the environment (CI secrets, a local .env loaded by your IDE, a vault...).
        String password = System.getenv().getOrDefault("APP_PASSWORD", "not-set");
        System.out.println("Password is " + (password.equals("not-set") ? "not set" : "set (value hidden)"));
    }

    /** Loads a properties file from the classpath, so it works from the IDE, Maven and a packaged jar alike. */
    static Properties load(String resource) {
        Properties properties = new Properties();
        try (InputStream stream = ReadPropertiesExample.class.getClassLoader().getResourceAsStream(resource)) {
            if (stream == null) {
                throw new IllegalStateException(resource + " is not on the classpath");
            }
            properties.load(stream);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return properties;
    }
}
