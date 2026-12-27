package io.github.logeshlodi.javacore.lesson10_strings;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SeparateCharactersExample {

	public static void main(String[] args) {

		//Separate character and integer from string in java
		//Method 1 using Split method
		String thirdText = "abcd1234";
		String[] part = thirdText.split("(?<=\\D)(?=\\d)");
		System.out.println(part[0]);
		System.out.println(part[1]);

		//Method 2 using ReplaceAll method
		String st = "abcd1234";
		String st1 = st.replaceAll("[^A-Za-z]", "");
		String st2 = st.replaceAll("[^0-9]", "");
		System.out.println("String b = " + st1);
		System.out.println("Int c = " + st2);

		//Method 3 using Substring method
		String a = "abcd1234";
		int i;
		for (i = 0; i < a.length(); i++) {
			char c = a.charAt(i);
			if ('0' <= c && c <= '9')
				break;
		}
		String alphaPart = a.substring(0, i);
		System.out.println(alphaPart);
		String numberPart = a.substring(i);
		System.out.println(numberPart);

		//Method 4 using parseInt method
		String input_string = "asdf1234";
		String string_output = input_string.replaceAll("[^A-Za-z]", "");
		int number_output = Integer.parseInt(input_string.replaceAll("[^0-9]", ""));
		System.out.println("string_output = " + string_output);
		System.out.println("number_output = " + number_output);

		//Method 5 using Matcher class
		String text = "aoeu01234stnh0987";
		Matcher matcher = Pattern.compile("\\p{L}+|[0-9]+").matcher(text);
		while (matcher.find()) 
		{
			String substring = matcher.group();
			try {
				System.out.println(Integer.parseInt(substring));
			} catch (NumberFormatException e) {
				System.out.println(substring);
			}
		}

	}

}
