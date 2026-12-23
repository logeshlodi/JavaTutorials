package javatutorials.lesson22_threads;

class Hi extends Thread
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
class Hello extends Thread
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
public class ThreadClassDemo 
{
	public static void main(String[] args) throws InterruptedException
	{
		Hi obj1 = new Hi();
		Hello obj2 = new Hello();
		
		obj1.start();
		Thread.sleep(10); // let the first thread start first
		obj2.start();
		// join() makes main wait until both threads finish (lesson 22.4 explains it).
		obj1.join();
		obj2.join();
		System.out.println("Bye");
		
	}
}