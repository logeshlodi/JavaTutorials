package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class CheckAlphabetOrNotExample
{
  public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
		System.out.println("Enter any Number...");
		char ch=sc.next().charAt(0);
		if(ch>'a' && ch<'z' || ch>'A' && ch<'Z')
		{
			System.out.println("It is a alphabet");
		}else
		{
			System.out.println("It is a not alphabet");
		}
		
}
}
