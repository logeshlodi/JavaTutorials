package io.github.logeshlodi.javacore.practice.strings;

import java.nio.charset.Charset;
import java.util.Arrays;

public class StringToByteExample
{

	public static void main(String[] args)
	{
		String s="coding is my habit";
		byte [] b=s.getBytes();
		String str1 = new String(b);
		System.out.println(Arrays.toString(b));
		
		
	}

}
