package io.github.logeshlodi.javacore.practice.threads;

class Bank
{
	float balance=5000.00f;
	synchronized public void withdraw(float amt)
	{
		System.out.println("cust1 started to withdraw money");
		try {
			if(balance<amt)
			{
				System.out.println("Less Balance,Waiting for Deposit");
				wait();
			}
			balance =balance-amt;
			System.out.println("Withdraw complted");
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}
	synchronized public void deposite(float amt)
	{
		System.out.println("cust1 started to Deposte money");
		balance =balance+amt;
		System.out.println("Deposite Completed");
		notify();
	}
}
class FirstCustomer extends Thread
{
	Bank bank;
	FirstCustomer(Bank bank)
	{
		this.bank=bank;
	}
	public void run()
	{
		bank.withdraw(5000.0f);
	}
}
class SecondCustomer extends Thread
{
	Bank bank;
	SecondCustomer(Bank bank)
	{
		this.bank=bank;
	}
	public void run()
	{
		bank.deposite(5000.00f);
	}
}

public class BankWithdrawExample {

	public static void main(String[] args) {
		Bank bank=new Bank();
		FirstCustomer firstCustomer=new FirstCustomer(bank);
		firstCustomer.start();
		SecondCustomer secondCustomer=new SecondCustomer(bank);
		secondCustomer.start();
		
	}

}
