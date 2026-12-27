package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class CheckPrimeWithCountExample
{

	public static void main(String[] args)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any Number...");
		int number=scanner.nextInt();
		int i,count=0;
		for(i=2;i<number;i++)
		{
			if(number%i==0)
			{
				count++;
				break;
			}
		}
		if(count==0)
		{
			System.out.println("It is Prime Number ");
		}else
		{
			System.out.println("It is not Prime Number");
		}
	}

}
