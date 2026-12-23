package javatutorials.lesson22_threads;

public class JoinAndIsAliveDemo 
{
	public static void main(String[] args) throws Exception
	{
		Thread t1 = new Thread(() ->
		{
			for(int i=1;i<=5;i++)
			{
				System.out.println("Hi");
				Pause.briefly();
			}
		});
		Thread t2 = new Thread(() ->
		{
			for(int i=1;i<=5;i++)
			{
				System.out.println("Hello");
				Pause.briefly();
			}
		 });
		
		
		t1.start();
		Thread.sleep(10); // let the first thread start first
		t2.start();
		
		t1.join();
		t2.join();		
		
		System.out.println(t1.isAlive());
		
		System.out.println("Bye");
	}
}