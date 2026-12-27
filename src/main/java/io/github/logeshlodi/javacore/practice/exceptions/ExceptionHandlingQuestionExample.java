package io.github.logeshlodi.javacore.practice.exceptions;

// Interview question: what does this print? It ends with an uncaught ArithmeticException on purpose.


public class ExceptionHandlingQuestionExample {

	public static void main(String[] args) 
	{
    doWork();
	}
		public static void  doWork()
		{
		   doMoreWork();
		   System.out.println(10/0);
		}

	public static void doMoreWork() {
		System.out.println("hello");
	}

}
