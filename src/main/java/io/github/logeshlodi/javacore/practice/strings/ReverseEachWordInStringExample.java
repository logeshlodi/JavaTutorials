package io.github.logeshlodi.javacore.practice.strings;

import java.util.Arrays;

public class ReverseEachWordInStringExample
{

	public static void main(String[] args)
	{
		String text="Lern Java Coding";
		String[] ch=text.split(" ");
		int size=ch.length;
		String[] c=new String[size];
		int i=0;
		while(i!=size)
		{
			c[i]=ch[size-1-i];
			i++; // Fixed in 2026: i never changed, so the loop never ended
		}
		// Fixed in 2026: println(c) printed the array's address, not its words. This reverses the word order.
		System.out.println(String.join(" ", c));
				
	}

}
