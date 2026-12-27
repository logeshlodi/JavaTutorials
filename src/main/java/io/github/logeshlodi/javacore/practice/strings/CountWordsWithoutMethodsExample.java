package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class CountWordsWithoutMethodsExample
{
   public static int countWords(String text)
   {   
	   char SPACE=' ';
	   int countWords=1;
	   for(int i=0;i<text.length();i++)
	   {
		   if(text.charAt(i)==SPACE)
		   {
			   countWords++;
		   }
	   }
	   
	   
	   return countWords;
   }
	public static void main(String[] args)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter sentance");
		String text=scanner.nextLine();
		System.out.println(countWords(text));

	}

}
