package io.github.logeshlodi.javacore.lesson02_controlflow;

/**
 * Lesson 2.1: choosing a path with if, else if and else.
 *
 * <p>Conditions are checked from the top and only the first true branch runs. Always use braces, even for one
 * line: adding a second line later without braces is a common bug. When a method has several exits, an early
 * {@code return} (a "guard clause") often reads better than deep nesting.
 */
public class IfElseExample {

    static String grade(int marks) {
        if (marks < 0 || marks > 100) {
            return "invalid";
        }
        if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 50) {
            return "C";
        } else {
            return "Fail";
        }
    }

    public static void main(String[] args) {
        int[] allMarks = {95, 80, 55, 30, 120};
        for (int marks : allMarks) {
            System.out.println(marks + " -> " + grade(marks));
        }

        int temperature = 36;
        if (temperature > 35) {
            System.out.println("Hot day: carry water");
        }
    }
}
