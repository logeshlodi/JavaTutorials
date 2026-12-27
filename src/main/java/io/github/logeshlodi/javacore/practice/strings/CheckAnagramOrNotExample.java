package io.github.logeshlodi.javacore.practice.strings;

import java.util.Arrays;
import java.util.Scanner;

public class CheckAnagramOrNotExample
{

	public static void main(String[] args)
	{
		Scanner scanner=new Scanner(System.in);
	    System.out.println("Enter any String");
		String firstText=scanner.nextLine();
		
		System.out.println("Enter any String");
		String secondText=scanner.nextLine();
		
		char [] firstLetters=firstText.toCharArray();
		char [] secondLetters=secondText.toCharArray();
		Arrays.sort(firstLetters);
		Arrays.sort(secondLetters);
		Boolean result=Arrays.equals(firstLetters,secondLetters);
		if(result==true)
		{
			System.out.println("It is a Anagram");
		}else
		{
			System.out.println("It is not Anagram");
		}
		
		
		
	}

}
