package javatutorials.lesson22_threads;

class A implements Runnable
{
	public void run()
	{
		for(int i=1;i<=5;i++)
		{
			System.out.println("Hi");
			Pause.briefly();
		}
	}
}
class B implements Runnable
{
	public void run()
	{
		for(int i=1;i<=5;i++)
		{
			System.out.println("Hello");
			Pause.briefly();
		}
	}
}
public class RunnableDemo 
{
	public static void main(String[] args) throws InterruptedException
	{
		Runnable obj1 = new A();
		Runnable obj2 = new B();
		
		Thread t1 = new Thread(obj1);
		Thread t2 = new Thread(obj2);
		
		
		t1.start();
		Thread.sleep(10); // let the first thread start first
		t2.start();
		// join() makes main wait until both threads finish, so "Bye" always prints last.
		t1.join();
		t2.join();
		System.out.println("Bye");
		
	}
}