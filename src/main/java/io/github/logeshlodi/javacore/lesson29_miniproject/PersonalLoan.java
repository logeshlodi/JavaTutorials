package io.github.logeshlodi.javacore.lesson29_miniproject;

import java.util.Scanner;

/**
 * A personal loan with yearly compound interest.
 *
 * <p>Changes from the old version: the method names {@code kiraLoan} and {@code papar} (Malay for "calculate" and
 * "display") are now {@link #calculate()} and {@link #display()}, and the input {@link Scanner} is passed in
 * instead of read from a public static field. Passing it in (dependency injection) is what lets a test feed in
 * answers without anyone typing.
 */
public class PersonalLoan {

    private final int loanType;
    private final int term;
    private final String accountHolder;
    private final double loanAmount;
    private final double interestRate;
    private double totalAmount;
    private double monthlyPayment;

    public PersonalLoan(int loanType, Scanner input) {
        this.loanType = loanType;
        System.out.print("Enter account holder: ");
        accountHolder = input.nextLine();
        System.out.print("Enter loan amount: ");
        loanAmount = input.nextDouble();
        System.out.print("Enter term in years: ");
        term = input.nextInt();
        System.out.print("Enter interest rate: ");
        interestRate = input.nextDouble();
    }

    /** Total = amount * (1 + rate)^years, paid back in equal monthly parts. */
    public void calculate() {
        totalAmount = loanAmount * Math.pow(1 + interestRate / 100, term);
        monthlyPayment = totalAmount / term / 12;
    }

    public void display() {
        System.out.printf("Loan Type: %s%nAccount Holder: %s%nLoan Amount: %.2f%nTerm: %d years%n"
                        + "Interest Rate: %.2f%nTotal Amount: %.2f%nMonthly Payment: %.2f%n",
                loanType == 1 ? "Personal Loan" : "Car Loan", accountHolder, loanAmount, term, interestRate,
                totalAmount, monthlyPayment);
    }

    public int getLoanType() {
        return loanType;
    }

    public int getTerm() {
        return term;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double getMonthlyPayment() {
        return monthlyPayment;
    }

    protected void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    protected void setMonthlyPayment(double monthlyPayment) {
        this.monthlyPayment = monthlyPayment;
    }
}
