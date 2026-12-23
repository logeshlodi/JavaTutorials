package javatutorials.lesson15_interfaces;

@FunctionalInterface
interface Demo1
{
	void abc();
	default void show()
	{
		System.out.println("in Demo show");
	}
}
interface MyDemo
{
	default void show() 
	{
		System.out.println("in MyDemo Show");
	}
	
}
class DemoImp1 implements Demo1 , MyDemo
{
	public void abc()
	{
		System.out.println("in abc");
	}
	
	@Override
	public void show()
	{
		MyDemo.super.show();
	}
}
public class MultipleInheritanceDemo 
{
	public static void main(String[] args)
	{
		Demo1 obj = new DemoImp1();
		obj.abc();
		obj.show();
	}
}