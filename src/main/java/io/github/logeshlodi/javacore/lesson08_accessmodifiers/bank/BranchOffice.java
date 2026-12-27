package io.github.logeshlodi.javacore.lesson08_accessmodifiers.bank;

/** Same package as {@link Account}: sees public, protected and package-private members, but not private ones. */
public class BranchOffice {

    public static String describe(Account account) {
        // account.balance would not compile here: it is private to Account.
        return account.holder + " at branch " + account.branchCode + ", rate " + account.interestRate
                + "%, balance " + account.getBalance();
    }
}
