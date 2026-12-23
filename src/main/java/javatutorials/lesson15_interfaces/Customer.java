package javatutorials.lesson15_interfaces;

/**
 * Lesson 15: one interface ({@link RBI}), several banks that follow it.
 *
 * <p>The old main called {@code panMandatory()} and threw the answer away, so it printed nothing; the commented-out
 * lines that showed the interesting parts are now live code.
 * <ul>
 *   <li>A constant in an interface is {@code public static final}: read it through the interface name.</li>
 *   <li>A {@code default} method is inherited by every implementation.</li>
 *   <li>A {@code static} interface method is called on the interface, never on an object.</li>
 *   <li>An abstract class ({@link HDFCHQ}) can implement part of an interface and leave the rest to subclasses.</li>
 * </ul>
 */
public class Customer {

    public static void main(String[] args) {
        HDFCChennai chennai = new HDFCChennai();
        System.out.println("HDFC Chennai needs PAN: " + chennai.panMandatory());
        chennai.aadharMandatory();

        Axis myBank = new Axis();
        System.out.println("Axis needs PAN: " + myBank.panMandatory());
        myBank.interestFreeLoan();
        System.out.println("UPI limit: " + RBI.UPILimit);

        RBI myRbi = new Axis(); // code to the interface, not the class
        myRbi.housingLoan();    // default method
        RBI.bikeLoan();         // static interface method
    }
}
