package io.github.logeshlodi.javacore.lesson05_thiskeyword;

/**
 * Lesson 5.1: {@code this.field} tells a field apart from a parameter with the same name.
 *
 * <p>Inside the constructor, {@code length} means the parameter. {@code this.length} means the field of the
 * object being built. Without {@code this.}, {@code length = length} would assign the parameter to itself and the
 * field would stay 0.
 */
public class CallingVariablesExample {

    private final double length;
    private final double width;
    private final double height;

    CallingVariablesExample(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    double volume() {
        return length * width * height;
    }

    public static void main(String[] args) {
        CallingVariablesExample parcel = new CallingVariablesExample(30, 20, 10);
        System.out.println("length = " + parcel.length + ", width = " + parcel.width + ", height = " + parcel.height);
        System.out.println("volume = " + parcel.volume());
    }
}
