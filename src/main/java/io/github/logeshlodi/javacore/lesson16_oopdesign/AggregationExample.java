package io.github.logeshlodi.javacore.lesson16_oopdesign;

import java.util.ArrayList;
import java.util.List;

/**
 * Lesson 16.2: aggregation, a "has-a" where the parts can outlive the whole.
 *
 * <p>A team has members, but people are created outside the team and are only referred to by it. If the team is
 * disbanded, the people still exist and can join another team. Compare with composition (next lesson).
 */
public class AggregationExample {

    record Person(String name) {
    }

    static class Team {
        private final String name;
        private final List<Person> members = new ArrayList<>();

        Team(String name) {
            this.name = name;
        }

        void add(Person person) {
            members.add(person);
        }

        List<Person> members() {
            return List.copyOf(members);
        }
    }

    public static void main(String[] args) {
        Person asha = new Person("Asha");
        Person ravi = new Person("Ravi");

        Team payments = new Team("Payments");
        payments.add(asha);
        payments.add(ravi);
        Team mobile = new Team("Mobile");
        mobile.add(asha); // the same person can belong to two teams

        System.out.println(payments.name + " has " + payments.members().size() + " members");
        System.out.println(mobile.name + " has " + mobile.members());
        payments = null; // the team goes away...
        System.out.println(asha.name() + " still exists and is in " + mobile.name); // ...the people do not
    }
}
