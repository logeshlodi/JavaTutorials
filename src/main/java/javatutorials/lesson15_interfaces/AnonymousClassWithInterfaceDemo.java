package javatutorials.lesson15_interfaces;

interface Ac
{
	void show();
}

public class AnonymousClassWithInterfaceDemo 
{
	public static void main(String[] args)
	{
		Ac obj = new Ac()
				{
					public void show()
					{
						System.out.println("Im the best");
					}
				};
		
				obj.show();
	}
}
