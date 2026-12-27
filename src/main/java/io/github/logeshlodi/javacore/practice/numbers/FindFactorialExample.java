package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class FindFactorialExample
{

	public static void main(String[] args) 
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a number");
		int number=scanner.nextInt();
		int fact=1;
		int i;
		for(i=1;i<=number;i++)
		{
			fact=fact*i;
		}
		System.out.println("factorial numner is "+fact);
		
	}
}
