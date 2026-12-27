package io.github.logeshlodi.javacore.lesson10_strings;

import java.util.Arrays;

public class StringOperationsExample {

	public static void main(String[] args) {

		//String Objects with Variables
		String firstText = "Letcode";
		String secondText = new String("letcode");
		System.out.println(System.identityHashCode(firstText));
		System.out.println(System.identityHashCode(secondText));

		System.out.println(firstText == secondText);
		System.out.println(firstText.equals(secondText));

		firstText = secondText;
		System.out.println(System.identityHashCode(firstText));
		System.out.println(firstText == secondText);
		System.out.println(firstText.equals(secondText));
		
		//byte array containing ascii values
		byte b[] = {104, 101, 108, 108, 111};
		System.out.println( Arrays.toString(b));
		System.out.println( "Ascii Values: "+new String(b) );
		
		String str = new String(b, 0, 2);
		System.out.println( str );		
		
		//String Concat
		String str1 = "Logesh";
		String str2 = "Lodi";
		
		
		System.out.println("String Concatenation : "+str1.concat(str2));
		
		String str3 = str1.concat(" ").concat(str2);
		System.out.println("String Concatenation with Space : "+str3);
		
		//CharAt Examples
		//this will print L, the first character
		System.out.println( str3.charAt(0) );
		 
		//this will print o
		System.out.println( str3.charAt(8) );
		 
		//this will print i, the last character
		System.out.println( str3.charAt( str3.length() - 1 ));
		
		//IndexOf Examples
		//will print 3, that is position 2 in the string
		System.out.println( str3.indexOf('e') );
		 
		//will print -1, as character z is not present in the string
		System.out.println( str3.indexOf('z') );
		
		System.out.println( str3.indexOf('o', 2) );
		
		//Substring
		String substring = str3.substring(4, 8);		 
		System.out.println(substring);
		
		String substring1 = str3.substring(7);		 
		System.out.println(substring1);
		
		//EndsWith Examples
		System.out.println( str3.endsWith("lodi") );
		System.out.println( str3.endsWith("Lodi") );

		//StartsWith
		System.out.println( str3.startsWith("Log") );
		System.out.println( str3.startsWith("Lodi", 7) );

		//Split into an array, join back, and look at single characters
		String[] parts = "red,green,blue".split(",");
		System.out.println(parts.length + " parts, joined: " + String.join(" | ", parts));
		char[] letters = "java".toCharArray();
		System.out.println("toCharArray: " + Arrays.toString(letters) + ", length " + "java".length());

	}

}
