package io.github.logeshlodi.javacore.lesson14_abstraction;

/**
 * Lesson 14.3: an abstract class with state, a constructor and an abstract method.
 *
 * <p>Subclasses such as {@link Employee} share the name handling here and only describe their own work.
 */
public abstract class Person {

    private String name;
    private final String city;

    protected Person(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public abstract String work();

    public void rename(String newName) {
        this.name = newName;
    }

    @Override
    public String toString() {
        return "Name=" + name + ", City=" + city;
    }
}
