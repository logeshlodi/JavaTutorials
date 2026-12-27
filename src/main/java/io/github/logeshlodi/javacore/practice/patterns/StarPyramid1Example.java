package io.github.logeshlodi.javacore.practice.patterns;

import java.util.Scanner;

public class StarPyramid1Example {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number ....");
		int n=sc.nextInt();
		int i,j,k;
		for( i=0;i<n;i++)
		{
			for(j=0;j<n-1-i;j++)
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