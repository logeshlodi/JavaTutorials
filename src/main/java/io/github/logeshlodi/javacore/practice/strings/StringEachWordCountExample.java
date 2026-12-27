package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class StringEachWordCountExample {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter any sentance");
		String text = scanner.nextLine();
		System.out.println("Number of Words in given string  is "+WordCount(text));
		System.out.println("Number of Words in given string  is "+Word_Count(text));
		System.out.println("Number of Words in given string  is "+Word_CountE(text));
	}

	public static int WordCount(String text) {
		int w_count=1;
		for(int i=0;i<text.length();i++)
		{
			if(text.charAt(i)==' ')
			{
				w_count++;
			}
		}
		return w_count ;
	}
	//using Recursion
	public static int Word_Count(String text)
	{
		
		return text.split(" ").length;
	}

	//WHEN EXTRA SPACE IN STRING
	public static int Word_CountE(String text)
	{
		int W_Count=0;
		String str[]=text.split(" ");
		for(String word:str)
		{
			if(word.trim().length()>0)
			{
				W_Count++;
			}
		}
		return W_Count;
	}
}

