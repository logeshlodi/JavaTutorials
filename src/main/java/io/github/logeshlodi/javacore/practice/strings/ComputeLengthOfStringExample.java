package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class ComputeLengthOfStringExample 
{

	public static void main(String[] args) 
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any String");
		String text=scanner.nextLine();
		text=text.concat("\0");
		char [] y=text.toCharArray();
		int count=0;
		int i=0;
		while(y[i]!='\0')
		{
			count++;
			i++;
		}
		System.out.println(count);
		
	}

}
