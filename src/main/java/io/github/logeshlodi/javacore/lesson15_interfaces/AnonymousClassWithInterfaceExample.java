package io.github.logeshlodi.javacore.lesson15_interfaces;

/**
 * Lesson 15.2: implementing an interface on the spot with an anonymous class.
 *
 * <p>Useful when an interface has several methods and you need the implementation only once. When it has a single
 * method, a lambda (lesson 15.3) does the same with less code.
 */
public class AnonymousClassWithInterfaceExample {

    interface Validator {
        boolean isValid(String input);

        String rule();
    }

    public static void main(String[] args) {
        Validator pinCode = new Validator() {
            @Override
            public boolean isValid(String input) {
                return input.matches("\\d{6}");
            }

            @Override
            public String rule() {
                return "six digits";
            }
        };
        for (String input : new String[] {"600001", "60A001"}) {
            System.out.println(input + " valid (" + pinCode.rule() + "): " + pinCode.isValid(input));
        }
    }
}
