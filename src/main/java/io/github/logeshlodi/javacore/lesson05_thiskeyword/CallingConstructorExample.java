package io.github.logeshlodi.javacore.lesson05_thiskeyword;

/**
 * Lesson 5.4: {@code this(...)} calls another constructor of the same class.
 *
 * <p>It must be the first statement in the constructor. Use it so the real set-up code is written once and the
 * shorter constructors only fill in defaults.
 */
public class CallingConstructorExample {

    private final String browser;
    private final boolean headless;

    CallingConstructorExample() {
        this("chrome"); // default browser
    }

    CallingConstructorExample(String browser) {
        this(browser, true); // default: headless
    }

    CallingConstructorExample(String browser, boolean headless) {
        this.browser = browser;
        this.headless = headless;
        System.out.println("browser " + browser + (headless ? " (headless)" : " (visible)"));
    }

    public static void main(String[] args) {
        new CallingConstructorExample();
        new CallingConstructorExample("firefox");
        CallingConstructorExample visible = new CallingConstructorExample("edge", false);
        System.out.println("last one is headless: " + visible.headless + ", browser " + visible.browser);
    }
}
