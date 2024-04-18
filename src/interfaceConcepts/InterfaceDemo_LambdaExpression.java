package interfaceConcepts;

//Types of interface
//1. Normal
//2. Single abstract method - Functional Interface - Lambda Expression - Scala
//3. Marker interface


interface Aa
{
	void show();
}

public class InterfaceDemo_LambdaExpression 
{
	public static void main(String[] args)
	{
		Aa obj = () -> System.out.println("Im the best");
		
				obj.show();
	}
}