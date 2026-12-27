package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class SwapTwoNumbersWithTempExample {

	public static void main(String[] args) 
	{

		  Scanner scanner=new Scanner(System.in);
		  System.out.println("Enter a value here ");
		  int first=scanner.nextInt();
		  System.out.println("Enter b value here ");
		  int second=scanner.nextInt();
		  System.out.println("Before Swapping are :"+first+":"+second);
		  int temp=first;
		  first=second;
		  second=temp;
		  System.out.println("After Swapping are :"+first+":"+second);
		  

	}

}
