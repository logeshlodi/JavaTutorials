package io.github.logeshlodi.javacore.lesson14_abstraction;

/**
 * Lesson 14.3: a concrete subclass of {@link Person}.
 *
 * <p>Variables are typed as the abstract class ({@code Person}), so the code works with any kind of person.
 */
public class Employee extends Person {

    private final int employeeId;

    public Employee(String name, String city, int employeeId) {
        super(name, city);
        this.employeeId = employeeId;
    }

    @Override
    public String work() {
        return employeeId == 0 ? "not started yet" : "working as employee " + employeeId;
    }

    public static void main(String[] args) {
        Person newJoiner = new Employee("Meena", "Pune", 0);
        Person tester = new Employee("Asha", "Chennai", 1042);
        System.out.println(newJoiner.work());
        System.out.println(tester.work());

        tester.rename("Asha Kumar"); // method inherited from the abstract class
        System.out.println(tester);
    }
}
