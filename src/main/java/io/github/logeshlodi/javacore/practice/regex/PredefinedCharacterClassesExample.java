package io.github.logeshlodi.javacore.practice.regex;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PredefinedCharacterClassesExample {

	public static void main(String[] args) {
		
		   Pattern p=Pattern.compile("\\S");
		   Matcher m=p.matcher("a7b K@9");
		   while(m.find())
		   {
			   System.out.println(m.start()+"....."+m.group());
		   }

	}

}
