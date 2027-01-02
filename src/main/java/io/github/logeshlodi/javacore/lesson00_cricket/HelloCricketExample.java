package io.github.logeshlodi.javacore.lesson00_cricket;

/**
 * Lesson 0.1: your first Java program, about one batter.
 *
 * <p>A <b>program</b> is a list of instructions the computer follows from top to bottom. In Java the instructions
 * live inside a <b>class</b> (here {@code HelloCricketExample}), and the computer starts at the {@code main}
 * <b>method</b>.
 *
 * <ul>
 *   <li>A <b>variable</b> is a named box that holds one value: {@code int runs = 64;} makes a box called
 *       {@code runs} that holds a whole number.</li>
 *   <li>A <b>method</b> is a named set of steps you can use again: {@link #strikeRate(int, int)} works out a strike
 *       rate for any batter.</li>
 *   <li>{@code System.out.println} prints one line on the screen.</li>
 * </ul>
 *
 * <p>Run it: {@code ./mvnw -q compile exec:java
 * -Dexec.mainClass=io.github.logeshlodi.javacore.lesson00_cricket.HelloCricketExample}
 */
public class HelloCricketExample {

    /**
     * Runs for every 100 balls, rounded to one decimal place. It uses {@code double} because the answer has a
     * decimal point: 68 x 100 / 59 is 115.254..., which rounds to 115.3.
     */
    static double strikeRate(int runs, int balls) {
        double exact = runs * 100.0 / balls;
        return Math.round(exact * 10) / 10.0;
    }

    public static void main(String[] args) {
        String batter = "Rohan Iyer";   // text goes in a String
        int runs = 64;                  // whole numbers go in an int
        int balls = 58;

        System.out.println(batter + " has " + runs + " runs off " + balls + " balls");

        runs = runs + 4;                // a FOUR: the box now holds 68
        balls = balls + 1;
        System.out.println("After a FOUR: " + runs + " off " + balls);

        double rate = strikeRate(runs, balls);
        System.out.println("Strike rate: " + rate);

        if (runs >= 50) {
            System.out.println(batter + " has passed fifty");
        }
    }
}
