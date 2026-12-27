package io.github.logeshlodi.javacore.practice.basics;

import java.util.Scanner;

public class ReadAndPrintIntegerAndStringExample
{

	public static void main(String[] args) 
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any Integer Value");
		int number=scanner.nextInt();	
		System.out.println("=========================================");
		System.out.println("Here Your Integer is "+number);
		
	}	

}
