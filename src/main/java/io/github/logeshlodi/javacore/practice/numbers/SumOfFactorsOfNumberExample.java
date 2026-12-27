package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class SumOfFactorsOfNumberExample
{

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Any NUmber");
		int number=scanner.nextInt();
		System.out.println(SumOfNUmber(number));
	}

	private static int SumOfNUmber(int number) {
	int f_sum=0;
	for(int i=1;i<number;i++)
	{
		if(number%i==0)
		{
			f_sum=f_sum+number;
		}
	}
	return f_sum;	
	}

}
