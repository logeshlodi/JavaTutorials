package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class PrintPrimeNumbersExample {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		int count;
		System.out.println("Enter Starting Number");
		int start=scanner.nextInt();
		System.out.println("Enter Ending Number");
		int end=scanner.nextInt();
		System.out.println("Prime Number given range is "+start+" and "+end);
		for(int i=start;i<end;i++)
		{
			count=0;
			for(int j=2;j<i;j++)
			{
				if(i%j==0)
				{
					count++;
					break; // Fixed in 2026: a stray / after break stopped the build
				}
			}
			if(count==0)	
			{
				System.out.print(i+" ");
			}
		}
	}

}
