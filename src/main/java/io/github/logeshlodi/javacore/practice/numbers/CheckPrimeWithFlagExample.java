package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class CheckPrimeWithFlagExample
{

	public static void main(String[] args) 
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any number");
		int number=scanner.nextInt();
		boolean prime=true;
		for(int i=2;i<number;i++)
		{
			if(number%i==0)
			{
				prime=false;
				break;
			}
		}
		if(prime==true)
		{
		System.out.println("Given number is prime");
		}
		else
		{
			System.out.println("Given number is not prime");
		}
	}

}
