package io.github.logeshlodi.javacore.practice.patterns;

import java.util.Scanner;

public class DiamondOfStarsExample 
{

	public static void main(String[] args)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Number of Rows ");
        int number=scanner.nextInt();
        //For Upper Shape is
		for(int i=0;i<number;i++)
		{
			for(int j=0;j<number-1-i;j++)
			{
				System.out.print(" ");
			}
			for(int k=0;k<i+1;k++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
		//For NUpper Shape is
		for(int m=0;m<number-1;m++)
		{
			for(int k=0;k<m+1;k++)
			{
				System.out.print(" ");
			}
			for(int r=0;r<number-1-m;r++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
