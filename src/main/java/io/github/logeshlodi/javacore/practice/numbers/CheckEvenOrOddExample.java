package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class CheckEvenOrOddExample {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any Number");
		int number=scanner.nextInt();
		int i=2;
			if(number%i==0)
			{
				System.out.println("It is Even Number");
			}else
			{
				System.out.println("It is Odd Number");
			}
		
		
	}

}
