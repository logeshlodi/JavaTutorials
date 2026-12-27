package io.github.logeshlodi.javacore.lesson10_strings;

import java.util.StringTokenizer;

public class StringTokenizerExample {

	public static void main(String[] args) {


		String string = "Java StringTokenizer Example";

		//Space will be used to tokenize the string
		StringTokenizer st = new StringTokenizer(string, " ");

		//check if there are more tokens
		while(st.hasMoreTokens()) {

			//get the next token
			System.out.println(st.nextToken());
		}


		String str = "one,two,three";

		StringTokenizer st1 = new StringTokenizer(str, ",");

		//returns total number of tokens from the current position
		System.out.println( st1.countTokens() );

		while(st1.hasMoreElements()) {
			System.out.println(st1.nextElement());

		}
	}
}
