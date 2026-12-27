package io.github.logeshlodi.javacore.practice.strings;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class StringRemoveDuplicatesExample {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter String");
		String text = scanner.nextLine();
		removeDuplicates(text);

	}

	private static void removeDuplicates(String text) {
		 String[] words=text.split(" ");
		 
		 Set<String> setOfWords=new LinkedHashSet<>(Arrays.asList(words));
		 StringBuffer sb=new StringBuffer();
		 int index=0;
		 System.out.println("After Removing Elements are :");
		 for(String word:setOfWords)
		 {
			 if(index>1)
			 {
				 sb.append(" ");
				 sb.append(word);
			 }
				  index++;
		 }
		  text=sb.toString(); 
		  System.out.println("After Removing Elements are :"+text);
	}

}

