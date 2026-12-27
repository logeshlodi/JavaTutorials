package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class FindSumAndAverageExample
{

	public static void main(String[] args)
	{
		int first,second,sum;
		float avg;
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter First Number");
	    first=scanner.nextInt();
		System.out.println("Enter Second Number");
		second=scanner.nextInt();
		sum=first+second;
		System.out.println("Sum is "+sum);
		avg=(float)sum/2;
		System.out.println("Average is "+avg);

	}

}
