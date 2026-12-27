package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class CountVowelsAndConsonantsInStringExample {

	public static void main(String[] args) {
		int vCount=0,cCount=0;
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter any Sentence");
		String text=scanner.next();
		text.toLowerCase();
		for(int i=0;i<text.length();i++) {
		if(text.charAt(i)=='a'||text.charAt(i)=='e'||text.charAt(i)=='i'||text.charAt(i)=='o'||text.charAt(i)=='u')
		{
			vCount++;
		}else
			if(text.charAt(i)>'a' && text.charAt(i)<'z')
			{
				cCount++;
			}
		}
		
		System.out.println("vowels are "+vCount);
		System.out.println("Consonents are "+cCount);
	}

}