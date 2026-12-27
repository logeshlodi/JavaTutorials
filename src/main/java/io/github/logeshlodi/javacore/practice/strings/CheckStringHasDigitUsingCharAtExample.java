package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class CheckStringHasDigitUsingCharAtExample 
{

	public static void main(String[] args)
	{
		Scanner scanner=new Scanner(System.in);
	    System.out.println("Enter any String");
		String text=scanner.nextLine();
		int size=text.length();
		int i=0;
		while(i!=size)
		{
			if(text.charAt(i)>='0' && text.charAt(i)<='9')
			{
				++i;
			}else
			{
				System.out.println("It is not Integer String");
				System.exit(0);
			}
		}
		System.out.println("It is Integer String");
		
	}

}
