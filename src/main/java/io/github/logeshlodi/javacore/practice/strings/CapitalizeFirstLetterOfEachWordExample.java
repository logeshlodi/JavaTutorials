package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class CapitalizeFirstLetterOfEachWordExample
{

	public static void main(String[] args)
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter any String");
		String text=input.nextLine();
		char []y=text.toCharArray();
		int size=text.length();
		
		y[0]=(char) (y[0]-32);
		int i=1;
		while(i!=size)
		{
			if(y[i]==' ')
			{
				y[i+1]=(char) (y[i+1]-32);
			}
			i++;
		}
		System.out.println("Given String is "+text);
		System.out.println("Converted String is " +new String(y));
	}

}
