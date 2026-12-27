package io.github.logeshlodi.javacore.practice.patterns;

import java.util.Scanner;

public class StarPyramid2Example {

	public static void main(String[] args)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a Number ....");
		int number=scanner.nextInt();
		int i,j,k;
		for(i=0;i<number;i++)
		{
			for(j=0;j<i+1;j++)
			{
				System.out.print(" ");
			}
			for(k=0;k<number-1-i;k++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}