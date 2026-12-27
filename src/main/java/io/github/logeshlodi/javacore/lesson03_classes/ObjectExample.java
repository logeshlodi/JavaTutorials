package io.github.logeshlodi.javacore.lesson03_classes;

/**
 * Lesson 3.1: a class is a blueprint, an object is one thing built from it.
 *
 * <p>A class bundles what something knows (fields) with what it does (methods). {@code new} creates an object on
 * the heap and gives you a reference to it. Each object has its own copy of the fields, so changing one light does
 * not change the other.
 */
public class ObjectExample {

    static class TrafficLight {
        String location;
        String colour = "red";

        void next() {
            colour = switch (colour) {
                case "red" -> "green";
                case "green" -> "amber";
                default -> "red";
            };
        }
    }

    public static void main(String[] args) {
        TrafficLight mainRoad = new TrafficLight();
        mainRoad.location = "Main Road";
        TrafficLight parkStreet = new TrafficLight();
        parkStreet.location = "Park Street";

        mainRoad.next();
        mainRoad.next();
        parkStreet.next();

        System.out.println(mainRoad.location + " shows " + mainRoad.colour);
        System.out.println(parkStreet.location + " shows " + parkStreet.colour);

        TrafficLight sameLight = mainRoad; // a second reference to the same object, not a copy
        sameLight.next();
        System.out.println(mainRoad.location + " after changing it through another reference: " + mainRoad.colour);
    }
}
