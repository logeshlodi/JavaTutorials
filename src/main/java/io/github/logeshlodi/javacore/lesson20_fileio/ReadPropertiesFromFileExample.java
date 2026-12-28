package io.github.logeshlodi.javacore.lesson20_fileio;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Lesson 20.7a: reading a .properties file from a file path with {@link FileInputStream}.
 *
 * <p>Restored from the old version of this repo: it read {@code ./locators.properties} this way, which is how
 * many Selenium frameworks load {@code config.properties}. {@link ReadPropertiesExample} reads the same kind of
 * file from the classpath instead, which also works from a jar. This way needs the path to be right for the
 * folder you run from: the path here is relative to the project folder, where Maven and the IDE start the
 * program.
 *
 * <p>The old file held an e-mail address and a password. Keep secrets out of .properties files in Git; read
 * them from environment variables (see {@link ReadPropertiesExample}).
 */
public class ReadPropertiesFromFileExample {

    static final String CONFIG_FILE = "src/main/resources/config/app.properties";

    public static void main(String[] args) throws IOException {
        Properties properties = new Properties();
        try (FileInputStream stream = new FileInputStream(CONFIG_FILE)) {
            properties.load(stream);
        }

        String baseUrl = properties.getProperty("app.baseUrl");
        System.out.println(baseUrl);
        String browser = properties.getProperty("app.browser");
        System.out.println(browser);
        System.out.println("missing key with a default: " + properties.getProperty("app.region", "not set"));
    }
}
