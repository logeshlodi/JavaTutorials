package io.github.logeshlodi.javacore.lesson08_accessmodifiers;

import io.github.logeshlodi.javacore.lesson08_accessmodifiers.bank.Account;
import io.github.logeshlodi.javacore.lesson08_accessmodifiers.bank.BranchOffice;

/**
 * Lesson 8: access modifiers control who can use a class member.
 *
 * <p>Start with the most restrictive level ({@code private}) and open up only what other code needs. That keeps
 * the rules of a class (here: a balance only changes through {@code deposit}) in one place. The table is in
 * {@link Account}.
 */
public class AccessModifiersExample {

    public static void main(String[] args) {
        Account account = new Account("Asha", 1000);
        account.deposit(500);
        System.out.println("public field: " + account.holder);
        System.out.println("public method: " + account.getBalance());
        // account.balance = 1_000_000; // private: does not compile
        // account.branchCode;          // package-private: does not compile from this package

        System.out.println("same package view: " + BranchOffice.describe(account));

        SavingsAccount savings = new SavingsAccount("Ravi", 2000);
        System.out.println("subclass uses protected rate: interest " + savings.yearlyInterest());

        try {
            account.deposit(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("rule kept by the class: " + e.getMessage());
        }
    }
}
