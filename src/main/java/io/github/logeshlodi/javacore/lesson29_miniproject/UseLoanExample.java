package io.github.logeshlodi.javacore.lesson29_miniproject;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Lesson 29: a small console program that puts the earlier lessons together: interfaces, inheritance,
 * overriding, switch expressions, text blocks and exception handling.
 *
 * <p>Fixed from the old version: choosing 0 printed "Invalid Loan Type" before exiting, the switch assigned
 * {@code loan} inside its own initialiser, and the program crashed when the input ended.
 */
public class UseLoanExample implements LoanMenu {

    private final Scanner input;

    public UseLoanExample(Scanner input) {
        this.input = input;
    }

    @Override
    public void menu() {
        int choice = -1;
        do {
            System.out.println("""
                    ******************************
                    Select Your Loan Type:
                    1. Personal Loan
                    2. Car Loan
                    Press 0 to Exit
                    ******************************""");
            System.out.print("Enter your choice: ");
            try {
                choice = input.nextInt();
                input.nextLine();
            } catch (InputMismatchException e) {
                input.nextLine();
                System.out.println("\nInvalid Loan Type\n");
                continue;
            } catch (NoSuchElementException e) {
                System.out.println("\nNo more input, exiting");
                return;
            }
            System.out.println();
            try {
                PersonalLoan loan = switch (choice) {
                    case 0 -> null;
                    case 1 -> new PersonalLoan(choice, input);
                    case 2 -> new CarLoan(choice, input);
                    default -> {
                        System.out.println("Invalid Loan Type");
                        yield null;
                    }
                };
                if (loan != null) {
                    System.out.println();
                    loan.calculate();
                    loan.display();
                }
            } catch (InputMismatchException e) {
                input.nextLine();
                System.out.println("\nInvalid Input");
            }
            System.out.println();
        } while (choice != 0);
        System.out.println("Goodbye");
    }

    public static void main(String[] args) {
        new UseLoanExample(new Scanner(System.in)).menu();
    }
}
