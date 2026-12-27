package io.github.logeshlodi.javacore.practice.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexExample {
   static int count=0;
	public static void main(String[] args) {
     Pattern pattern=Pattern.compile("ab");
     Matcher matcher=pattern.matcher("ababbab");
     while(matcher.find())
     {
    	 count++;
    	 System.out.println(matcher.start()+"...."+matcher.end()+"...."+matcher.group());
     }
     System.out.println("The number of oocurence are "+count);
	}
}
