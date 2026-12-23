package javatutorials.lesson22_threads;

public class ThreadPriorityDemo 
{
	public static void main(String[] args) throws Exception
	{
		Thread t1 = new Thread(() ->
		{
			for(int i=1;i<=5;i++)
			{
				System.out.println("Hi" + " " + Thread.currentThread().getPriority());
				Pause.briefly();
			}
		},"Hi Thread");
		Thread t2 = new Thread(() ->
		{
			for(int i=1;i<=5;i++)
			{
				System.out.println("Hello");
				Pause.briefly();
			}
		 },"Hello Thread");
		
//		t1.setName("Hi Thread");
//		t2.setName("Hello Thread");
		
//		System.out.println(t1.getName());
//		System.out.println(t2.getName());
		
		t1.setPriority(Thread.MIN_PRIORITY);
		t2.setPriority(Thread.MAX_PRIORITY);
		
		System.out.println(t1.getPriority());
		System.out.println(t2.getPriority());
		
		t1.start();
		Thread.sleep(10); // let the first thread start first
		t2.start();
		
		t1.join();
		t2.join();
		
		
		System.out.println(t1.isAlive());
		
		System.out.println("Bye");
	}
}