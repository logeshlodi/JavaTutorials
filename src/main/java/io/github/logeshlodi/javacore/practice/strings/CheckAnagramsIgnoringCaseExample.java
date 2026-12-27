package io.github.logeshlodi.javacore.practice.strings;

import java.util.Arrays;
import java.util.Scanner;

public class CheckAnagramsIgnoringCaseExample
{

	public static void main(String[] args)
	{
		
		String firstText = "dealer";
        String secondText="leader";
        boolean result=areAnagrams(firstText,secondText);
        if(result==true)
        {
        	System.out.println("it is a Anagran");
        }else
        {
        	System.out.println("It is a not anagarms");
        }
	}

	private static boolean areAnagrams(String firstText, String secondText) {
		  if(firstText.length()!=secondText.length())
		  {
			  return false;
		  }
		  firstText=firstText.toUpperCase();
		  secondText=secondText.toUpperCase();
		  
		  char[] firstLetters=firstText.toCharArray();
		  Arrays.sort(firstLetters);
		  char[] secondLetters=secondText.toCharArray();
		  Arrays.sort(secondLetters);
		  return Arrays.equals(firstLetters, secondLetters);
		  }

}
