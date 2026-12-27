package io.github.logeshlodi.javacore.lesson08_accessmodifiers;

import io.github.logeshlodi.javacore.lesson08_accessmodifiers.bank.Account;

/** A subclass in another package: it can use protected members, but not package-private or private ones. */
public class SavingsAccount extends Account {

    public SavingsAccount(String holder, double openingBalance) {
        super(holder, openingBalance);
        this.interestRate = 4.5; // protected: allowed because SavingsAccount is a subclass
        // this.branchCode = "X"; // package-private: does not compile from this package
    }

    public double yearlyInterest() {
        return getBalance() * interestRate / 100;
    }
}
