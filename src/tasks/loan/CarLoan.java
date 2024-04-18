package tasks.loan;

public class CarLoan extends PersonalLoan {
    private final double discountAmount;

    public CarLoan(int loanType) {
        super(loanType);
        System.out.print("Enter discount amount: ");
        discountAmount = UseLoan.sc.nextDouble();
    }

    @Override
    public void kiraLoan() {
        setTotalAmount(getLoanAmount() * Math.pow(1 + getInterestRate()/100, getTerm()) - discountAmount);
        setMonthlyPayment(getTotalAmount()/getTerm()/12);
    }

    @Override
    public void papar() {
        super.papar();
        System.out.printf("Discount Amount: %.2f\n", discountAmount);
    }
}
