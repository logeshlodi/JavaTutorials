package javatutorials.lesson15_interfaces;

@FunctionalInterface
interface Demo2
{
	int num=8;
	void abc();
	
	static void show()
	{
		System.out.println("hi");
	}

}
class DemoImp2 implements Demo2
{
	public void abc()
	{
		//num=9;
	}
}

public class StaticInterfaceMethodDemo 
{
	public static void main(String[] args)
	{
		
		Demo2.show();
	}
}