package io.github.logeshlodi.javacore.lesson15_interfaces;

/**
 * Lesson 15.5: two interfaces with the same default method.
 *
 * <p>A class may implement many interfaces. If two of them have a default method with the same signature, the
 * compiler cannot pick one (the "diamond problem"), so the class must override it. Inside the override,
 * {@code Camera.super.start()} calls one interface's version explicitly.
 */
public class MultipleInheritanceExample {

    interface Camera {
        default String start() {
            return "camera ready";
        }
    }

    interface MusicPlayer {
        default String start() {
            return "music playing";
        }
    }

    static class Phone implements Camera, MusicPlayer {
        @Override
        public String start() { // required: both interfaces have start()
            return Camera.super.start() + " and " + MusicPlayer.super.start();
        }
    }

    public static void main(String[] args) {
        System.out.println(new Phone().start());
    }
}
