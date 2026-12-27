package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class GeneratePrimeNumbersExample {

	public static void main(String[] args) {
	int start,end,i,j,count=0;
	Scanner scanner=new Scanner(System.in);
	System.out.println("Enter a range");
	System.out.println("Enter starting Number");
	start=scanner.nextInt();
	System.out.println("Enter ending Number");
	end=scanner.nextInt();
	for(i=start;i<end;i++)
	{
		count=0;
		for(j=2;j<i;j++)
		{
			if(i%j==0)
			{
				count++;
				break;
			}
		}
		if(count==0)
		{
			System.out.print(i+" ");
		}
	}
	}

}
