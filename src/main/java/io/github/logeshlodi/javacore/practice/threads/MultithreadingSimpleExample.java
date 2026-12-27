package io.github.logeshlodi.javacore.practice.threads;

class CountingTask implements  Runnable
{
	public void run()
	{
		try {
			for(int i=0;i<=10;i++)
			{
				System.out.println(i);
				Thread.sleep(1000);
			}
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}
}
public class MultithreadingSimpleExample {

	public static void main(String[] args)
    {
		Runnable task=new CountingTask();
		Thread thread=new Thread(task);
		thread.start();
	}

}
