package io.github.logeshlodi.javacore.lesson19_userinput;

import java.util.Scanner;

/**
 * Lesson 19.2: read numbers until the input ends, then print the total and the average.
 *
 * <p>Type numbers separated by spaces or on separate lines, then press Ctrl+D (Ctrl+Z then Enter on Windows) to
 * end the input. Words are skipped.
 */
public class SumOfNumbersExample {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter numbers, then end the input:");
        double total = 0;
        int count = 0;
        while (scanner.hasNext()) {
            if (scanner.hasNextDouble()) {
                total += scanner.nextDouble();
                count++;
            } else {
                System.out.println("Skipping '" + scanner.next() + "'");
            }
        }
        System.out.println("Count: " + count + ", total: " + total
                + ", average: " + (count == 0 ? 0 : total / count));
    }
}
