package interfaceConcepts;

interface Ac
{
	void show();
}

public class InterfaceDemo_AnonymousClass 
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
