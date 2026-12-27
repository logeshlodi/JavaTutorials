package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class CopyOneStringToAnotherExample 
{

	public static void main(String[] args) 
	{
	Scanner scanner=new Scanner(System.in);
	System.out.println("Entr Any String");
	String text=scanner.nextLine();
		char [] letters=text.toCharArray();
		int size=text.length();
		char [] y=new char[size];
		int i=0;
		while(i!=size)
		{
			y[i]=letters[i];
			++i;
		}
		
		System.out.println(y);
        System.out.println(text);
	}

}
