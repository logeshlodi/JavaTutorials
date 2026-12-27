package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class StringEachWordReverseExample
{

	public static void main(String[] args) 
	{
     Scanner scanner=new Scanner(System.in);
     System.out.println("Enter any String");
     String text=scanner.next();
     String word[]=text.split(" ");
     String reverse="";
     for(String sw : word)
     {
         StringBuilder sb = new StringBuilder(sw);
         sb.reverse();
         reverse=reverse+sb.toString();
      }
      System.out.println("The modified string is: " + reverse);
   
	}
}