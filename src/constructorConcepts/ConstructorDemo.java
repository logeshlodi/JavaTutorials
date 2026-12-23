package constructorConcepts;

class Calc
{
	int num1;
	int num2;
	int result;
	
	public Calc()
	{
		num1 = 5;
		num2 = 5;
		System.out.println("in constructor");
	}
	public Calc(int n)
	{
		num1 = n;
		num2 = n;
	}
	public Calc(double d,int n)
	{
		num1 = (int) d;
		num2 = n;
		
		result = num1 + num2;
	}
	
}

public class ConstructorDemo 
{
	public static void main(String[] args)
	{
		Calc obj = new Calc(9.5,8); //Constructor
		Calc obj1 = new Calc(); //Constructor
		System.out.println(obj.result);

	}
}