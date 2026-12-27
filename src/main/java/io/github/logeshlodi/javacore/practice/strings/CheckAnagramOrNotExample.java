package io.github.logeshlodi.javacore.practice.strings;

import java.util.Arrays;
import java.util.Scanner;

public class CheckAnagramOrNotExample
{

	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
	    System.out.println("Enter any String");
		String x=s.nextLine();
		
		System.out.println("Enter any String");
		String y=s.nextLine();
		
		char [] x1=x.toCharArray();
		char [] y1=y.toCharArray();
		Arrays.sort(x1);
		Arrays.sort(y1);
		Boolean result=Arrays.equals(x1,y1);
		if(result==true)
		{
			System.out.println("It is a Anagram");
		}else
		{
			System.out.println("It is not Anagram");
		}
		
		
		
	}

}
