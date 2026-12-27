package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class FibonacciSeriesWithArrayExample 
{

	public static void main(String[] args)
	{
	   Scanner scanner=new Scanner(System.in);
	   System.out.println("Enter Number");
	   int number=scanner.nextInt();
	   int fib[]=new int [number];
	   fib[0]=0;
	   fib[1]=1;
	   for(int i=2;i<number;i++)
	   {
	   fib[i]=fib[i-1]+fib[i-2];
	   }
	  for(int se:fib)
	  {
		  System.out.print(se+" ");
	  }
	}

}
