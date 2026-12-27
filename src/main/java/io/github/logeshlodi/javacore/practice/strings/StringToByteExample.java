package io.github.logeshlodi.javacore.practice.strings;

import java.nio.charset.Charset;
import java.util.Arrays;

public class StringToByteExample
{

	public static void main(String[] args)
	{
		String text="coding is my habit";
		byte [] b=text.getBytes();
		String firstText = new String(b);
		System.out.println(Arrays.toString(b));
		
		
	}

}
