package io.github.logeshlodi.javacore.lesson24_logging;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.config.Configurator;

/**
 * Lesson 24.3: configure Log4j 2 from a properties file, with a rolling file appender.
 *
 * <p>Replaces the old {@code PropertyConfigurator.configure("log4j.properties")} example, which wrote to a fixed
 * {@code D:\log} folder. The new file {@code src/main/resources/logging/log4j2-properties-lesson.properties}
 * writes to {@code target/logs}, so it works on every operating system.
 */
public class PropertiesConfigExample {

    public static void main(String[] args) {
        try (LoggerContext context = Configurator.initialize("properties-lesson",
                "classpath:logging/log4j2-properties-lesson.properties")) {
            Logger logger = context.getLogger(PropertiesConfigExample.class);
            ProgrammaticConfigExample.logAtEveryLevel(logger);
        }
    }
}
