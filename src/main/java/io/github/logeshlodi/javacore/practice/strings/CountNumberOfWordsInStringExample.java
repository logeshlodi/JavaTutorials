package io.github.logeshlodi.javacore.practice.strings;

import java.util.StringTokenizer;

public class CountNumberOfWordsInStringExample
{

	public static void main(String[] args)
	{
		String text="om pakash big bosket etc mfdlkm";
		StringTokenizer tokenizer= new StringTokenizer(text);
		System.out.println(tokenizer.countTokens());
		while(tokenizer.hasMoreTokens())
		{
			System.out.print(tokenizer.nextToken());
		}
	     
	     String y[]=text.split("");
	    System.out.println(y);

	}

}
