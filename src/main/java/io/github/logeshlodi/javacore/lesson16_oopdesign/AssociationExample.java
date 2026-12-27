package io.github.logeshlodi.javacore.lesson16_oopdesign;

/**
 * Lesson 16.1: association, two classes that know about each other but live separately.
 *
 * <p>A tester uses a test environment, and an environment is used by many testers, yet neither owns the other:
 * each can exist on its own. Association is the loosest "uses" relationship.
 */
public class AssociationExample {

    record Environment(String name, String url) {
    }

    record Tester(String name) {
        String runOn(Environment environment) {
            return name + " runs tests on " + environment.name() + " (" + environment.url() + ")";
        }
    }

    public static void main(String[] args) {
        Environment staging = new Environment("staging", "https://staging.example.com");
        System.out.println(new Tester("Asha").runOn(staging));
        System.out.println(new Tester("Ravi").runOn(staging));
    }
}
