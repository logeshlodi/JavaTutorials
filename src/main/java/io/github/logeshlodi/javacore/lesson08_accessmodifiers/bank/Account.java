package io.github.logeshlodi.javacore.lesson08_accessmodifiers.bank;

/**
 * An account with one member at each access level.
 *
 * <table>
 *   <caption>Who can see a member</caption>
 *   <tr><th>Modifier</th><th>Same class</th><th>Same package</th><th>Subclass elsewhere</th><th>Anywhere</th></tr>
 *   <tr><td>public</td><td>yes</td><td>yes</td><td>yes</td><td>yes</td></tr>
 *   <tr><td>protected</td><td>yes</td><td>yes</td><td>yes</td><td>no</td></tr>
 *   <tr><td>(none) package-private</td><td>yes</td><td>yes</td><td>no</td><td>no</td></tr>
 *   <tr><td>private</td><td>yes</td><td>no</td><td>no</td><td>no</td></tr>
 * </table>
 */
public class Account {

    public final String holder;      // anyone may read the holder's name
    protected double interestRate;   // subclasses (special accounts) may change the rate
    String branchCode;               // only classes in this package (the bank's own code)
    private double balance;          // nobody outside: changes go through deposit()

    public Account(String holder, double openingBalance) {
        this.holder = holder;
        this.balance = openingBalance;
        this.interestRate = 3.0;
        this.branchCode = "CHN-001";
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }
        balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}
