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
	Bank b;
	FirstCustomer(Bank b)
	{
		this.b=b;
	}
	public void run()
	{
		b.withdraw(5000.0f);
	}
}
class SecondCustomer extends Thread
{
	Bank b;
	SecondCustomer(Bank b)
	{
		this.b=b;
	}
	public void run()
	{
		b.deposite(5000.00f);
	}
}

public class BankWithdrawExample {

	public static void main(String[] args) {
		Bank b=new Bank();
		FirstCustomer c1=new FirstCustomer(b);
		c1.start();
		SecondCustomer c2=new SecondCustomer(b);
		c2.start();
		
	}

}
