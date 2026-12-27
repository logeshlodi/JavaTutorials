package io.github.logeshlodi.javacore.practice.regex;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CharacterClassesExample
{
   public static void main(String[] args) {
	   Scanner scanner=new Scanner(System.in);
	   System.out.println("Enter a string ");
	   String text=scanner.nextLine();
	Pattern pattern=Pattern.compile(text);
	Matcher matcher=pattern.matcher("a7b@z#9");
	while(matcher.find())
	{
		System.out.print(matcher.group());
	}
	
}
}
