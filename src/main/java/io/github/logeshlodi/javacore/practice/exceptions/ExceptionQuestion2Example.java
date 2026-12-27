package io.github.logeshlodi.javacore.practice.exceptions;

// Interview question: what does this print? It ends with an uncaught ArithmeticException on purpose.


public class ExceptionQuestion2Example {

	public static void main(String[] args) {
		try {
			System.out.println("No exception there");
			System.out.println(10/0);
			System.out.println("Again and again No exception there");
		}catch(NullPointerException e)
		{
			e.printStackTrace();
			System.out.println(e.getMessage());
			System.out.println(e.toString());
		}
     finally 
	{
		System.out.println("omprakash");
	}
		System.out.println("Main Method ");
  }
}
