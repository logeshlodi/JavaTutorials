package io.github.logeshlodi.javacore.practice.exceptions;


public class TryCatchFinallyExample {

	public static void main(String[] args) {
		try {
			System.out.println("No exception there");
			System.out.println("Again No exception there");
			System.out.println("Again and again No exception there");
		}catch(Exception e)
		{
			e.printStackTrace();
		}
     finally 
	{
		System.out.println("omprakash");
	}
		System.out.println("Main Method ");
  }
}
