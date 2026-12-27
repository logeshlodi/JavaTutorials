package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class AllCharactersToLowerCaseExample
{

	public static void main(String[] args)
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter a string");
		String text=input.nextLine();
		int size=text.length();
		char [] letters=text.toCharArray();
		int i=0;
		while(i!=size)
		{
			if(letters[i]!=' ')
			{
				letters[i]=(char) (letters[i]+32);
			}
			i++;
		}
		System.out.println(text);
		System.out.println(letters);
	}

}
