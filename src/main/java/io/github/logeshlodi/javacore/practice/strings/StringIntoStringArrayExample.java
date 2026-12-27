package io.github.logeshlodi.javacore.practice.strings;

import java.util.Arrays;

public class StringIntoStringArrayExample 
{

	public static void main(String[] args)
	{
		String text= "I am wirting coding";
		String [] words=text.split("6");
		System.out.println(text);
		System.out.println(words);
		System.out.print(Arrays.toString(words));
	}

}