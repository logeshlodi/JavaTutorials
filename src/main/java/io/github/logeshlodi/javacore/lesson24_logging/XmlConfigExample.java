package io.github.logeshlodi.javacore.lesson24_logging;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.config.Configurator;

/**
 * Lesson 24.2: configure Log4j 2 from an XML file on the classpath.
 *
 * <p>Replaces the old {@code DOMConfigurator.configure("log4j.xml")} example. The file
 * {@code src/main/resources/logging/log4j2-xml-lesson.xml} sends INFO and above to the console and to
 * {@code target/logs/xml-lesson.log}. In a real project you would name the file {@code log4j2.xml} and Log4j
 * would find it by itself.
 */
public class XmlConfigExample {

    public static void main(String[] args) {
        try (LoggerContext context = Configurator.initialize("xml-lesson", "classpath:logging/log4j2-xml-lesson.xml")) {
            Logger logger = context.getLogger(XmlConfigExample.class);
            ProgrammaticConfigExample.logAtEveryLevel(logger);
        }
    }
}
