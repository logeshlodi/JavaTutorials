package io.github.logeshlodi.javacore.lesson29_miniproject;

import java.util.Scanner;

/** A car loan: a personal loan with a discount taken off the total. Shows inheritance and overriding. */
public class CarLoan extends PersonalLoan {

    private final double discountAmount;

    public CarLoan(int loanType, Scanner input) {
        super(loanType, input);
        System.out.print("Enter discount amount: ");
        discountAmount = input.nextDouble();
    }

    @Override
    public void calculate() {
        setTotalAmount(getLoanAmount() * Math.pow(1 + getInterestRate() / 100, getTerm()) - discountAmount);
        setMonthlyPayment(getTotalAmount() / getTerm() / 12);
    }

    @Override
    public void display() {
        super.display();
        System.out.printf("Discount Amount: %.2f%n", discountAmount);
    }
}
