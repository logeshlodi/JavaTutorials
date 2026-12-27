package io.github.logeshlodi.javacore.lesson12_inheritance;

/**
 * Lesson 12.1: inheritance ("is-a") with {@code extends}.
 *
 * <p>A subclass gets the fields and methods of its superclass and adds its own. Java has single inheritance for
 * classes (one {@code extends}), but the chain can be several levels deep. Use inheritance only for a true "is-a"
 * relationship; for "has-a", hold the other object in a field instead (composition, lesson 16).
 */
public class InheritanceExample {

    static class Device {
        boolean on;

        void powerOn() {
            on = true;
        }
    }

    static class Phone extends Device {
        String call(String number) {
            return on ? "calling " + number : "phone is off";
        }
    }

    static class SmartPhone extends Phone {
        String browse(String site) {
            return on ? "opening " + site : "phone is off";
        }
    }

    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();
        System.out.println(phone.call("100"));
        phone.powerOn();                         // inherited from Device
        System.out.println(phone.call("100"));   // inherited from Phone
        System.out.println(phone.browse("example.com"));
        System.out.println("a SmartPhone is a Device: " + (phone instanceof Device));
    }
}
