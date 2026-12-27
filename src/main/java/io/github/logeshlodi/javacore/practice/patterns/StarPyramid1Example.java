package io.github.logeshlodi.javacore.practice.patterns;

import java.util.Scanner;

public class StarPyramid1Example {

	public static void main(String[] args)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a Number ....");
		int number=scanner.nextInt();
		int i,j,k;
		for( i=0;i<number;i++)
		{
			for(j=0;j<number-1-i;j++)
			{
				System.out.print(" ");
			}
			for( k=1;k<i+1;k++)
			{
				System.out.print("* ");
			}
		System.out.println();
		}
	}
}