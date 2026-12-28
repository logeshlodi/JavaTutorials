package io.github.logeshlodi.javacore.lesson31_designpatterns;

import java.util.Locale;

/**
 * Lesson 31.1: Factory. One place decides which object to create; callers ask by name.
 *
 * <p>Every Selenium framework has one: {@code BrowserFactory.create("firefox")}. The test does not know the
 * classes behind it, so adding Edge touches only the factory. An enum with a method per constant is the
 * shortest safe factory in Java: an unknown name fails at once with a clear message.
 */
public class FactoryPatternExample {

    interface Browser {
        String open(String url);
    }

    record Chrome(boolean headless) implements Browser {
        public String open(String url) {
            return "Chrome" + (headless ? " (headless)" : "") + " opened " + url;
        }
    }

    record Firefox(boolean headless) implements Browser {
        public String open(String url) {
            return "Firefox" + (headless ? " (headless)" : "") + " opened " + url;
        }
    }

    enum BrowserType {
        CHROME {
            Browser create(boolean headless) {
                return new Chrome(headless);
            }
        },
        FIREFOX {
            Browser create(boolean headless) {
                return new Firefox(headless);
            }
        };

        abstract Browser create(boolean headless);

        static Browser create(String name, boolean headless) {
            try {
                return valueOf(name.trim().toUpperCase(Locale.ROOT)).create(headless);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Unknown browser '" + name + "'. Use chrome or firefox.", e);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println(BrowserType.create("chrome", true).open("https://example.test"));
        System.out.println(BrowserType.create("Firefox", false).open("https://example.test"));
        try {
            BrowserType.create("opera", true);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
