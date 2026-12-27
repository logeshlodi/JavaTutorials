package io.github.logeshlodi.javacore.lesson02_controlflow;

/**
 * Lesson 2.4: while, do-while and for.
 *
 * <ul>
 *   <li>{@code while}: checks first, so the body may run zero times. Use it when you don't know how many rounds.</li>
 *   <li>{@code do-while}: runs the body once before checking. Handy for "ask until the answer is valid".</li>
 *   <li>{@code for}: start, condition and step in one line. Use it when you count.</li>
 *   <li>The enhanced for loop ({@code for (int n : numbers)}) walks every element; see lesson 9.</li>
 * </ul>
 * Make sure the condition eventually becomes false, or the loop never ends.
 */
public class LoopsExample {

    public static void main(String[] args) {
        int countdown = 3;
        while (countdown > 0) {
            System.out.println("while: " + countdown);
            countdown--;
        }

        int attempts = 0;
        do {
            attempts++;
            System.out.println("do-while attempt " + attempts);
        } while (attempts < 2);

        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        System.out.println("for: sum of 1..10 = " + sum);

        for (int i = 10; i > 0; i -= 3) {
            System.out.println("for, counting down by 3: " + i);
        }
    }
}
