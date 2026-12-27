package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class CountVowelsInStringExample {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any String");
		String ss=scanner.next();
		char []ch=ss.toCharArray();
		int size=ch.length;
		int count=0;
		int i=0;
		while(i!=size) {
			
		
		if(ch[i]=='a'||ch[i]=='e'||ch[i]=='i'||ch[i]=='o'||ch[i]=='u')
		{
		  count++;	
	
		
		}
		i++; // Fixed in 2026: i never changed, so the loop never ended
		}
		System.out.println("No.Of vowles are "+count);
	
	}
}
	
