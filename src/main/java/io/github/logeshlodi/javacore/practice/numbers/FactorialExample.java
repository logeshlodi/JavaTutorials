package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class FactorialExample 
{
	public int factorail(int number)
	{
		int res=1;
		for(int n=1;n<=number;n++)
		{
			res=res*n;
		}
		return res;
	}

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number ");
		int num=sc.nextInt();
		FactorialExample f=new FactorialExample();
		int fact=f.factorail(num);
		System.out.println("Factorail is "+fact);
	}

}
