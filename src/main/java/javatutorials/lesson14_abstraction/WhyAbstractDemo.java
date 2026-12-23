package javatutorials.lesson14_abstraction;

class Printer
{
	public void show(Number i)
	{
		System.out.println(i);
	}
//	public void show(Double i)
//	{
//		System.out.println(i);
//	}
}
public class WhyAbstractDemo 
{
	public static void main(String[] args)
	{
		Printer obj = new Printer();
		obj.show(5.4f);
	}
}
