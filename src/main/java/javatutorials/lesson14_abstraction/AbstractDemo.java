package javatutorials.lesson14_abstraction;

abstract class Human
{
	public abstract void eat();

	public void walk()
	{
      System.out.println("In Abstract Class");
	}
}

class Man extends Human
{
	public void eat()
	{
		System.out.println("Class that extends Abstract Class");
	}
}
public class AbstractDemo 
{
	public static void main(String[] args)
	{
		//Man obj = new Man();
		Human obj = new Man();
		obj.eat();
		obj.walk();
	}
}