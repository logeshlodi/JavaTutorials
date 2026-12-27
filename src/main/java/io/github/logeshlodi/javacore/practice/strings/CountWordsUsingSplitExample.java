package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class CountWordsUsingSplitExample
{
   public static int countWords(String text)
   {   
	   String SPACE=" ";
	   int countWords=0;
	   String words[]=text.split(SPACE);
	   
	   for(String word:words)
	   {
		   if(word.trim().length()>0);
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
