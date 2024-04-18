package tasks.loan;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UseLoan implements LoanMenu, AutoCloseable {
    public static Scanner sc = new Scanner(System.in);

    @Override
    public void menu() {
        int ch = 0;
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
                ch = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("\nInvalid Loan Type\n");
                continue;
            } finally {
                sc.nextLine();
            }
            System.out.println();
            try {
                PersonalLoan loan = switch (ch) {
                    case 1 -> loan = new PersonalLoan(ch);
                    case 2 -> loan = new CarLoan(ch);
                    default -> {
                        System.out.println("\nInvalid Loan Type");
                        yield null;
                    }
                };
                if (loan != null) {
                    System.out.println();
                    loan.kiraLoan();
                    loan.papar();
                }
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("\nInvalid Input");
            }
            System.out.println();
        } while (ch != 0);
    }

    @Override
    public void close() {

    }

    public static void main(String[] args) {
        UseLoan ul = new UseLoan();
        ul.menu();
        ul.close();
    }
}
