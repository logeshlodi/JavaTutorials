package javatutorials.lesson13_polymorphism;

class A
{
	public void show()
	{
	System.out.println("in A");
	}
}
class B extends A
{
	public void show()
	{
		//show();
		super.show();
		System.out.println("in B");
	}
}
public class OverridingWithSuperDemo 
{
	public static void main(String[] args)
	{
		B obj1 = new B();
		obj1.show();
	}
}