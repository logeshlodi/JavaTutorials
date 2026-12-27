package io.github.logeshlodi.javacore.lesson15_interfaces;

/**
 * Lesson 15: one interface ({@link Rbi}), several banks that follow it.
 *
 * <p>The old main called {@code panMandatory()} and threw the answer away, so it printed nothing; the commented-out
 * lines that showed the interesting parts are now live code.
 * <ul>
 *   <li>A constant in an interface is {@code public static final}: read it through the interface name.</li>
 *   <li>A {@code default} method is inherited by every implementation.</li>
 *   <li>A {@code static} interface method is called on the interface, never on an object.</li>
 *   <li>An abstract class ({@link HdfcHeadquarters}) can implement part of an interface and leave the rest to subclasses.</li>
 * </ul>
 */
public class BankCustomerExample {

    public static void main(String[] args) {
        HdfcChennai chennai = new HdfcChennai();
        System.out.println("HDFC Chennai needs PAN: " + chennai.panMandatory());
        chennai.aadharMandatory();

        Axis myBank = new Axis();
        System.out.println("Axis needs PAN: " + myBank.panMandatory());
        myBank.interestFreeLoan();
        System.out.println("UPI limit: " + Rbi.UPILimit);

        Rbi myRbi = new Axis(); // code to the interface, not the class
        myRbi.housingLoan();    // default method
        Rbi.bikeLoan();         // static interface method
    }
}
