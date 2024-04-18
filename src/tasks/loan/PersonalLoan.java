package tasks.loan;

public class PersonalLoan {
    private final int loanType, term;
    private final String accountHolder;
    private final double loanAmount, interestRate;
    private double totalAmount, monthlyPayment;

    public PersonalLoan(int loanType) {
        this.loanType = loanType;
        System.out.print("Enter account holder: ");
        accountHolder = UseLoan.sc.nextLine();
        System.out.print("Enter loan amount: ");
        loanAmount = UseLoan.sc.nextDouble();
        System.out.print("Enter term in years: ");
        term = UseLoan.sc.nextInt();
        System.out.print("Enter interest rate: ");
        interestRate = UseLoan.sc.nextDouble();
    }

    public void kiraLoan() {
        totalAmount = loanAmount * Math.pow(1 + interestRate/100, term);
        monthlyPayment = totalAmount/term/12;
    }

    public void papar() {
        System.out.printf("Loan Type: %s\nAccount Holder: %s\nLoan Amount: %.2f\nTerm: %d years\nInterest Rate: %.2f\nTotal Amount: %.2f\nMonthly Payment: %.2f\n", loanType==1? "Personal Loan": "Car Loan", accountHolder, loanAmount, term, interestRate, totalAmount, monthlyPayment);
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

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setMonthlyPayment(double monthlyPayment) {
        this.monthlyPayment = monthlyPayment;
    }
}
