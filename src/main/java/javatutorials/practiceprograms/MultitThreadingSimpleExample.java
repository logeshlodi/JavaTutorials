package javatutorials.practiceprograms;

class Demo implements  Runnable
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
public class MultitThreadingSimpleExample {

	public static void main(String[] args)
    {
		Runnable d=new Demo();
		Thread t=new Thread(d);
		t.start();
	}

}
