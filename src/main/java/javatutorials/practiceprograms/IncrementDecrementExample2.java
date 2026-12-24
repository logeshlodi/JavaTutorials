package javatutorials.practiceprograms;


public class IncrementDecrementExample2 
{

	public static void main(String[] args) 
	{
		int a;
		int b;
		a=5;
		b=++a - a++ + --a - ++a;	
		System.out.println(b);

	}

}
