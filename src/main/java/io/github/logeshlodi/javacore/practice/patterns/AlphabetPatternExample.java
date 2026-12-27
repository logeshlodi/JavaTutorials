package io.github.logeshlodi.javacore.practice.patterns;

import java.util.Scanner;

public class AlphabetPatternExample
{

	public static void main(String[] args)
	{
		int alphabet=65;
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Number of Rows");
        int row=scanner.nextInt();
        System.out.println("Here your Pattern");
        for(int i=0;i<row;i++)
        {
        	for(int j=0;j<i;j++)
        	{
        		System.out.print((char)alphabet);
        		alphabet++;
        	}
        	System.out.println();
        }
	}

}
