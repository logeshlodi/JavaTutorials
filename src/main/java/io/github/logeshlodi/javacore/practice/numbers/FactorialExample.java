package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class FactorialExample 
{
	public int factorail(int number)
	{
		int result=1;
		for(int n=1;n<=number;n++)
		{
			result=result*n;
		}
		return result;
	}

	public static void main(String[] args)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter number ");
		int num=scanner.nextInt();
		FactorialExample f=new FactorialExample();
		int fact=f.factorail(num);
		System.out.println("Factorail is "+fact);
	}

}
