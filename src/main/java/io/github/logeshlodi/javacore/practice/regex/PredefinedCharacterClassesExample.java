package io.github.logeshlodi.javacore.practice.regex;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PredefinedCharacterClassesExample {

	public static void main(String[] args) {
		
		   Pattern pattern=Pattern.compile("\\S");
		   Matcher matcher=pattern.matcher("a7b K@9");
		   while(matcher.find())
		   {
			   System.out.println(matcher.start()+"....."+matcher.group());
		   }

	}

}
