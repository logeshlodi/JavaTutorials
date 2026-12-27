package io.github.logeshlodi.javacore.lesson24_logging;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.config.Configurator;
import org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder;
import org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilderFactory;
import org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration;

/**
 * Lesson 24.1: configure Log4j 2 in code.
 *
 * <p>Replaces the old Log4j 1.x {@code BasicConfigurator.configure()} example. Log4j 1.x reached end of life in
 * 2015 and has known vulnerabilities, so the lessons use the Log4j 2 API instead. Building the configuration in
 * code is handy for small tools and tests; real projects usually keep it in a file (see the next two lessons).
 */
public class ProgrammaticConfigExample {

    public static void main(String[] args) {
        ConfigurationBuilder<BuiltConfiguration> builder = ConfigurationBuilderFactory.newConfigurationBuilder();
        builder.add(builder.newAppender("Console", "Console")
                .addAttribute("target", "SYSTEM_OUT")
                .addAttribute("follow", true)
                .add(builder.newLayout("PatternLayout").addAttribute("pattern", "%-5level [%t] %c{1} - %msg%n")));
        builder.add(builder.newRootLogger(Level.DEBUG).add(builder.newAppenderRef("Console")));

        try (LoggerContext context = Configurator.initialize(builder.build())) {
            Logger logger = context.getLogger(ProgrammaticConfigExample.class);
            logAtEveryLevel(logger);
        }
    }

    static void logAtEveryLevel(Logger logger) {
        logger.debug("This is a debug message");
        logger.info("This is an info message");
        logger.warn("This is a warning");
        logger.error("This is an error");
        logger.fatal("This is a fatal message");
    }

    /** Most classes simply ask LogManager for a logger and let the configuration file decide the output. */
    static Logger defaultLogger() {
        return LogManager.getLogger(ProgrammaticConfigExample.class);
    }
}
